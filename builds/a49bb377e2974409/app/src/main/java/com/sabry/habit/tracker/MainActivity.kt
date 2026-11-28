package com.sabry.habit.tracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val vm: AppViewModel = viewModel()
            val sys = isSystemInDarkTheme()
            val dark by vm.dark.collectAsState()
            AppTheme(dark = dark ?: sys) {
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                    val nav = rememberNavController()
                    val go: (String) -> Unit = { r -> nav.navigate(r) { popUpTo("home"); launchSingleTop = true } }
                    NavHost(nav, startDestination = "home") {
                        composable("home") { ListScreen(vm, onOpen = { nav.navigate("edit/" + it) }, onNavigate = go) }
                        composable("edit/{id}", arguments = listOf(navArgument("id") { type = NavType.LongType })) { e ->
                            EditScreen(vm, e.arguments?.getLong("id") ?: 0L, onBack = { nav.popBackStack() })
                        }
                        composable("stats") { StatsScreen(vm, onNavigate = go) }
                        composable("settings") { SettingsScreen(vm, sys, onNavigate = go) }
                    }
                }
            }
        }
    }
}
