package com.sabry.mycardsedu

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.List
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

@OptIn(ExperimentalMaterial3Api::class)
fun AppRoot() {
    val navController = rememberNavController()
    val db = AppDatabase.get(null)
    
    NavHost(
        navController = navController,
        startDestination = "groups",
        modifier = Modifier.padding(16.dp)
    ) {
        composable("groups") {
            GroupsScreen(
                viewModel = viewModel { GroupsViewModel(db.groupDao(), db.cardDao()) },
                onNavigateToQuiz = { groupId ->
                    navController.navigate("quiz/$groupId")
                },
                onAddGroup = {
                    navController.navigate("add_card")
                }
            )
        }
        
        composable("quiz/{groupId}", arguments = listOf(navArgument("groupId") { type = NavType.LongType })) { backStackEntry ->
            val groupId = backStackEntry.arguments?.getLong("groupId") ?: 0L
            QuizScreen(
                viewModel = viewModel { QuizViewModel(db.cardDao()) },
                onBack = {
                    navController.popBackStack()
                },
                onResult = { score ->
                    // Handle result if needed
                }
            )
        }
        
        composable("add_card") {
            AddCardScreen(
                viewModel = viewModel { GroupsViewModel(db.groupDao(), db.cardDao()) },
                onBack = {
                    navController.popBackStack()
                },
                onCardAdded = {
                    navController.popBackStack()
                }
            )
        }
    }
}
