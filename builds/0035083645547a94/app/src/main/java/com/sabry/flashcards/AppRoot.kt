package com.sabry.flashcards

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.lifecycle.viewmodel.compose.viewModel

import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.NavType
import androidx.navigation.navArgument

@Composable
fun AppRoot(viewModel: CardsViewModel, modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "groups", modifier = modifier) {
        composable("groups") {
            GroupsScreen(
                onSelectGroup = { groupId ->
                    navController.navigate("cards/$groupId")
                },
                onAddGroup = {
                    navController.navigate("add_group")
                }
            )
        }
        composable("cards/{groupId}", arguments = listOf(navArgument("groupId") { type = NavType.LongType })) { backStackEntry ->
            val groupId = backStackEntry.arguments?.getLong("groupId") ?: 0L
            val cards = viewModel.getCardsByGroup(groupId)
            FlashcardPlayerScreen(
                cards = cards,
                onBack = { navController.popBackStack() }
            )
        }
        composable("add_card/{groupId}", arguments = listOf(navArgument("groupId") { type = NavType.LongType })) { backStackEntry ->
            val groupId = backStackEntry.arguments?.getLong("groupId") ?: 0L
            AddCardScreen(
                onBack = { navController.popBackStack() },
                onSave = { card ->
                    viewModel.addCard(card)
                    navController.popBackStack()
                }
            )
        }
    }
}
