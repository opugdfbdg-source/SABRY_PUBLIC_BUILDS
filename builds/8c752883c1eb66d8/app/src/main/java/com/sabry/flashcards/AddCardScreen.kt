package com.sabry.flashcards

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddCardScreen(
    onSave: (String, String) -> Unit,
    onCancel: () -> Unit
) {
    var question by remember { mutableStateOf("") }
    var answer by remember { mutableStateOf("") }
    var showDeleteDialog by remember { mutableStateOf(false) }

    AppScreen(
        title = SCREEN_TITLES[2],
        onBack = onCancel,
        actions = {
            IconButton(onClick = { showDeleteDialog = true }) {
                Icon(Icons.Default.Delete, contentDescription = BUTTON_TEXTS["delete"])
            }
            BigButton(
                text = BUTTON_TEXTS["save"],
                onClick = {
                    if (question.isNotBlank() && answer.isNotBlank()) {
                        onSave(question.trim(), answer.trim())
                    }
                },
                modifier = Modifier.fillMaxWidth()
            )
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
                onValueChange = { question = it },
                label = { Text("السؤال") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                singleLine = false,
                maxLines = 5
            )

            OutlinedTextField(
                value = answer,
                onValueChange = { answer = it },
                label = { Text("الإجابة") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                singleLine = false,
                maxLines = 5
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                SoftButton(
                    text = BUTTON_TEXTS["clear"],
                    onClick = {
                        question = ""
                        answer = ""
                    },
                    modifier = Modifier.weight(1f)
                )
                BigButton(
                    text = BUTTON_TEXTS["save"],
                    onClick = {
                        if (question.isNotBlank() && answer.isNotBlank()) {
                            onSave(question.trim(), answer.trim())
                        }
                    },
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }

    if (showDeleteDialog) {
        ConfirmDialog(
            title = CONFIRM_DELETE_TITLE,
            confirm = BUTTON_TEXTS["delete"],
            cancel = BUTTON_TEXTS["cancel"],
            onConfirm = {
                showDeleteDialog = false
                onCancel()
            },
            onDismiss = { showDeleteDialog = false }
        )
    }
}
