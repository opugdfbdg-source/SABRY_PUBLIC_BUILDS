package com.sabry.flashcardsar

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.material3.ExperimentalMaterial3Api

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GroupsScreen(
    groups: List<Group>,
    onNavigateToGroup: (Long) -> Unit,
    onAddGroup: () -> Unit,
    onDeleteGroup: (Long) -> Unit
) {
    val deleteGroupId: MutableState<Long?> = remember { mutableStateOf(null) }

    if (deleteGroupId.value != null) {
        ConfirmDialog(
            title = "حذف المجموعة",
            confirm = "حذف",
            cancel = "إلغاء",
            onConfirm = {
                onDeleteGroup(deleteGroupId.value!!)
                deleteGroupId.value = null
            },
            onDismiss = { deleteGroupId.value = null }
        )
    }

    AppScreen(
        title = "المجموعات",
        actions = {
            IconButton(
                onClick = onAddGroup,
                colors = IconButtonDefaults.iconButtonColors()
            ) {
                Icon(
                    imageVector = Icons.Filled.Add,
                    contentDescription = "إضافة مجموعة"
                )
            }
        },
        content = {
            if (groups.isEmpty()) {
                EmptyState(text = "لا توجد مجموعات")
            } else {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(groups) { group ->
                        ElevatedCard(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp)
                                .clickable { onNavigateToGroup(group.id) },
                            colors = CardDefaults.elevatedCardColors()
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column(
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text(
                                        text = group.name,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = group.description,
                                        style = MaterialTheme.typography.bodyMedium,
                                        textAlign = TextAlign.Start
                                    )
                                }
                                IconButton(
                                    onClick = { deleteGroupId.value = group.id },
                                    colors = IconButtonDefaults.iconButtonColors()
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Delete,
                                        contentDescription = "حذف"
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    )
}

/* Helper dialog component defined elsewhere in the project:
   ConfirmDialog(title: String, confirm: String, cancel: String,
                 onConfirm: () -> Unit, onDismiss: () -> Unit)
   EmptyState(text: String)
*/
