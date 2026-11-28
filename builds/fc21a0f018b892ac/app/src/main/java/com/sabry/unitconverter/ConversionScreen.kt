package com.sabry.unitconverter

import androidx.lifecycle.viewmodel.compose.viewModel

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConversionScreen(
    viewModel: MainViewModel,
    onNavigateToFavorites: () -> Unit
) {
    var fromIndex by remember { mutableStateOf(0) }
    var toIndex by remember { mutableStateOf(1) }
    var valueText by remember { mutableStateOf("") }
    var result by remember { mutableStateOf<Double?>(null) }
    var isConverting by remember { mutableStateOf(false) }

    val fromUnit = LengthUnits.getOrElse(fromIndex) { LengthUnits.first() }
    val toUnit = LengthUnits.getOrElse(toIndex) { LengthUnits.last() }

    AppScreen(
        title = "تحويل الوحدات",
        onBack = null,
        scroll = true,
        actions = {
            IconButton(onClick = { onNavigateToFavorites() }) {
                Icon(Icons.Outlined.Star, contentDescription = "المفضلة")
            }
        }
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // From Unit Selection
            Text("من:", style = MaterialTheme.typography.titleMedium)
            ChipRow(
                options = LengthUnits.map { it.name },
                selected = fromIndex,
                onSelect = { fromIndex = it }
            )

            // To Unit Selection
            Text("إلى:", style = MaterialTheme.typography.titleMedium)
            ChipRow(
                options = LengthUnits.map { it.name },
                selected = toIndex,
                onSelect = { toIndex = it }
            )

            // Value Input
            Text("القيمة:", style = MaterialTheme.typography.titleMedium)
            OutlinedTextField(
                value = valueText,
                onValueChange = {
                    valueText = it
                    result = null
                },
                label = { Text("أدخل القيمة") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true
            )

            // Convert Button
            BigButton(
                text = "تحويل",
                onClick = {
                    val valStr = valueText.trim()
                    if (valStr.isNotEmpty()) {
                        val valNum = valStr.toDoubleOrNull()
                        if (valNum != null) {
                            isConverting = true
                            result = viewModel.convert(fromUnit, toUnit, valNum)
                            isConverting = false
                        } else {
                            result = null
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = !isConverting
            )

            // Result Display
            if (result != null) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "$valueText ${fromUnit.name} = ${result?.toInt()} ${toUnit.name}",
                            style = MaterialTheme.typography.headlineSmall,
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            IconButton(onClick = {
                                // Swap units
                                val temp = fromIndex
                                fromIndex = toIndex
                                toIndex = temp
                                result = null
                            }) {
                                Icon(Icons.Outlined.Refresh, contentDescription = "تبديل")
                            }
                            IconButton(onClick = {
                                viewModel.saveToFavorites(
                                    Conversion(fromUnit, toUnit, valueText.toDouble(), result!!, System.currentTimeMillis())
                                )
                            }) {
                                Icon(Icons.Outlined.Favorite, contentDescription = "حفظ في المفضلة")
                            }
                            IconButton(onClick = {
                                valueText = ""
                                result = null
                            }) {
                                Icon(Icons.Outlined.Delete, contentDescription = "مسح")
                            }
                        }
                    }
                }
            } else {
                EmptyState(text = "أدخل قيمة للتحويل")
            }
        }
    }
}
