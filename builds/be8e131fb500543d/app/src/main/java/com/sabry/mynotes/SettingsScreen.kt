package com.sabry.mynotes

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SettingsScreen(isDarkMode: Boolean, onToggleDarkMode: (Boolean) -> Unit) {
    var selectedCategory by remember { mutableStateOf(0) }

    AppScreen(
        title = "الإعدادات",
        scroll = true,
        content = {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp)
            ) {
                Text(
                    text = "المظهر",
                    style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                SwitchRow(
                    label = "الوضع الداكن",
                    checked = isDarkMode,
                    onChange = { onToggleDarkMode(it) }
                )

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "تصنيفات الملاحظات",
                    style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                ChipRow(
                    options = Categories,
                    selected = selectedCategory,
                    onSelect = { selectedCategory = it }
                )

                Spacer(modifier = Modifier.height(32.dp))

                Text(
                    text = "حول التطبيق",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                InfoCard(title = "الإصدار", value = "1.0.0")
                Spacer(modifier = Modifier.height(8.dp))
                InfoCard(title = "اللغة", value = "العربية")
            }
        }
    )
}
