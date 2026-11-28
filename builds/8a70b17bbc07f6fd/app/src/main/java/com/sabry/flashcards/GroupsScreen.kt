package com.sabry.flashcards

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GroupsScreen(
    cards: List<FlashCard>,
    onNavigateToCards: () -> Unit,
    onAddNew: () -> Unit,
    onDelete: (Int) -> Unit
) {
    var showDeleteDialog by remember { mutableStateOf(false) }
    var cardToDelete by remember { mutableStateOf<Int?>(null) }

    AppScreen(
        title = SCREEN_TITLES[0],
        scroll = true,
        actions = {
            IconButton(onClick = onAddNew) {
                Icon(Icons.Filled.Add, contentDescription = BUTTON_TEXTS["add"])
            }
        },
        bottomBar = {
            if (cards.isNotEmpty()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    BigButton(
                        text = BUTTON_TEXTS["save"],
                        onClick = onNavigateToCards,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    ) {
        if (cards.isEmpty()) {
            EmptyState(text = EMPTY_STATE_TEXT)
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(cards) { card ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        shape = MaterialTheme.shapes.medium,
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp)
                        ) {
                            Text(
                                text = card.question,
                                style = MaterialTheme.typography.titleMedium,
                                modifier = Modifier.fillMaxWidth()
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = card.answer,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.fillMaxWidth()
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.End
                            ) {
                                IconButton(
                                    onClick = {
                                        cardToDelete = card.id
                                        showDeleteDialog = true
                                    },
                                    modifier = Modifier.size(40.dp)
                                ) {
                                    Icon(
                                        Icons.Filled.Delete,
                                        contentDescription = BUTTON_TEXTS["delete"],
                                        tint = MaterialTheme.colorScheme.error
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if (showDeleteDialog && cardToDelete != null) {
        AlertDialog(
            onDismissRequest = {
                showDeleteDialog = false
                cardToDelete = null
            },
            title = {
                Text(CONFIRM_DELETE_TITLE)
            },
            text = {
                Text(CONFIRM_DELETE_TEXT)
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        cardToDelete?.let { onDelete(it) }
                        showDeleteDialog = false
                        cardToDelete = null
                    }
                ) {
                    Text(BUTTON_TEXTS["delete"])
                }
            },
            dismissButton = {
                TextButton(onClick = {
                    showDeleteDialog = false
                    cardToDelete = null
                }) {
                    Text(BUTTON_TEXTS["cancel"])
                }
            }
        )
    }
}
```
