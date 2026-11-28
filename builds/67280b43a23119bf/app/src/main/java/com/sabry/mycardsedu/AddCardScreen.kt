package com.sabry.mycardsedu.ui

import androidx.lifecycle.viewmodel.compose.viewModel

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddCardScreen(
    viewModel: GroupsViewModel,
    onBack: () -> Unit,
    onCardAdded: () -> Unit
) {
    var question by remember { mutableStateOf("") }
    var answer by remember { mutableStateOf("") }
    var selectedGroupIndex by remember { mutableStateOf(-1) }
    var groups by remember { mutableStateOf<List<Group>>(emptyList()) }
    var isLoading by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        val g = viewModel.groups.value
        groups = g
        if (g.isNotEmpty()) selectedGroupIndex = 0
    }

    AppScreen(
        title = "إضافة بطاقة جديدة",
        onBack = onBack,
        scroll = true,
        actions = {
            BigButton(
                text = "حفظ",
                onClick = {
                    if (question.isBlank() || answer.isBlank()) return@BigButton
                    if (selectedGroupIndex < 0 || selectedGroupIndex >= groups.size) return@BigButton
                    val group = groups[selectedGroupIndex]
                    viewModel.addCard(question, answer, group.id)
                    onCardAdded()
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = !question.isBlank() && !answer.isBlank() && selectedGroupIndex >= 0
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
            OutlinedTextField(
                value = question,
                onValueChange = { question = it },
                label = { Text("السؤال") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
            )

            OutlinedTextField(
                value = answer,
                onValueChange = { answer = it },
                label = { Text("الجواب") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
            )

            if (groups.isNotEmpty()) {
                Text("اختر المجموعة:", style = MaterialTheme.typography.titleMedium)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    groups.forEachIndexed { index, group ->
                        FilterChip(
                            selected = selectedGroupIndex == index,
                            onClick = { selectedGroupIndex = index },
                            label = { Text(group.name) }
                        )
                    }
                }
            } else {
                EmptyState(text = "لا توجد مجموعات. أضف مجموعة أولاً.")
            }
        }
    }
}
