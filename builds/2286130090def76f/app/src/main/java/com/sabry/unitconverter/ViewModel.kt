package com.sabry.unitconverter

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {
    private val _favorites = MutableStateFlow<List<Conversion>>(emptyList())
    val favorites: StateFlow<List<Conversion>> = _favorites.asStateFlow()

    init {
        viewModelScope.launch {
            // Load initial favorites logic would go here if using Room
            // For now, we start with an empty list
        }
    }

    fun convert(from: Unit, to: Unit, value: Double): Double {
        val baseValue = value * from.factor
        return baseValue / to.factor
    }

    fun saveToFavorites(conversion: Conversion) {
        val current = _favorites.value.toMutableList()
        current.add(0, conversion)
        _favorites.value = current
    }

    fun getFavorites(): List<Conversion> {
        return _favorites.value
    }
}
