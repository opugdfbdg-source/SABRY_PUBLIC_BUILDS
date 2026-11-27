package com.example.expensetracker.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import com.example.expensetracker.data.Expense
import com.example.expensetracker.data.ExpenseDao
import com.example.expensetracker.data.CategoryExpense

class ExpenseViewModel(private val dao: ExpenseDao) : ViewModel() {
    val expenses: Flow<List<Expense>> = dao.getAllExpenses()
    val totalAmount: Flow<Double> = dao.getTotalAmount()
    val expensesByCategory: Flow<List<CategoryExpense>> = dao.getExpensesByCategory()

    fun insertExpense(expense: Expense) {
        viewModelScope.launch {
            dao.insertExpense(expense)
        }
    }

    fun updateExpense(expense: Expense) {
        viewModelScope.launch {
            dao.updateExpense(expense)
        }
    }

    fun deleteExpense(expense: Expense) {
        viewModelScope.launch {
            dao.deleteExpense(expense)
        }
    }
}