package com.sabry.shoppinglist

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

@Composable
fun AppRoot() {
    val navController = rememberNavController()
    val viewModel = remember { ShoppingViewModel() }

    NavHost(
        navController = navController,
        startDestination = "home",
        modifier = Modifier.fillMaxSize()
    ) {
        composable("home") {
            ShoppingScreen(
                viewModel = viewModel,
                onAddItem = { navController.navigate("add") },
                onSettings = { navController.navigate("settings") }
            )
        }
        composable(
            route = "add",
            arguments = listOf(navArgument("itemId") { type = NavType.LongType })
        ) { backStackEntry ->
            val itemId = backStackEntry.arguments?.getLong("itemId")
            AddItemScreen(
                onSave = { name, price, quantity, category ->
                    viewModel.addItem(name, price, quantity, category)
                    navController.popBackStack()
                },
                onDismiss = { navController.popBackStack() }
            )
        }
        composable("settings") {
            SettingsScreen(onBack = { navController.popBackStack() })
        }
    }
}
