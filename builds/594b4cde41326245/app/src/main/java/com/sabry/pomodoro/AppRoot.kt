package com.sabry.pomodoro

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*

import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable

@Composable
fun AppRoot() {
    var screen by rememberSaveable { mutableStateOf<String>("timer") }

    when (screen) {
        "settings" -> SettingsScreen(onBack = { screen = "timer" })
        "history" -> HistoryScreen(onBack = { screen = "timer" })
        else -> TimerScreen(
            onNavigateSettings = { screen = "settings" },
            onNavigateHistory = { screen = "history" }
        )
    }
}
