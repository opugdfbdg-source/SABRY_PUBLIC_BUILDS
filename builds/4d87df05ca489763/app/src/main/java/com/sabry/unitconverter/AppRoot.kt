package com.sabry.unitconverter

import androidx.compose.foundation.layout.*

import androidx.compose.material.icons.automirrored.filled.Settings
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.sabry.unitconverter.ui.theme.AppTheme
import com.sabry.unitconverter.data.*
import com.sabry.unitconverter.viewmodel.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppRoot() {
    val viewModel: MainViewModel = viewModel()
    var currentScreen by rememberSaveable { mutableStateOf(0) }
    val tabs = listOf("تحويل", "المفضلة")

    AppTheme {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text(AppStrings.homeTitle) },
                    actions = {
                        IconButton(onClick = { viewModel.toggleDarkMode() }) {
                            Icon(Icons.AutoMirrored.Filled.Settings, contentDescription = "الإعدادات")
                        }
                    }
                )
            },
            bottomBar = {
                NavigationBar {
                    tabs.forEachIndexed { index, label ->
                        NavigationBarItem(
                            selected = currentScreen == index,
                            onClick = { currentScreen = index },
                            icon = {
                                Icon(
                                    if (index == 0) Icons.Filled.Home else Icons.Filled.List,
                                    contentDescription = label
                                )
                            },
                            label = { Text(label) }
                        )
                    }
                }
            }
        ) { padding ->
            Column(modifier = Modifier.padding(padding).fillMaxSize()) {
                when (currentScreen) {
                    0 -> HomeScreen(onNavigateToFavorites = { currentScreen = 1 })
                    1 -> FavoritesScreen(onBack = { currentScreen = 0 }, onDelete = { viewModel.removeFavorite(it) })
                }
            }
        }
    }
}
