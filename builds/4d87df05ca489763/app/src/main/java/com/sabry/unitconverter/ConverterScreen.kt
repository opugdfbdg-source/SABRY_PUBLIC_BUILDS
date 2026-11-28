package com.sabry.unitconverter

import androidx.compose.ui.window.Dialog

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConverterScreen(
    unitType: String,
    onBack: () -> Unit,
    onSave: (SavedConversion) -> Unit
) {
    var fromValue by remember { mutableStateOf("") }
    var toValue by remember { mutableStateOf("") }
    var selectedFrom by remember { mutableStateOf(0) }
    var selectedTo by remember { mutableStateOf(1) }
    var showSaveDialog by remember { mutableStateOf(false) }

    val units = when (unitType) {
        AppStrings.lengthLabel -> UnitData.lengths
        AppStrings.weightLabel -> UnitData.weights
        AppStrings.tempLabel -> UnitData.temperatures
        else -> UnitData.lengths
    }

    AppScreen(
        title = unitType,
        onBack = onBack,
        actions = {
            IconButton(onClick = {
                if (fromValue.isNotEmpty() && toValue.isNotEmpty()) {
                    showSaveDialog = true
                }
            }) {
                Icon(Icons.Filled.Bookmark, contentDescription = AppStrings.saveButton)
            }
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // From Unit Selection
            Text(
                text = "الوحدة من",
                style = MaterialTheme.typography.titleMedium
            )
            ChipRow(
                options = units,
                selected = selectedFrom,
                onSelect = { selectedFrom = it }
            )

            // From Value Input
            OutlinedTextField(
                value = fromValue,
                onValueChange = {
                    fromValue = it
                    // Auto-calculate toValue when fromValue changes
                    if (it.isNotEmpty() && units.isNotEmpty()) {
                        val val1 = it.toDoubleOrNull() ?: 0.0
                        val result = convert(val1, units[selectedFrom], units[selectedTo], unitType)
                        toValue = String.format("%.4f", result).trimEnd('0').trimEnd('.')
                    } else {
                        toValue = ""
                    }
                },
                label = { Text("القيمة") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )

            // To Unit Selection
            Text(
                text = "الوحدة إلى",
                style = MaterialTheme.typography.titleMedium
            )
            ChipRow(
                options = units,
                selected = selectedTo,
                onSelect = { selectedTo = it }
            )

            // To Value Display
            OutlinedTextField(
                value = toValue,
                onValueChange = { toValue = it },
                label = { Text("النتيجة") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )

            // Convert Button
            BigButton(
                text = AppStrings.convertButton,
                onClick = {
                    if (fromValue.isNotEmpty()) {
                        val val1 = fromValue.toDoubleOrNull() ?: 0.0
                        val result = convert(val1, units[selectedFrom], units[selectedTo], unitType)
                        toValue = String.format("%.4f", result).trimEnd('0').trimEnd('.')
                    }
                }
            )

            // Save Button (Secondary)
            if (toValue.isNotEmpty()) {
                SoftButton(
                    text = AppStrings.saveButton,
                    onClick = { showSaveDialog = true }
                )
            }
        }

        // Save Confirmation Dialog
        if (showSaveDialog) {
            ConfirmDialog(
                title = "تأكيد الحفظ",
                confirm = "نعم",
                cancel = "إلغاء",
                onConfirm = {
                    if (fromValue.isNotEmpty() && toValue.isNotEmpty()) {
                        val fromVal = fromValue.toDoubleOrNull() ?: 0.0
                        val toVal = toValue.toDoubleOrNull() ?: 0.0
                        onSave(
                            SavedConversion(
                                fromValue = fromVal,
                                toValue = toVal,
                                unitType = unitType,
                                timestamp = System.currentTimeMillis()
                            )
                        )
                        showSaveDialog = false
                    }
                },
                onDismiss = { showSaveDialog = false }
            )
        }
    }
}
