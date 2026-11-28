package com.sabry.shoppinglist

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class ShoppingViewModel : ViewModel() {
    private val _items = MutableStateFlow<List<ShoppingItem>>(emptyList())
    val items: StateFlow<List<ShoppingItem>> = _items.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _totalCost = MutableStateFlow(0.0)
    val totalCost: StateFlow<Double> = _totalCost.asStateFlow()

    private val _purchasedCount = MutableStateFlow(0)
    val purchasedCount: StateFlow<Int> = _purchasedCount.asStateFlow()

    init {
        refreshState()
    }

    private fun refreshState() {
        viewModelScope.launch {
            items.collect { list ->
                val filtered = list.filter { item ->
                    val q = _searchQuery.value.lowercase()
                    if (q.isBlank()) true else item.name.lowercase().contains(q)
                }
                _items.value = filtered
                _totalCost.value = filtered.sumOf { it.price * it.quantity }
                _purchasedCount.value = filtered.count { it.isPurchased }
            }
        }
    }

    fun addItem(name: String, price: Double, quantity: Int, category: String) {
        val newItem = ShoppingItem(
            id = System.currentTimeMillis(),
            name = name,
            price = price,
            quantity = quantity,
            isPurchased = false,
            category = category
        )
        _items.value = _items.value + newItem
    }

    fun toggleItem(item: ShoppingItem) {
        val updated = _items.value.map {
            if (it.id == item.id) it.copy(isPurchased = !it.isPurchased) else it
        }
        _items.value = updated
    }

    fun deleteItem(item: ShoppingItem) {
        val updated = _items.value.filter { it.id != item.id }
        _items.value = updated
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }
}
