package com.sabry.mycards

import androidx.compose.material3.*

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material.icons.outlined.StarBorder
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(viewModel: CardsViewModel, onNavigate: (String) -> Unit) {
    val cards by remember { derivedStateOf { viewModel.getCards() } }
    AppScreen(
        title = "بطاقتي",
        actions = {
            IconButton(onClick = { onNavigate("add") }) {
                Icon(Icons.Filled.Add, contentDescription = "إضافة بطاقة")
            }
            IconButton(onClick = { onNavigate("settings") }) {
                Icon(Icons.Filled.Settings, contentDescription = "إعدادات")
            }
        }
    ) {
        if (cards.isEmpty()) {
            EmptyState(text = "لا توجد بطاقات بعد")
        } else {
            LazyColumn {
                items(cards) { card ->
                    InfoCard(
                        title = card.question,
                        value = card.answer
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp),
                        horizontalArrangement = Arrangement.End
                    ) {
                        IconButton(onClick = {
                            viewModel.toggleFavorite(card.id)
                        }) {
                            Icon(
                                if (card.isFavorite) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                                contentDescription = "مفضلة"
                            )
                        }
                        IconButton(onClick = {
                            viewModel.deleteCard(card.id)
                        }) {
                            Icon(Icons.Outlined.Delete, contentDescription = "حذف")
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddCardScreen(viewModel: CardsViewModel, onBack: () -> Unit) {
    var question by remember { mutableStateOf("") }
    var answer by remember { mutableStateOf("") }
    var showConfirm by remember { mutableStateOf(false) }

    AppScreen(
        title = "إضافة بطاقة",
        onBack = onBack
    ) {
        OutlinedTextField(
            value = question,
            onValueChange = { question = it },
            label = { Text("السؤال") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = answer,
            onValueChange = { answer = it },
            label = { Text("الجواب") },
            modifier = Modifier.fillMaxWidth()
        )
        BigButton(
            text = "حفظ",
            onClick = {
                if (question.isNotBlank() && answer.isNotBlank()) {
                    viewModel.addCard(question, answer)
                    onBack()
                } else {
                    showConfirm = true
                }
            }
        )
        if (showConfirm) {
            ConfirmDialog(
                title = "تنبيه",
                confirm = "موافق",
                cancel = "إلغاء",
                onConfirm = { showConfirm = false },
                onDismiss = { showConfirm = false }
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizScreen(viewModel: CardsViewModel, onFinished: (Int) -> Unit) {
    var currentIndex by remember { mutableStateOf(0) }
    var score by remember { mutableStateOf(0) }
    var showAnswer by remember { mutableStateOf(false) }
    val cards by remember { derivedStateOf { viewModel.getCards() } }

    AppScreen(
        title = "اختبار",
        onBack = { onFinished(score) }
    ) {
        if (cards.isEmpty()) {
            EmptyState(text = "لا توجد بطاقات للاختبار")
        } else if (currentIndex >= cards.size) {
            EmptyState(text = "انتهى الاختبار! نتيجتك: $score")
            BigButton(
                text = "إعادة",
                onClick = {
                    currentIndex = 0
                    score = 0
                    showAnswer = false
                }
            )
        } else {
            val card = cards[currentIndex]
            InfoCard(title = card.question, value = if (showAnswer) card.answer else "اضغط لعرض الجواب")
            BigButton(
                text = if (showAnswer) "التالي" else "عرض الجواب",
                onClick = {
                    if (showAnswer) {
                        currentIndex++
                    } else {
                        showAnswer = true
                    }
                }
            )
        }
    }
}
