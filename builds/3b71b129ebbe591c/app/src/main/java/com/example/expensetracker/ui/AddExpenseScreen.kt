package com.example.expensetracker.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.expensetracker.data.Expense
import com.example.expensetracker.viewmodel.ExpenseViewModel
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddExpenseScreen(
    onBack: () -> Unit,
    viewModel: ExpenseViewModel
) {
    var category by remember { mutableStateOf("") }
    var amount by remember { mutableStateOf("") }
    var note by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("") }
    val categories = listOf("طعام", "مواصلات", "ترفيه", "تسوق", "فواتير", "أخرى")

    var showDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("إضافة مصروف") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "رجوع")
                    }
                },
                actions = {
                    IconButton(onClick = {
                        if (category.isNotBlank() && amount.isNotBlank()) {
                            val expense = Expense(
                                category = category,
                                amount = amount.toDouble(),
                                date = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
                            )
                            viewModel.insertExpense(expense)
                            onBack()
                        }
                    }) {
                        Icon(Icons.Default.Check, contentDescription = "حفظ")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Category Selection
            Text("الفئة", style = MaterialTheme.typography.titleMedium)
            OutlinedTextField(
                value = category,
                onValueChange = { category = it },
                label = { Text("اختر الفئة") },
                modifier = Modifier.fillMaxWidth()
            )

            // Amount Input
            Text("المبلغ", style = MaterialTheme.typography.titleMedium)
            OutlinedTextField(
                value = amount,
                onValueChange = { amount = it },
                label = { Text("المبلغ") },
                keyboardOptions = androidx.compose.ui.text.input.KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier.fillMaxWidth()
            )

            // Note Input
            Text("ملاحظات", style = MaterialTheme.typography.titleMedium)
            OutlinedTextField(
                value = note,
                onValueChange = { note = it },
                label = { Text("ملاحظات اختيارية") },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}