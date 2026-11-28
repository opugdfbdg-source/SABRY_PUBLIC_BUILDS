package com.sabry.quiz

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHost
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
        startDestination = "home",
        modifier = Modifier.padding(16.dp)
    ) {
        composable("home") {
            HomeScreen(
                onStart = {
                    navController.navigate("quiz")
                }
            )
        }
        
        composable(
            route = "quiz",
            arguments = listOf(
                navArgument("result") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->
            val resultJson = backStackEntry.arguments?.getString("result")
            val result = if (resultJson != null) {
                val parts = resultJson.split("|")
                if (parts.size == 3) {
                    QuizResult(
                        score = parts[0].toInt(),
                        total = parts[1].toInt(),
                        date = parts[2]
                    )
                } else {
                    QuizResult(0, 0, "")
                }
            } else {
                QuizResult(0, 0, "")
            }
            
            ResultScreen(
                result = result,
                bestScore = 0,
                onRestart = {
                    navController.popBackStack()
                    navController.navigate("quiz")
                },
                onHome = {
                    navController.popBackStack()
                    navController.navigate("home")
                }
            )
        }
    }
}
