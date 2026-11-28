package com.sabry.flashcards

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
fun CardsScreen(
    cards: List<Card>,
    onAddCard: () -> Unit,
    onEditCard: (Card) -> Unit,
    onDeleteCard: (Card) -> Unit,
    onNavigateToAdd: () -> Unit
) {
    var showDeleteDialog by remember { mutableStateOf<Card?>(null) }
    var flippedCardId by remember { mutableStateOf<Long?>(null) }

    AppScreen(
        title = APP_NAME,
        onBack = null,
        scroll = true,
        actions = {
            IconButton(onClick = onNavigateToAdd) {
                Icon(Icons.Filled.Add, contentDescription = "إضافة بطاقة جديدة")
            }
        },
        bottomBar = {
            if (cards.isNotEmpty()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.Center
                ) {
                    BigButton(
                        text = "ابدأ المراجعة",
                        onClick = { /* Navigate to ReviewScreen */ },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    ) {
        if (cards.isEmpty()) {
            EmptyState(text = "لا توجد بطاقات في هذه المجموعة. أضف بطاقة جديدة!")
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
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
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = if (flippedCardId == card.id) card.answer else card.question,
                                style = MaterialTheme.typography.titleMedium,
                                modifier = Modifier.fillMaxWidth(),
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceEvenly
                            ) {
                                IconButton(onClick = { onEditCard(card) }) {
                                    Icon(Icons.Filled.Edit, contentDescription = "تعديل")
                                }
                                IconButton(onClick = { showDeleteDialog = card }) {
                                    Icon(Icons.Filled.Delete, contentDescription = "حذف")
                                }
                                IconButton(onClick = {
                                    flippedCardId = if (flippedCardId == card.id) null else card.id
                                }) {
                                    Icon(Icons.Filled.Refresh, contentDescription = "قلب البطاقة")
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    showDeleteDialog?.let { card ->
        ConfirmDialog(
            title = "تأكيد الحذف",
            confirm = "حذف",
            cancel = "إلغاء",
            onConfirm = {
                onDeleteCard(card)
                showDeleteDialog = null
            },
            onDismiss = { showDeleteDialog = null }
        )
    }
}
