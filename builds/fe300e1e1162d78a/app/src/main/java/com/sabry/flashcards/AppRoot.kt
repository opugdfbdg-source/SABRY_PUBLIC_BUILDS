package com.sabry.flashcards

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

@Composable
fun AppRoot(viewModel: AppViewModel = viewModel()) {
    val navController = rememberNavController()
    var darkMode by remember { mutableStateOf(viewModel.isDarkMode.value) }

    AppTheme(dark = darkMode) {
        NavHost(
            navController = navController,
            startDestination = "groups"
        ) {
            composable("groups") {
                GroupsScreen(
                    groups = viewModel.groups,
                    onGroupClick = { groupId ->
                        navController.navigate("cards/$groupId")
                    },
                    onAddGroup = {
                        navController.navigate("add_group")
                    }
                )
            }

            composable(
                route = "cards/{groupId}",
                arguments = listOf(navArgument("groupId") { type = NavType.StringType })
            ) { backStackEntry ->
                val groupId = backStackEntry.arguments?.getString("groupId") ?: ""
                val cards = viewModel.getCardsForGroup(groupId)
                CardsScreen(
                    cards = cards,
                    onBack = { navController.popBackStack() },
                    onAddCard = {
                        navController.navigate("add_card/$groupId")
                    }
                )
            }

            composable(
                route = "add_card/{groupId}",
                arguments = listOf(navArgument("groupId") { type = NavType.StringType })
            ) { backStackEntry ->
                val groupId = backStackEntry.arguments?.getString("groupId") ?: ""
                AddCardScreen(
                    groupId = groupId,
                    onSave = { card ->
                        viewModel.addCard(card)
                        navController.popBackStack()
                    },
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}
