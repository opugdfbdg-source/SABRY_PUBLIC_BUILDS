package com.sabry.flashcards

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.List
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.style.TextOverflow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GroupsScreen(
    groups: List<Group>,
    onAddGroup: () -> Unit,
    onEditGroup: (Group) -> Unit,
    onDeleteGroup: (Group) -> Unit,
    onNavigateToCards: (Group) -> Unit
) {
    var showDeleteDialog by remember { mutableStateOf<Group?>(null) }
    var showEditDialog by remember { mutableStateOf<Group?>(null) }

    AppScreen(
        title = APP_NAME,
        scroll = true,
        actions = {
            IconButton(onClick = onAddGroup, contentDescription = "إضافة مجموعة") {
                Icon(Icons.Filled.Add, contentDescription = null)
            }
        },
        content = {
            if (groups.isEmpty()) {
                EmptyState(text = "لا توجد مجموعات. أضف مجموعة جديدة!")
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(groups) { group ->
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = MaterialTheme.shapes.medium,
                            onClick = { onNavigateToCards(group) },
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(
                                    modifier = Modifier.weight(1f),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(24.dp)
                                            .background(color = group.color, shape = MaterialTheme.shapes.small)
                                    )
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Column {
                                        Text(
                                            text = group.name,
                                            style = MaterialTheme.typography.titleMedium,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        Text(
                                            text = "اضغط للبطاقات",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                                Row {
                                    IconButton(
                                        onClick = { showEditDialog = group },
                                        contentDescription = "تعديل"
                                    ) {
                                        Icon(Icons.Outlined.Edit, contentDescription = null)
                                    }
                                    IconButton(
                                        onClick = { showDeleteDialog = group },
                                        contentDescription = "حذف"
                                    ) {
                                        Icon(Icons.Outlined.Delete, contentDescription = null)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        },
        bottomBar = {
            ExtendedFloatingActionButton(
                onClick = onAddGroup,
                icon = { Icon(Icons.Filled.Add, contentDescription = null) },
                text = { Text("مجموعة جديدة") },
                modifier = Modifier.padding(16.dp)
            )
        }
    )

    showDeleteDialog?.let { group ->
        ConfirmDialog(
            title = "حذف المجموعة",
            confirm = "حذف",
            cancel = "إلغاء",
            onConfirm = {
                onDeleteGroup(group)
                showDeleteDialog = null
            },
            onDismiss = { showDeleteDialog = null }
        )
    }

    showEditDialog?.let { group ->
        AddCardScreen(
            onSave = { card ->
                onEditGroup(
                    Group(group.id, card.question, card.answer, group.id)
                )
                showEditDialog = null
            },
            onCancel = { showEditDialog = null }
        )
    }
}
