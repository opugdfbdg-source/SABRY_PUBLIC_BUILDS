package com.sabry.flashcards

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
fun AddCardScreen(
    onSave: (Card) -> Unit,
    onCancel: () -> Unit
) {
    var question by remember { mutableStateOf("") }
    var answer by remember { mutableStateOf("") }
    var isEditing by remember { mutableStateOf(false) }
    var currentCard by remember { mutableStateOf<Card?>(null) }

    AppScreen(
        title = if (isEditing) "تعديل البطاقة" else "إضافة بطاقة جديدة",
        onBack = onCancel,
        scroll = true,
        actions = {
            if (isEditing && currentCard != null) {
                IconButton(onClick = {
                    currentCard = null
                    isEditing = false
                    question = ""
                    answer = ""
                }) {
                    Icon(Icons.Outlined.Delete, contentDescription = "إلغاء التعديل")
                }
            }
            BigButton(
                text = "حفظ",
                onClick = {
                    if (question.isNotBlank() && answer.isNotBlank()) {
                        if (isEditing && currentCard != null) {
                            onSave(Card(currentCard!!.id, question, answer, currentCard!!.groupId))
                        } else {
                            onSave(Card(0, question, answer, 1))
                        }
                        onCancel()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            )
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "السؤال",
                style = MaterialTheme.typography.titleMedium
            )
            OutlinedTextField(
                value = question,
                onValueChange = { question = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("أدخل السؤال هنا") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                singleLine = false,
                maxLines = 5
            )

            Text(
                text = "الجواب",
                style = MaterialTheme.typography.titleMedium
            )
            OutlinedTextField(
                value = answer,
                onValueChange = { answer = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("أدخل الجواب هنا") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                singleLine = false,
                maxLines = 5
            )

            if (isEditing && currentCard != null) {
                Spacer(modifier = Modifier.height(16.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    SoftButton(
                        text = "إلغاء",
                        onClick = {
                            currentCard = null
                            isEditing = false
                            question = ""
                            answer = ""
                        }
                    )
                    BigButton(
                        text = "تحديث",
                        onClick = {
                            if (question.isNotBlank() && answer.isNotBlank()) {
                                onSave(Card(currentCard!!.id, question, answer, currentCard!!.groupId))
                                onCancel()
                            }
                        }
                    )
                }
            }
        }
    }
}
