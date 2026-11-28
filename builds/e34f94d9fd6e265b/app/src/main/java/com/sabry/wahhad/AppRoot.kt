package com.sabry.wahhad

import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
fun AppRoot() {
    var currentScreen by remember { mutableStateOf("convert") }

    AppScreen(
        title = "واحد - محول الوحدات",
        scroll = false,
        actions = {
            TextButton(onClick = { currentScreen = "favorites" }) {
                Text("المفضلة")
            }
        },
        bottomBar = {
            Text(
                text = "اضغط على 'المفضلة' لعرض التحويلات المحفوظة",
                modifier = Modifier.padding(16.dp)
            )
        },
        content = {
            when (currentScreen) {
                "convert" -> ConvertScreen(onBack = {})
                "favorites" -> FavoritesScreen(onBack = { currentScreen = "convert" })
            }
        }
    )
}
