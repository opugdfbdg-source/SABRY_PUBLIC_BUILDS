package com.sabry.flashcardsar

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CardsScreen(
    cards: List<Card>,
    onAddCard: () -> Unit,
    onDeleteCard: (Long) -> Unit,
    onBack: () -> Unit
) {
    var showDeleteDialog by remember { mutableStateOf(false) }
    var cardToDelete by remember { mutableStateOf<Long?>(null) }
    var flippedCardId by remember { mutableStateOf<Long?>(null) }

    AppScreen(
        title = "البطاقات",
        onBack = onBack,
        actions = {
            IconButton(onClick = onAddCard) {
                Icon(Icons.Filled.Add, contentDescription = "إضافة بطاقة")
            }
        }
    ) {
        if (cards.isEmpty()) {
            EmptyState(text = "لا توجد بطاقات في هذه المجموعة")
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(cards) { card ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                flippedCardId = if (flippedCardId == card.id) null else card.id
                            },
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = if (flippedCardId == card.id) card.answer else card.question,
                                style = MaterialTheme.typography.titleMedium,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.fillMaxWidth()
                            )
                            
                            if (flippedCardId == card.id) {
                                Text(
                                    text = "اضغط للعودة إلى السؤال",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.padding(top = 8.dp)
                                )
                            }
                            
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 12.dp),
                                horizontalArrangement = Arrangement.End,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                IconButton(
                                    onClick = {
                                        cardToDelete = card.id
                                        showDeleteDialog = true
                                    },
                                    modifier = Modifier.size(36.dp)
                                ) {
                                    Icon(
                                        Icons.Outlined.Delete,
                                        contentDescription = "حذف البطاقة",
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
        ConfirmDialog(
            title = "تأكيد الحذف",
            confirm = "حذف",
            cancel = "إلغاء",
            onConfirm = {
                cardToDelete?.let { id ->
                    onDeleteCard(id)
                    if (flippedCardId == id) {
                        flippedCardId = null
                    }
                }
                showDeleteDialog = false
                cardToDelete = null
            },
            onDismiss = {
                showDeleteDialog = false
                cardToDelete = null
            }
        )
    }
}
