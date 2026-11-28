package com.sabry.flashcards

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Star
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppRoot() {
    val navController = rememberNavController()
    var cards by remember { mutableStateOf<List<FlashCard>>(emptyList()) }
    var currentIndex by remember { mutableStateOf(0) }
    var isFlipped by remember { mutableStateOf(false) }

    NavHost(
        navController = navController,
        startDestination = "groups",
        modifier = Modifier.fillMaxSize()
    ) {
        composable("groups") {
            GroupsScreen(
                cards = cards,
                onNavigateToCards = { navController.navigate("cards") },
                onAddNew = { navController.navigate("add") },
                onDelete = { id ->
                    cards = cards.filter { it.id != id }
                }
            )
        }

        composable("cards") {
            CardsScreen(
                cards = cards,
                currentIndex = currentIndex,
                onFlip = { isFlipped = !isFlipped },
                onNext = {
                    if (currentIndex < cards.lastIndex) {
                        currentIndex++
                        isFlipped = false
                    }
                },
                onPrev = {
                    if (currentIndex > 0) {
                        currentIndex--
                        isFlipped = false
                    }
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable("add") {
            AddCardScreen(
                onSave = { question, answer ->
                    val newCard = FlashCard(
                        id = cards.maxOfOrNull { it.id }?.plus(1) ?: 1,
                        question = question,
                        answer = answer
                    )
                    cards = cards + newCard
                    navController.popBackStack()
                },
                onCancel = { navController.popBackStack() }
            )
        }
    }
}
