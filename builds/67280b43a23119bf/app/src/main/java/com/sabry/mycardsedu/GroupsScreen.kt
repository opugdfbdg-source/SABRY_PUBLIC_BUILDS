package com.sabry.mycardsedu

import androidx.lifecycle.viewmodel.compose.viewModel

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.style.TextAlign

@OptIn(ExperimentalMaterial3Api::class)
fun GroupsScreen(
    viewModel: GroupsViewModel,
    onNavigateToQuiz: (Long) -> Unit,
    onAddGroup: () -> Unit
) {
    val groups by viewModel.groups.collectAsState(initial = emptyList())

    AppScreen(
        title = "مجموعاتي",
        actions = {
            IconButton(onClick = onAddGroup) {
                Icon(Icons.Filled.Add, contentDescription = "إضافة مجموعة جديدة")
            }
        },
        content = {
            if (groups.isEmpty()) {
                EmptyState(text = "لا توجد مجموعات بعد. أضف مجموعة جديدة!")
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(groups) { group ->
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            onClick = { onNavigateToQuiz(group.id) },
                            shape = MaterialTheme.shapes.medium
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
                                    Icon(
                                        Icons.Filled.List,
                                        contentDescription = null,
                                        modifier = Modifier.padding(end = 12.dp)
                                    )
                                    Column {
                                        Text(
                                            text = group.name,
                                            style = MaterialTheme.typography.titleMedium
                                        )
                                        Text(
                                            text = "${group.cardCount} بطاقة",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                                IconButton(
                                    onClick = {
                                        // Delete logic would go here if needed, 
                                        // but for now we just navigate
                                    },
                                    modifier = Modifier.padding(start = 8.dp)
                                ) {
                                    Icon(Icons.Filled.Delete, contentDescription = "حذف المجموعة")
                                }
                            }
                        }
                    }
                }
            }
        }
    )
}
