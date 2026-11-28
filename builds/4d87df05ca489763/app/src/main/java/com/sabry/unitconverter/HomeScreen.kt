package com.sabry.unitconverter

import androidx.compose.foundation.lazy.items

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(onNavigateToFavorites: () -> Unit) {
    var selectedType by remember { mutableStateOf<String?>(null) }

    AppScreen(
        title = AppStrings.homeTitle,
        onBack = null,
        scroll = true,
        actions = {
            IconButton(onClick = { onNavigateToFavorites() }) {
                Icon(
                    imageVector = Icons.Outlined.Star,
                    contentDescription = AppStrings.favoriteTitle
                )
            }
        }
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            Text(
                text = "اختر نوع التحويل",
                style = MaterialTheme.typography.headlineMedium,
                textAlign = TextAlign.Center
            )

            LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(UnitData.lengths.size) { index ->
                    ChoiceCard(
                        text = UnitData.lengths[index],
                        state = if (selectedType == UnitData.lengths[index]) 3 else 0,
                        enabled = true,
                        onClick = { selectedType = UnitData.lengths[index] }
                    )
                }
                items(UnitData.weights.size) { index ->
                    ChoiceCard(
                        text = UnitData.weights[index],
                        state = if (selectedType == UnitData.weights[index]) 3 else 0,
                        enabled = true,
                        onClick = { selectedType = UnitData.weights[index] }
                    )
                }
                items(UnitData.temperatures.size) { index ->
                    ChoiceCard(
                        text = UnitData.temperatures[index],
                        state = if (selectedType == UnitData.temperatures[index]) 3 else 0,
                        enabled = true,
                        onClick = { selectedType = UnitData.temperatures[index] }
                    )
                }
            }

            if (selectedType != null) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = "تم اختيار: $selectedType",
                        style = MaterialTheme.typography.bodyLarge
                    )
                    BigButton(
                        text = "ابدأ التحويل",
                        onClick = { /* Navigate to ConverterScreen with selectedType */ }
                    )
                }
            } else {
                EmptyState(text = "اختر نوع التحويل للبدء")
            }
        }
    }
}
