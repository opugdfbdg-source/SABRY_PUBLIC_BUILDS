package com.sabry.flashcardsar

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddCardScreen(
    groupId: Long,
    onSave: (String, String) -> Unit,
    onBack: () -> Unit
) {
    var question by remember { mutableStateOf("") }
    var answer by remember { mutableStateOf("") }
    var isSaving by remember { mutableStateOf(false) }

    AppScreen(
        title = "إضافة بطاقة جديدة",
        onBack = onBack,
        scroll = true,
        actions = {
            IconButton(onClick = {
                if (question.isNotBlank() && answer.isNotBlank()) {
                    isSaving = true
                    onSave(question, answer)
                    isSaving = false
                }
            }) {
                Icon(
                    Icons.Filled.Save,
                    contentDescription = "حفظ البطاقة",
                    tint = if (question.isNotBlank() && answer.isNotBlank()) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        },
        content = {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = "مجموعة رقم: $groupId",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                OutlinedTextField(
                    value = question,
                    onValueChange = { question = it },
                    label = { Text("السؤال") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = false,
                    minLines = 3,
                    maxLines = 5,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                    placeholder = { Text("أدخل السؤال هنا...") },
                    supportingText = {
                        if (question.isBlank()) {
                            Text("الحقل مطلوب", color = MaterialTheme.colorScheme.error)
                        }
                    },
                    isError = question.isBlank() && isSaving
                )

                OutlinedTextField(
                    value = answer,
                    onValueChange = { answer = it },
                    label = { Text("الجواب") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = false,
                    minLines = 3,
                    maxLines = 5,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                    placeholder = { Text("أدخل الجواب هنا...") },
                    supportingText = {
                        if (answer.isBlank()) {
                            Text("الحقل مطلوب", color = MaterialTheme.colorScheme.error)
                        }
                    },
                    isError = answer.isBlank() && isSaving
                )

                Spacer(modifier = Modifier.height(24.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    BigButton(
                        text = "حفظ البطاقة",
                        onClick = {
                            if (question.isNotBlank() && answer.isNotBlank()) {
                                isSaving = true
                                onSave(question, answer)
                                isSaving = false
                            }
                        },
                        modifier = Modifier.weight(1f),
                        enabled = question.isNotBlank() && answer.isNotBlank() && !isSaving
                    )

                    SoftButton(
                        text = "إلغاء",
                        onClick = onBack,
                        modifier = Modifier.weight(1f)
                    )
                }

                if (isSaving) {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.CenterHorizontally),
                        strokeWidth = 2.dp
                    )
                }
            }
        }
    )
}
