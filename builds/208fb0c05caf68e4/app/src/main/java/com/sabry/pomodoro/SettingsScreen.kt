package com.sabry.pomodoro

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    settings: PomodoroSettings,
    onSave: (PomodoroSettings) -> Unit,
    onBack: () -> Unit
) {
    var workMinutes by remember { mutableInt(settings.workMinutes) }
    var breakMinutes by remember { mutableInt(settings.breakMinutes) }

    AppScreen(
        title = SettingsTitle,
        onBack = onBack,
        actions = {
            IconButton(onClick = {
                onSave(PomodoroSettings(workMinutes, breakMinutes))
            }) {
                Icon(Icons.Filled.Check, contentDescription = "حفظ")
            }
        }
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = workMinutes.toString(),
                onValueChange = {
                    val newValue = it.toIntOrNull() ?: 0
                    workMinutes = newValue.coerceIn(1, 120)
                },
                label = { Text(WorkLabel) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = breakMinutes.toString(),
                onValueChange = {
                    val newValue = it.toIntOrNull() ?: 0
                    breakMinutes = newValue.coerceIn(1, 60)
                },
                label = { Text(BreakLabel) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(24.dp))

            BigButton(
                text = StartButton,
                onClick = {
                    onSave(PomodoroSettings(workMinutes, breakMinutes))
                },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

private fun rememberInt(initial: Int): MutableState<Int> {
    return mutableStateOf(initial)
}

private fun MutableState<Int>.setValue(value: Int) {
    this.value = value
}

private fun MutableState<Int>.getValue(): Int {
    return this.value
}

private val Int.get: Int
    get() = this

private val Int.set: Int
    set(value) {
        // Placeholder for setter logic if needed
    }
