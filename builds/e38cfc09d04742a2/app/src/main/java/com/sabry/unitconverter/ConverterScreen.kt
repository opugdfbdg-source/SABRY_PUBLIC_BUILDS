package com.sabry.unitconverter

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.outlined.ArrowDropDown
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
fun ConverterScreen(
    category: UnitCategory,
    onBack: () -> Unit,
    onSave: (ConversionResult) -> Unit
) {
    var fromIndex by remember { mutableStateOf(0) }
    var toIndex by remember { mutableStateOf(1) }
    var textValue by remember { mutableStateOf("") }
    var errorText by remember { mutableStateOf<String?>(null) }
    var showConfirm by remember { mutableStateOf(false) }

    val units = category.units
    val fromUnit = if (fromIndex < units.size) units[fromIndex] else units.firstOrNull()
    val toUnit = if (toIndex < units.size) units[toIndex] else units.lastOrNull()

    val value = textValue.toDoubleOrNull()
    val convertedValue = if (value != null && fromUnit != null && toUnit != null) {
        val base = value * fromUnit.factor
        base / toUnit.factor
    } else {
        0.0
    }

    AppScreen(
        title = category.name,
        onBack = onBack,
        actions = {
            if (value != null && fromUnit != null && toUnit != null) {
                IconButton(onClick = { showConfirm = true }) {
                    Icon(Icons.Filled.Save, contentDescription = "حفظ")
                }
            }
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // اختيار الوحدة من
            Text("من:", style = MaterialTheme.typography.titleMedium)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    selected = fromIndex == 0,
                    onClick = { fromIndex = 0 },
                    label = { Text(units[0].name) }
                )
                FilterChip(
                    selected = fromIndex == 1,
                    onClick = { fromIndex = 1 },
                    label = { Text(units[1].name) }
                )
            }

            // اختيار الوحدة إلى
            Text("إلى:", style = MaterialTheme.typography.titleMedium)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    selected = toIndex == 0,
                    onClick = { toIndex = 0 },
                    label = { Text(units[0].name) }
                )
                FilterChip(
                    selected = toIndex == 1,
                    onClick = { toIndex = 1 },
                    label = { Text(units[1].name) }
                )
            }

            // إدخال القيمة
            Text("القيمة:", style = MaterialTheme.typography.titleMedium)
            OutlinedTextField(
                value = textValue,
                onValueChange = {
                    textValue = it
                    errorText = null
                },
                label = { Text("أدخل الرقم") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                isError = errorText != null,
                supportingText = { if (errorText != null) Text(errorText!!) }
            )

            // النتيجة
            if (value != null && fromUnit != null && toUnit != null) {
                InfoCard(
                    title = "النتيجة",
                    value = "${convertedValue.toString().takeWhile { it != '.' }},${convertedValue.toString().substringAfter('.', "").take(2)}"
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // زر التحويل (اختياري، يمكن الاعتماد على التحديث المباشر)
            BigButton(
                text = "تحويل",
                onClick = {
                    if (textValue.isEmpty()) {
                        errorText = "الرجاء إدخال قيمة"
                    } else if (value == null) {
                        errorText = "القيمة غير صالحة"
                    } else {
                        errorText = null
                        // يمكن إضافة منطق تحويل إضافي هنا إذا لزم الأمر
                    }
                }
            )
        }

        if (showConfirm) {
            ConfirmDialog(
                title = "تأكيد الحفظ",
                confirm = "حفظ",
                cancel = "إلغاء",
                onConfirm = {
                    if (value != null && fromUnit != null && toUnit != null) {
                        onSave(ConversionResult(
                            from = fromUnit.name,
                            to = toUnit.name,
                            value = value,
                            timestamp = System.currentTimeMillis()
                        ))
                    }
                    showConfirm = false
                },
                onDismiss = { showConfirm = false }
            )
        }
    }
}
