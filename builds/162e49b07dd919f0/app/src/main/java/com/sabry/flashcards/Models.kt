package com.sabry.flashcards

import androidx.compose.ui.Alignment

import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.foundation.clickable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.ArrowBackward
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Home

data class FlashCard(val id: Int, val question: String, val answer: String)

val SCREEN_TITLES = listOf("المجموعات", "البطاقات", "إضافة بطاقة")
val BUTTON_TEXTS = mapOf("add" to "أضف بطاقة جديدة", "save" to "حفظ", "cancel" to "إلغاء", "back" to "رجوع", "delete" to "حذف", "clear" to "مسح الكل")
val EMPTY_STATE_TEXT = "لا توجد بطاقات بعد. أضف بطاقتك الأولى!"
val CONFIRM_DELETE_TITLE = "تأكيد الحذف"
val CONFIRM_DELETE_TEXT = "هل أنت متأكد أنك تريد حذف هذه البطاقة؟"

fun GroupsScreen(cards: List<FlashCard>, onNavigateToCards: () -> Unit, onAddNew: () -> Unit, onDelete: (Int) -> Unit) {
    AppScreen(
        title = SCREEN_TITLES[0],
        onBack = null,
        scroll = true,
        actions = {
            IconButton(onClick = onAddNew) {
                Icon(Icons.Filled.Add, contentDescription = BUTTON_TEXTS["add"])
            }
        },
        bottomBar = {
            Row(modifier = Modifier.padding(16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                BigButton(text = BUTTON_TEXTS["save"] ?: "حفظ", onClick = {})
                SoftButton(text = BUTTON_TEXTS["cancel"] ?: "إلغاء", onClick = {})
            }
        }
    ) {
        if (cards.isEmpty()) {
            EmptyState(text = EMPTY_STATE_TEXT)
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(cards) { card ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onNavigateToCards() },
                        shape = RoundedCornerShape(8.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = card.question,
                                style = MaterialTheme.typography.titleMedium,
                                modifier = Modifier.fillMaxWidth()
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = card.answer,
                                style = MaterialTheme.typography.bodyMedium,
                                modifier = Modifier.fillMaxWidth()
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                                IconButton(onClick = { onDelete(card.id) }) {
                                    Icon(Icons.Filled.Delete, contentDescription = BUTTON_TEXTS["delete"])
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

fun CardsScreen(cards: List<FlashCard>, currentIndex: Int, onFlip: () -> Unit, onNext: () -> Unit, onPrev: () -> Unit, onBack: () -> Unit) {
    AppScreen(
        title = SCREEN_TITLES[1],
        onBack = onBack,
        scroll = false,
        actions = {
            IconButton(onClick = onFlip) {
                Icon(Icons.Filled.Refresh, contentDescription = "قلب البطاقة")
            }
        }
    ) {
        if (cards.isEmpty()) {
            EmptyState(text = EMPTY_STATE_TEXT)
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp),
                    shape = RoundedCornerShape(8.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = if (currentIndex < cards.size) cards[currentIndex].question else "",
                            style = MaterialTheme.typography.headlineMedium,
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = if (currentIndex < cards.size) cards[currentIndex].answer else "",
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    IconButton(onClick = onPrev) {
                        Icon(Icons.Filled.ArrowBackward, contentDescription = "البطاقة السابقة")
                    }
                    IconButton(onClick = onFlip) {
                        Icon(Icons.Filled.Refresh, contentDescription = "قلب البطاقة")
                    }
                    IconButton(onClick = onNext) {
                        Icon(Icons.Filled.ArrowForward, contentDescription = "البطاقة التالية")
                    }
                }
            }
        }
    }
}

fun AddCardScreen(onSave: (String, String) -> Unit, onCancel: () -> Unit) {
    var question by remember { mutableStateOf("") }
    var answer by remember { mutableStateOf("") }
    var questionError by remember { mutableStateOf<String?>(null) }
    var answerError by remember { mutableStateOf<String?>(null) }

    AppScreen(
        title = SCREEN_TITLES[2],
        onBack = onCancel,
        scroll = true,
        actions = {
            IconButton(onClick = onCancel) {
                Icon(Icons.Filled.Close, contentDescription = BUTTON_TEXTS["cancel"])
            }
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = question,
                onValueChange = {
                    question = it
                    questionError = if (it.isBlank()) "السؤال مطلوب" else null
                },
                label = { Text("السؤال") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                isError = questionError != null,
                supportingText = {
                    if (questionError != null) Text(questionError!!)
                }
            )
            OutlinedTextField(
                value = answer,
                onValueChange = {
                    answer = it
                    answerError = if (it.isBlank()) "الإجابة مطلوبة" else null
                },
                label = { Text("الإجابة") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                isError = answerError != null,
                supportingText = {
                    if (answerError != null) Text(answerError!!)
                }
            )
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                BigButton(
                    text = BUTTON_TEXTS["save"] ?: "حفظ",
                    onClick = {
                        if (question.isNotBlank() && answer.isNotBlank()) {
                            onSave(question, answer)
                        }
                    },
                    modifier = Modifier.width(150.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                SoftButton(
                    text = BUTTON_TEXTS["cancel"] ?: "إلغاء",
                    onClick = onCancel,
                    modifier = Modifier.width(100.dp)
                )
            }
        }
    }
}

fun AppRoot() {
    var currentScreen by remember { mutableStateOf(0) }
    var cards by remember { mutableStateOf(listOf<FlashCard>()) }
    var currentIndex by remember { mutableStateOf(0) }
    var showAddScreen by remember { mutableStateOf(false) }

    when {
        showAddScreen -> {
            AddCardScreen(
                onSave = { question, answer ->
                    val newCard = FlashCard(cards.size + 1, question, answer)
                    cards = cards + newCard
                    showAddScreen = false
                },
                onCancel = { showAddScreen = false }
            )
        }
        else -> {
            when (currentScreen) {
                0 -> GroupsScreen(
                    cards = cards,
                    onNavigateToCards = { currentScreen = 1 },
                    onAddNew = { showAddScreen = true },
                    onDelete = { id ->
                        cards = cards.filter { it.id != id }
                    }
                )
                1 -> CardsScreen(
                    cards = cards,
                    currentIndex = currentIndex,
                    onFlip = { /* Flip logic */ },
                    onNext = {
                        if (currentIndex < cards.size - 1) {
                            currentIndex++
                        } else {
                            currentIndex = 0
                        }
                    },
                    onPrev = {
                        if (currentIndex > 0) {
                            currentIndex--
                        } else {
                            currentIndex = cards.size - 1
                        }
                    },
                    onBack = { currentScreen = 0 }
                )
            }
        }
    }
}
