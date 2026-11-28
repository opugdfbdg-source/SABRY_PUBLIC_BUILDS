package com.sabry.flashcards

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddCardScreen(
    groupId: String,
    onSave: (Card) -> Unit,
    onBack: () -> Unit
) {
    var frontText by remember { mutableStateOf("") }
    var backText by remember { mutableStateOf("") }
    var frontError by remember { mutableStateOf<String?>(null) }
    var backError by remember { mutableStateOf<String?>(null) }

    AppScreen(
        title = "إضافة بطاقة جديدة",
        onBack = onBack,
        scroll = true,
        actions = {
            IconButton(onClick = {
                val f = frontText.trim()
                val b = backText.trim()
                var valid = true
                if (f.isEmpty()) {
                    frontError = "الحقل الأول فارغ"
                    valid = false
                } else {
                    frontError = null
                }
                if (b.isEmpty()) {
                    backError = "الحقل الثاني فارغ"
                    valid = false
                } else {
                    backError = null
                }
                if (valid) {
                    val newCard = Card(
                        id = System.currentTimeMillis().toString(),
                        groupId = groupId,
                        front = f,
                        back = b
                    )
                    onSave(newCard)
                }
            }) {
                Icon(Icons.Filled.Save, contentDescription = "حفظ")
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
                text = "أدخل السؤال (الوجه الأمامي)",
                style = MaterialTheme.typography.titleMedium
            )
            OutlinedTextField(
                value = frontText,
                onValueChange = { frontText = it },
                label = { Text("السؤال") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = false,
                maxLines = 3,
                isError = frontError != null,
                supportingText = { if (frontError != null) Text(frontError!!) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "أدخل الجواب (الوجه الخلفي)",
                style = MaterialTheme.typography.titleMedium
            )
            OutlinedTextField(
                value = backText,
                onValueChange = { backText = it },
                label = { Text("الجواب") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = false,
                maxLines = 3,
                isError = backError != null,
                supportingText = { if (backError != null) Text(backError!!) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
            )

            Spacer(modifier = Modifier.weight(1f))

            BigButton(
                text = "حفظ البطاقة",
                onClick = {
                    val f = frontText.trim()
                    val b = backText.trim()
                    var valid = true
                    if (f.isEmpty()) {
                        frontError = "الحقل الأول فارغ"
                        valid = false
                    } else {
                        frontError = null
                    }
                    if (b.isEmpty()) {
                        backError = "الحقل الثاني فارغ"
                        valid = false
                    } else {
                        backError = null
                    }
                    if (valid) {
                        val newCard = Card(
                            id = System.currentTimeMillis().toString(),
                            groupId = groupId,
                            front = f,
                            back = b
                        )
                        onSave(newCard)
                    }
                }
            )
        }
    }
}
