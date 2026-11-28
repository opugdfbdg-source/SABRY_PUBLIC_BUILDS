package com.sabry.mynotes

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppRoot() {
    val navController = rememberNavController()
    val notes by remember { mutableStateOf(listOf<Note>()) }

    NavHost(
        navController = navController,
        startDestination = "list",
        modifier = Modifier.fillMaxSize()
    ) {
        composable("list") {
            NoteListScreen(
                notes = notes,
                onSearch = {},
                onAddNote = { navController.navigate("edit") },
                onEditNote = { note -> navController.navigate("edit/${note.id}") },
                onDeleteNote = { /* Handle delete */ }
            )
        }
        composable(
            route = "edit/{noteId}",
            arguments = listOf(navArgument("noteId") { type = NavType.StringType })
        ) { backStackEntry ->
            val noteId = backStackEntry.arguments?.getString("noteId")
            val note = if (noteId != null) Note(
                id = noteId,
                title = "",
                content = "",
                date = "",
                category = "عام"
            ) else null
            NoteEditorScreen(
                note = note,
                onSave = { title, content, category ->
                    navController.popBackStack()
                },
                onCancel = { navController.popBackStack() }
            )
        }
        composable("settings") {
            SettingsScreen(
                isDarkMode = false,
                onToggleDarkMode = {}
            )
        }
    }
}
