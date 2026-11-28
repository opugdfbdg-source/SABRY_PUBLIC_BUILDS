package com.sabry.unitconverter

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

@Composable
fun AppRoot() {
    val navController = rememberNavController()
    var currentScreen by remember { mutableStateOf("conversion") }

    NavHost(
        navController = navController,
        startDestination = "conversion",
        modifier = Modifier.padding(16.dp)
    ) {
        composable("conversion") {
            ConversionScreen(
                viewModel = viewModel(),
                onNavigateToFavorites = {
                    currentScreen = "favorites"
                    navController.navigate("favorites")
                }
            )
        }
        composable(
            route = "favorites",
            arguments = listOf(navArgument("id") { type = androidx.navigation.NavType.LongType })
        ) { backStackEntry ->
            FavoritesScreen(
                viewModel = viewModel(),
                onBack = {
                    currentScreen = "conversion"
                    navController.popBackStack()
                }
            )
        }
    }
}
