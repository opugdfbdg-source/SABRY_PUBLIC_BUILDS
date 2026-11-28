package com.sabry.unitconverter

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

@Composable
fun AppRoot() {
    val context = LocalContext.current
    val store = rememberStore("unit_converter_prefs")
    val navController = rememberNavController()
    val mainVm = viewModel<MainViewModel>()
    val converterVm = viewModel<ConverterViewModel>()
    val favoritesVm = viewModel<FavoritesViewModel>()

    NavHost(
        navController = navController,
        startDestination = "main",
        builder = {
            composable("main") {
                MainScreen(
                    onSelectCategory = { category ->
                        navController.navigate("converter?category=${category.id}&from=${category.units.first().id}&to=${category.units.last().id}&value=0")
                    }
                )
            }
            composable(
                route = "converter?category={category}&from={from}&to={to}&value={value}",
                arguments = listOf(
                    navArgument("category") { type = NavType.StringType },
                    navArgument("from") { type = NavType.StringType },
                    navArgument("to") { type = NavType.StringType },
                    navArgument("value") { type = NavType.StringType }
                )
            ) { backStackEntry ->
                val categoryStr = backStackEntry.arguments?.getString("category") ?: ""
                val fromStr = backStackEntry.arguments?.getString("from") ?: ""
                val toStr = backStackEntry.arguments?.getString("to") ?: ""
                val valueStr = backStackEntry.arguments?.getString("value") ?: "0"

                val category = mainVm.categories.find { it.id == categoryStr } ?: mainVm.categories.first()
                val fromUnit = category.units.find { it.id == fromStr } ?: category.units.first()
                val toUnit = category.units.find { it.id == toStr } ?: category.units.last()
                val value = valueStr.toDoubleOrNull() ?: 0.0

                ConverterScreen(
                    category = category,
                    fromUnit = fromUnit,
                    toUnit = toUnit,
                    initialValue = value,
                    onBack = { navController.popBackStack() },
                    onSave = { result ->
                        val db = AppDatabase.getInstance(context)
                        converterVm.saveResult(db, result)
                    }
                )
            }
            composable("favorites") {
                FavoritesScreen(
                    onBack = { navController.popBackStack() },
                    onDelete = { result ->
                        val db = AppDatabase.getInstance(context)
                        favoritesVm.deleteResult(db, result)
                    }
                )
            }
        }
    )
}
