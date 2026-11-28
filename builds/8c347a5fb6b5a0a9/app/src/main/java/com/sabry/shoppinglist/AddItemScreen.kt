package com.sabry.shoppinglist

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.outlined.ArrowDropDown
import androidx.compose.material.icons.outlined.Category
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.sabry.shoppinglist.CATEGORIES
import com.sabry.shoppinglist.ChoiceCard
import com.sabry.shoppinglist.SoftButton
import com.sabry.shoppinglist.BigButton

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddItemScreen(
    onSave: (String, Double, Int, String) -> Unit,
    onDismiss: () -> Unit
) {
    var name by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var quantity by remember { mutableStateOf("") }
    var selectedCategoryIndex by remember { mutableStateOf(0) }
    var showCategorySheet by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(text = "إضافة عنصر جديد")
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("اسم العنصر") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    leadingIcon = {
                        Icon(Icons.Filled.ShoppingCart, contentDescription = "اسم العنصر")
                    }
                )

                OutlinedTextField(
                    value = price,
                    onValueChange = { price = it },
                    label = { Text("السعر التقديري") },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true,
                    leadingIcon = {
                        Icon(Icons.Filled.ShoppingCart, contentDescription = "السعر")
                    }
                )

                OutlinedTextField(
                    value = quantity,
                    onValueChange = { quantity = it },
                    label = { Text("الكمية") },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    leadingIcon = {
                        Icon(Icons.Filled.ShoppingCart, contentDescription = "الكمية")
                    }
                )

                Column {
                    Text(
                        text = "التصنيف",
                        style = MaterialTheme.typography.labelMedium,
                        modifier = Modifier.padding(bottom = 4.dp)
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedTextField(
                            value = CATEGORIES.getOrNull(selectedCategoryIndex) ?: "أخرى",
                            onValueChange = {},
                            modifier = Modifier.weight(1f),
                            readOnly = true,
                            label = { Text("اختر التصنيف") },
                            leadingIcon = {
                                Icon(Icons.Outlined.Category, contentDescription = "التصنيف")
                            },
                            trailingIcon = {
                                Icon(Icons.Outlined.ArrowDropDown, contentDescription = "قائمة التصنيفات")
                            },
                            onClick = { showCategorySheet = true }
                        )
                    }

                    if (showCategorySheet) {
                        ModalBottomSheet(
                            onDismissRequest = { showCategorySheet = false }
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text(
                                    text = "اختر تصنيفاً",
                                    style = MaterialTheme.typography.titleMedium,
                                    modifier = Modifier.padding(bottom = 16.dp)
                                )
                                CATEGORIES.forEachIndexed { index, category ->
                                    ChoiceCard(
                                        text = category,
                                        state = if (index == selectedCategoryIndex) 3 else 0,
                                        enabled = true,
                                        onClick = {
                                            selectedCategoryIndex = index
                                            showCategorySheet = false
                                        }
                                    )
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    SoftButton(
                        text = "إلغاء",
                        onClick = onDismiss,
                        modifier = Modifier.weight(1f)
                    )
                    BigButton(
                        text = "حفظ",
                        onClick = {
                            val parsedPrice = price.toDoubleOrNull() ?: 0.0
                            val parsedQuantity = quantity.toIntOrNull() ?: 1
                            onSave(name, parsedPrice, parsedQuantity, CATEGORIES.getOrNull(selectedCategoryIndex) ?: "أخرى")
                            onDismiss()
                        },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        },
        confirmButton = {
            // زر الحفظ الرئيسي في AlertDialog إذا لزم الأمر
        },
        dismissButton = {
            // زر الإلغاء الرئيسي في AlertDialog إذا لزم الأمر
        }
    )
}
