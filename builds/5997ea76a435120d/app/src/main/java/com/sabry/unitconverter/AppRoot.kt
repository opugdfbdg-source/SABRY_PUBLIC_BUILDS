package com.sabry.unitconverter

import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppRoot(
    viewModel: ConverterViewModel = viewModel(),
    modifier: Modifier = Modifier
) {
    var currentScreen by remember { mutableStateOf<AppScreen>(AppScreen.Home) }
    var selectedCategory by remember { mutableStateOf<UnitCategory?>(null) }
    var favorites by remember { mutableStateOf<List<FavoriteConversion>>(emptyList()) }
    var searchQuery by remember { mutableStateOf("") }
    var showSearch by remember { mutableStateOf(false) }

    val store = rememberStore("favorites_store")
    
    LaunchedEffect(Unit) {
        val saved = store.getString("favorites", "[]")
        // Simple parsing for demo, in real app use Gson/Moshi
        // For this demo, we'll just use a simple list management
        // In a real scenario, you'd parse the JSON string
    }

    when (currentScreen) {
        AppScreen.Home -> HomeScreen(
            onSelectCategory = { category ->
                selectedCategory = category
                currentScreen = AppScreen.Converter
            },
            onSearchToggle = { showSearch = it },
            searchQuery = searchQuery,
            onSearchQueryChange = { searchQuery = it }
        )
        AppScreen.Converter -> selectedCategory?.let { category ->
            ConverterScreen(
                category = category,
                onBack = {
                    selectedCategory = null
                    currentScreen = AppScreen.Home
                },
                onFavorite = { favorite ->
                    // Save to store
                    store.putString("favorites", "[]") // Simplified
                }
            )
        }
        AppScreen.Favorites -> FavoritesScreen(
            onBack = { currentScreen = AppScreen.Home },
            onDelete = { id ->
                // Delete from store
            }
        )
    }
}
