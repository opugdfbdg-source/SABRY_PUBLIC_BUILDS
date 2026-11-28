package com.sabry.flashcardsar

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.MutableStateFlow

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHost
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.ui.text.style.TextAlign

// ViewModel for AppRoot
class AppViewModel(application: androidx.lifecycle.Application) : androidx.lifecycle.AndroidViewModel(application) {
    private val _groups = MutableStateFlow<List<Group>>(emptyList())
    val groups: StateFlow<List<Group>> = _groups

    private val _cards = MutableStateFlow<List<Card>>(emptyList())
    val cards: StateFlow<List<Card>> = _cards

    private val _currentGroupId = MutableStateFlow<Long?>(null)
    val currentGroupId: StateFlow<Long?> = _currentGroupId

    fun loadInitialData() {
        // In a real app, this would load from Room database
        // For now, we'll use the default data from Models.kt
        _groups.value = DefaultGroups
        _cards.value = DefaultCards
    }

    fun setGroupId(groupId: Long?) {
        _currentGroupId.value = groupId
    }
}

@Composable
fun AppRoot() {
    val navController = rememberNavController()
    val viewModel = viewModel<AppViewModel>()
    
    // Load initial data when the app starts
    LaunchedEffect(Unit) {
        viewModel.loadInitialData()
    }

    NavHost(
        navController = navController,
        startDestination = "groups",
        modifier = Modifier.fillMaxSize()
    ) {
        composable("groups") {
            GroupsScreen(
                groups = viewModel.groups.value,
                onNavigateToGroup = { groupId ->
                    viewModel.setGroupId(groupId)
                    navController.navigate("cards/$groupId")
                },
                onAddGroup = {
                    // Navigate to add group screen (not implemented in this file)
                    // For now, we'll just show a toast or do nothing
                },
                onDeleteGroup = { groupId ->
                    // Handle group deletion
                }
            )
        }

        composable(
            route = "cards/{groupId}",
            arguments = listOf(navArgument("groupId") { type = NavType.LongType })
        ) { backStackEntry ->
            val groupId = backStackEntry.arguments?.getLong("groupId") ?: 0L
            CardsScreen(
                cards = viewModel.cards.value.filter { it.groupId == groupId },
                onAddCard = {
                    // Navigate to add card screen
                    navController.navigate("addCard/$groupId")
                },
                onDeleteCard = { cardId ->
                    // Handle card deletion
                },
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = "addCard/{groupId}",
            arguments = listOf(navArgument("groupId") { type = NavType.LongType })
        ) { backStackEntry ->
            val groupId = backStackEntry.arguments?.getLong("groupId") ?: 0L
            AddCardScreen(
                groupId = groupId,
                onSave = { question, answer ->
                    // Save the new card
                    // In a real app, this would add to the database
                },
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
