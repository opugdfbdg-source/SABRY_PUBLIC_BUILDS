package com.sabry.shoppinglist

import androidx.compose.runtime.*

data class ShoppingItem(
    val id: Long,
    val name: String,
    val price: Double,
    val quantity: Int,
    val isPurchased: Boolean,
    val category: String
)

val CATEGORIES = listOf("خضروات", "فواكه", "ألبان", "لحوم", "مخبوزات", "منظفات", "أخرى")
