package com.sabry.flashcards

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*

import androidx.compose.runtime.*
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

@Composable
fun AppRoot() {
    val navController = rememberNavController()
    
    NavHost(
        navController = navController,
        startDestination = "groups"
    ) {
        composable("groups") {
            GroupsScreen(
                groups = emptyList(),
                onAddGroup = { navController.navigate("add_group") },
                onEditGroup = { group -> navController.navigate("edit_group/${group.id}") },
                onDeleteGroup = { group -> /* handle delete */ },
                onNavigateToCards = { group -> navController.navigate("cards/${group.id}") }
            )
        }
        
        composable("add_group") {
            // AddGroupScreen implementation
        }
        
        composable("edit_group/{groupId}", arguments = listOf(navArgument("groupId") { type = NavType.LongType })) { backStackEntry ->
            val groupId = backStackEntry.arguments?.getLong("groupId") ?: 0L
            // EditGroupScreen implementation
        }
        
        composable("cards/{groupId}", arguments = listOf(navArgument("groupId") { type = NavType.LongType })) { backStackEntry ->
            val groupId = backStackEntry.arguments?.getLong("groupId") ?: 0L
            CardsScreen(
                cards = emptyList(),
                onAddCard = { navController.navigate("add_card/$groupId") },
                onEditCard = { card -> navController.navigate("edit_card/${card.id}") },
                onDeleteCard = { card -> /* handle delete */ },
                onNavigateToAdd = { }
            )
        }
        
        composable("add_card/{groupId}", arguments = listOf(navArgument("groupId") { type = NavType.LongType })) { backStackEntry ->
            val groupId = backStackEntry.arguments?.getLong("groupId") ?: 0L
            AddCardScreen(
                onSave = { card -> navController.popBackStack() },
                onCancel = { navController.popBackStack() }
            )
        }
        
        composable("edit_card/{cardId}", arguments = listOf(navArgument("cardId") { type = NavType.LongType })) { backStackEntry ->
            val cardId = backStackEntry.arguments?.getLong("cardId") ?: 0L
            // EditCardScreen implementation
        }
        
        composable("review/{groupId}", arguments = listOf(navArgument("groupId") { type = NavType.LongType })) { backStackEntry ->
            val groupId = backStackEntry.arguments?.getLong("groupId") ?: 0L
            ReviewScreen(
                cards = emptyList(),
                onBack = { navController.popBackStack() }
            )
        }
    }
}
