package com.sabry.flashcards

import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.filled.Check

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.foundation.text.KeyboardOptions as KeyboardOptions

@OptIn(ExperimentalMaterial3Api::class)
fun GroupsScreen(
    groups: List<CardGroup>,
    onSelectGroup: (Long) -> Unit,
    onAddGroup: () -> Unit,
    onSettings: () -> Unit
) {
    AppScreen(
        title = "مجموعات البطاقات",
        scroll = true,
        actions = {
            IconButton(onClick = onSettings) {
                Icon(Icons.Filled.Settings, contentDescription = "الإعدادات")
            }
        },
        bottomBar = {
            ExtendedFloatingActionButton(
                onClick = onAddGroup,
                icon = { Icon(Icons.Filled.Add, contentDescription = "إضافة مجموعة") },
                text = { Text("إضافة مجموعة جديدة") }
            )
        }
    ) {
        if (groups.isEmpty()) {
            EmptyState(text = "لا توجد مجموعات بعد. أضف مجموعة جديدة!")
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(groups) { group ->
                    ChoiceCard(
                        text = group.name,
                        state = 0,
                        enabled = true,
                        onClick = { onSelectGroup(group.id) }
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
fun AddCardScreen(
    onBack: () -> Unit,
    onSave: (FlashCard) -> Unit,
    groupId: Long
) {
    var question by remember { mutableStateOf(TextFieldValue("")) }
    var answer by remember { mutableStateOf(TextFieldValue("")) }
    var showError by remember { mutableStateOf(false) }
    var showSuccess by remember { mutableStateOf(false) }

    AppScreen(
        title = "إضافة بطاقة جديدة",
        onBack = onBack,
        scroll = true,
        actions = {
            IconButton(onClick = {
                if (question.text.isBlank() || answer.text.isBlank()) {
                    showError = true
                } else {
                    val newCard = newCard(
                        id = System.currentTimeMillis(),
                        groupId = groupId,
                        question = question.text,
                        answer = answer.text
                    )
                    onSave(newCard)
                    showSuccess = true
                    question = TextFieldValue("")
                    answer = TextFieldValue("")
                }
            }) {
                Icon(Icons.Filled.Check, contentDescription = "حفظ")
            }
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "السؤال",
                style = MaterialTheme.typography.titleMedium
            )
            OutlinedTextField(
                value = question,
                onValueChange = { question = it },
                label = { Text("أدخل السؤال") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = false,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
            )

            Text(
                text = "الإجابة",
                style = MaterialTheme.typography.titleMedium
            )
            OutlinedTextField(
                value = answer,
                onValueChange = { answer = it },
                label = { Text("أدخل الإجابة") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = false,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
            )

            if (showError) {
                Text(
                    text = "يرجى ملء جميع الحقول",
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            if (showSuccess) {
                Text(
                    text = "تم حفظ البطاقة بنجاح!",
                    color = MaterialTheme.colorScheme.primary,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}
