package com.sabry.pomodoro

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(onBack: () -> Unit) {
    var workMinutes by mutableIntStateOf(loadSettings().workMinutes)
    var breakMinutes by mutableIntStateOf(loadSettings().breakMinutes)

    AppScreen(
        title = "الإعدادات",
        onBack = onBack,
        actions = {
            androidx.compose.material.icons.filled.Settings
        }
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = "مدة العمل (دقائق)", style = androidx.compose.ui.text.style.TextStyle(fontSize = 18.sp))
            ChipRow(
                options = listOf("15", "25", "30", "45", "60"),
                selected = workMinutes,
                onSelect = { workMinutes = it }
            )

            Text(text = "مدة الراحة (دقائق)", style = androidx.compose.ui.text.style.TextStyle(fontSize = 18.sp))
            ChipRow(
                options = listOf("5", "10", "15", "20"),
                selected = breakMinutes,
                onSelect = { breakMinutes = it }
            )

            BigButton(
                text = "حفظ الإعدادات",
                onClick = {
                    saveSettings(PomodoroSettings(workMinutes, breakMinutes))
                }
            )
        }
    }
}
