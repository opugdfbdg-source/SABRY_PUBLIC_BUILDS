package com.sabry.wahhad

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material.icons.outlined.Save
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConvertScreen(onBack: () -> Unit) {
    var lengthIndex by remember { mutableStateOf(0) }
    var weightIndex by remember { mutableStateOf(0) }
    var tempIndex by remember { mutableStateOf(0) }
    var inputValue by remember { mutableStateOf("") }
    var result by remember { mutableStateOf<String?>(null) }
    var selectedUnit by remember { mutableStateOf<UnitDef?>(null) }
    var targetUnit by remember { mutableStateOf<UnitDef?>(null) }

    val scrollState = rememberScrollState()

    AppScreen(
        title = "تحويل الوحدات",
        onBack = onBack,
        scroll = true,
        actions = {
            IconButton(onClick = { onBack() }) {
                Icon(Icons.Outlined.ArrowBack, contentDescription = "رجوع")
            }
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .verticalScroll(scrollState),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // اختيار نوع التحويل
            Text(
                text = "اختر نوع التحويل:",
                style = MaterialTheme.typography.titleMedium
            )
            ChipRow(
                options = listOf("الطول", "الوزن", "الحرارة"),
                selected = when {
                    lengthIndex > 0 -> 0
                    weightIndex > 0 -> 1
                    else -> 2
                },
                onSelect = { index ->
                    when (index) {
                        0 -> {
                            weightIndex = 0
                            tempIndex = 0
                        }
                        1 -> {
                            lengthIndex = 0
                            tempIndex = 0
                        }
                        2 -> {
                            lengthIndex = 0
                            weightIndex = 0
                        }
                    }
                }
            )

            // اختيار الوحدة الأصلية
            Text(
                text = "الوحدة الأصلية:",
                style = MaterialTheme.typography.titleMedium
            )
            ChipRow(
                options = when (lengthIndex) {
                    1 -> LengthUnits.map { it.name }
                    2 -> WeightUnits.map { it.name }
                    else -> TempUnits.map { it.name }
                },
                selected = when (lengthIndex) {
                    1 -> lengthIndex
                    2 -> weightIndex
                    else -> tempIndex
                },
                onSelect = { index ->
                    when (lengthIndex) {
                        1 -> lengthIndex = index
                        2 -> weightIndex = index
                        else -> tempIndex = index
                    }
                    selectedUnit = when (lengthIndex) {
                        1 -> LengthUnits[index]
                        2 -> WeightUnits[index]
                        else -> TempUnits[index]
                    }
                }
            )

            // حقل الإدخال
            OutlinedTextField(
                value = inputValue,
                onValueChange = { inputValue = it },
                label = { Text("أدخل القيمة") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            // زر التحويل
            BigButton(
                text = "تحويل",
                onClick = {
                    if (inputValue.isNotEmpty()) {
                        val value = inputValue.toDoubleOrNull()
                        if (value != null) {
                            result = convert(value, selectedUnit!!, targetUnit!!).toString()
                        } else {
                            result = "قيمة غير صالحة"
                        }
                    } else {
                        result = "أدخل قيمة أولاً"
                    }
                }
            )

            // عرض النتيجة
            if (result != null) {
                InfoCard(title = "النتيجة", value = result!!)
            }

            // زر الحفظ
            BigButton(
                text = "حفظ التحويل",
                onClick = {
                    if (result != null) {
                        val record = ConversionRecord(
                            id = System.currentTimeMillis().toString(),
                            value = inputValue.toDoubleOrNull() ?: 0.0,
                            fromUnit = selectedUnit?.name ?: "",
                            toUnit = targetUnit?.name ?: "",
                            result = result!!
                        )
                        saveConversion(record)
                        result = "تم الحفظ"
                    }
                }
            )
        }
    }
}
