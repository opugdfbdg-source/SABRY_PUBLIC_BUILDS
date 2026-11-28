package com.sabry.pomodoro

import androidx.compose.material3.*

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHost
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

@Composable
fun AppRoot() {
    val navController = rememberNavController()
    var settings by remember { mutableStateOf(PomodoroSettings()) }
    var sessionsCount by remember { mutableStateOf(0) }

    NavHost(
        navController = navController,
        startDestination = "timer",
        modifier = Modifier.fillMaxSize()
    ) {
        composable("timer") {
            TimerScreen(
                settings = settings,
                onSettingsClick = { navController.navigate("settings") },
                onSessionsClick = { navController.navigate("sessions") },
                onComplete = {
                    sessionsCount++
                    navController.popBackStack()
                }
            )
        }
        composable("settings") {
            SettingsScreen(
                settings = settings,
                onSave = { newSettings ->
                    settings = newSettings
                    navController.popBackStack()
                },
                onBack = { navController.popBackStack() }
            )
        }
        composable("sessions") {
            SessionsScreen(
                sessionCount = sessionsCount,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
