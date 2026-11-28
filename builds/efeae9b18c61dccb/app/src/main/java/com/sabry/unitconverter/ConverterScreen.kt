package com.sabry.unitconverter

import androidx.compose.ui.draw.alpha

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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConverterScreen(
    category: UnitCategory,
    onBack: () -> Unit,
    onFavorite: (FavoriteConversion) -> Unit
) {
    var fromUnitIndex by remember { mutableStateOf(0) }
    var toUnitIndex by remember { mutableStateOf(1) }
    var inputValue by remember { mutableStateOf("") }
    var resultValue by remember { mutableStateOf("0.00") }
    var isCalculating by remember { mutableStateOf(false) }

    val fromUnit = category.units.getOrNull(fromUnitIndex) ?: category.units.first()
    val toUnit = category.units.getOrNull(toUnitIndex) ?: if (category.units.size > 1) category.units[1] else category.units.first()

    AppScreen(
        title = category.name,
        onBack = onBack,
        actions = {
            IconButton(onClick = { /* Settings or Info */ }) {
                Icon(Icons.Filled.Settings, contentDescription = "إعدادات")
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
            // اختيار الوحدة من
            Text(
                text = "من:",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.align(Alignment.Start)
            )
            ChipRow(
                options = category.units.map { it.name },
                selected = fromUnitIndex,
                onSelect = { index ->
                    fromUnitIndex = index
                    isCalculating = true
                    resultValue = "0.00"
                }
            )

            // اختيار الوحدة إلى
            Text(
                text = "إلى:",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.align(Alignment.Start)
            )
            ChipRow(
                options = category.units.map { it.name },
                selected = toUnitIndex,
                onSelect = { index ->
                    toUnitIndex = index
                    isCalculating = true
                    resultValue = "0.00"
                }
            )

            Spacer(modifier = Modifier.height(8.dp))

            // إدخال القيمة
            OutlinedTextField(
                value = inputValue,
                onValueChange = {
                    inputValue = it
                    // تحديث النتيجة فورياً إذا كانت القيمة رقمية
                    if (it.toDoubleOrNull() != null) {
                        resultValue = getConversion(fromUnit, toUnit, it.toDouble()).toString()
                    } else {
                        resultValue = "0.00"
                    }
                },
                label = { Text("القيمة") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                singleLine = true,
                supportingText = {
                    Text(
                        text = "أدخل القيمة لحساب النتيجة",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            )

            Spacer(modifier = Modifier.height(16.dp))

            // عرض النتيجة
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "النتيجة",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = resultValue,
                        style = MaterialTheme.typography.displayMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = "$fromUnit.name = $toUnit.name",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f),
                        textAlign = TextAlign.Center
                    )
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            // زر التحويل (إذا لزم الأمر، رغم أن الحساب فوري)
            BigButton(
                text = "حساب",
                onClick = {
                    if (inputValue.isNotEmpty()) {
                        val value = inputValue.toDoubleOrNull() ?: 0.0
                        resultValue = getConversion(fromUnit, toUnit, value).toString()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            // زر إضافة للمفضلة
            SoftButton(
                text = "إضافة للمفضلة",
                onClick = {
                    if (inputValue.isNotEmpty()) {
                        val value = inputValue.toDoubleOrNull() ?: 0.0
                        val result = getConversion(fromUnit, toUnit, value)
                        val fav = FavoriteConversion(
                            id = System.currentTimeMillis().toString(),
                            from = fromUnit.name,
                            to = toUnit.name,
                            result = result
                        )
                        onFavorite(fav)
                    }
                },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}
