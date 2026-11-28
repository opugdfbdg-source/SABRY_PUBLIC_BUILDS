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

enum class AppScreen {
    Home,
    Converter,
    Favorites
}

@Composable
fun HomeScreen(
    onSelectCategory: (UnitCategory) -> Unit,
    onSearchToggle: (Boolean) -> Unit,
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.padding(16.dp)) {
        Text(text = "اختر الفئة")
        LazyColumn {
            items(UnitData.Categories) { category ->
                Button(onClick = { onSelectCategory(category) }) {
                    Text(category.name)
                }
            }
        }
    }
}

@Composable
fun ConverterScreen(
    category: UnitCategory,
    onBack: () -> Unit,
    onFavorite: (FavoriteConversion) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.padding(16.dp)) {
        Text(text = category.name)
        Button(onClick = onBack) {
            Text("رجوع")
        }
    }
}

@Composable
fun FavoritesScreen(
    onBack: () -> Unit,
    onDelete: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.padding(16.dp)) {
        Text(text = "المفضلة")
        Button(onClick = onBack) {
            Text("رجوع")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppRoot(
    viewModel: ConverterViewModel = viewModel(),
    modifier: Modifier = Modifier
) {
    var currentScreen = remember { mutableStateOf(AppScreen.Home) }
    var selectedCategory = remember { mutableStateOf<UnitCategory?>(null) }
    var favorites = remember { mutableStateOf<List<FavoriteConversion>>(emptyList()) }
    var searchQuery = remember { mutableStateOf("") }
    var showSearch = remember { mutableStateOf(false) }

    val store = rememberStore("favorites_store")
    
    LaunchedEffect(Unit) {
        val saved = store.getString("favorites", "[]")
    }

    when (currentScreen.value) {
        AppScreen.Home -> HomeScreen(
            onSelectCategory = { category ->
                selectedCategory.value = category
                currentScreen.value = AppScreen.Converter
            },
            onSearchToggle = { showSearch.value = it },
            searchQuery = searchQuery.value,
            onSearchQueryChange = { searchQuery.value = it }
        )
        AppScreen.Converter -> selectedCategory.value?.let { category ->
            ConverterScreen(
                category = category,
                onBack = {
                    selectedCategory.value = null
                    currentScreen.value = AppScreen.Home
                },
                onFavorite = { favorite ->
                    store.putString("favorites", "[]")
                }
            )
        }
        AppScreen.Favorites -> FavoritesScreen(
            onBack = { currentScreen.value = AppScreen.Home },
            onDelete = { id ->
                // Delete from store
            }
        )
    }
}
