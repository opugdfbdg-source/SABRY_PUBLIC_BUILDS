package com.sabry.unitconverter

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConverterScreen(onBack: () -> Unit) {
    var selectedCategoryIndex by remember { mutableStateOf(0) }
    var fromUnitIndex by remember { mutableStateOf(0) }
    var toUnitIndex by remember { mutableStateOf(1) }
    var inputValue by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }
    var isConverting by remember { mutableStateOf(false) }

    val currentCategory = categories.getOrNull(selectedCategoryIndex) ?: categories.first()
    val fromUnit = currentCategory.units.getOrNull(fromUnitIndex) ?: currentCategory.units.first()
    val toUnit = currentCategory.units.getOrNull(toUnitIndex) ?: currentCategory.units.first()

    AppScreen(
        title = currentCategory.name,
        onBack = onBack,
        scroll = true,
        actions = {
            Icon(
                imageVector = Icons.Filled.Settings,
                contentDescription = "إعدادات",
                modifier = Modifier
                    .padding(horizontal = 16.dp)
                    .clickable { }
            )
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // اختيار الفئة
            Text(
                text = "اختر نوع التحويل:",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.align(Alignment.Start)
            )
            ChipRow(
                options = categories.map { it.name },
                selected = selectedCategoryIndex,
                onSelect = { index ->
                    selectedCategoryIndex = index
                    fromUnitIndex = 0
                    toUnitIndex = if (currentCategory.units.size > 1) 1 else 0
                    inputValue = ""
                    result = ""
                }
            )

            Spacer(modifier = Modifier.height(16.dp))

            // اختيار الوحدات
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = "من:", style = MaterialTheme.typography.bodyMedium)
                    ChoiceCard(
                        text = fromUnit.name,
                        state = 3,
                        enabled = true,
                        onClick = { }
                    )
                }
                Icon(
                    imageVector = Icons.Filled.ArrowForward,
                    contentDescription = "سهم التحويل",
                    modifier = Modifier.padding(horizontal = 8.dp)
                )
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = "إلى:", style = MaterialTheme.typography.bodyMedium)
                    ChoiceCard(
                        text = toUnit.name,
                        state = 3,
                        enabled = true,
                        onClick = { }
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // إدخال القيمة
            OutlinedTextField(
                value = inputValue,
                onValueChange = { newValue ->
                    inputValue = newValue
                    result = ""
                },
                label = { Text("القيمة") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(16.dp))

            // زر التحويل
            BigButton(
                text = "حوّل",
                onClick = {
                    if (inputValue.isNotEmpty()) {
                        val value = inputValue.toDoubleOrNull() ?: 0.0
                        val converted = convert(value, fromUnit, toUnit)
                        result = String.format("%.4f", converted)
                        isConverting = true
                    }
                },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            // عرض النتيجة
            if (isConverting) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "النتيجة:",
                            style = MaterialTheme.typography.titleMedium,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )
                        Text(
                            text = "$result ${toUnit.symbol}",
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }
    }
}
