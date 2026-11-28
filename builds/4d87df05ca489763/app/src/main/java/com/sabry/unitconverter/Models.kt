package com.sabry.unitconverter

import androidx.compose.runtime.*

data class UnitConversion(val fromUnit: String, val toUnit: String, val factor: Double)

data class SavedConversion(val fromValue: Double, val toValue: Double, val unitType: String, val timestamp: Long)

object UnitData {
    val lengths = listOf("متر", "كيلومتر", "سنتيمتر", "ميل", "ياردة", "قدم", "بوصة")
    val weights = listOf("كيلوغرام", "جرام", "رطل", "أونصة")
    val temperatures = listOf("سيليزيوس", "فهرنهايت", "كلفن")
}

fun convert(value: Double, from: String, to: String, type: String): Double {
    return when (type) {
        "length" -> {
            val meters = when (from) {
                "متر" -> value
                "كيلومتر" -> value * 1000.0
                "سنتيمتر" -> value / 100.0
                "ميل" -> value * 1609.344
                "ياردة" -> value * 0.9144
                "قدم" -> value * 0.3048
                "بوصة" -> value * 0.0254
                else -> value
            }
            when (to) {
                "متر" -> meters
                "كيلومتر" -> meters / 1000.0
                "سنتيمتر" -> meters * 100.0
                "ميل" -> meters / 1609.344
                "ياردة" -> meters / 0.9144
                "قدم" -> meters / 0.3048
                "بوصة" -> meters / 0.0254
                else -> meters
            }
        }
        "weight" -> {
            val grams = when (from) {
                "كيلوغرام" -> value * 1000.0
                "جرام" -> value
                "رطل" -> value * 453.592
                "أونصة" -> value * 28.3495
                else -> value
            }
            when (to) {
                "كيلوغرام" -> grams / 1000.0
                "جرام" -> grams
                "رطل" -> grams / 453.592
                "أونصة" -> grams / 28.3495
                else -> grams
            }
        }
        "temp" -> {
            val celsius = when (from) {
                "سيليزيوس" -> value
                "فهرنهايت" -> (value - 32.0) * 5.0 / 9.0
                "كلفن" -> value - 273.15
                else -> value
            }
            when (to) {
                "سيليزيوس" -> celsius
                "فهرنهايت" -> celsius * 9.0 / 5.0 + 32.0
                "كلفن" -> celsius + 273.15
                else -> celsius
            }
        }
        else -> value
    }
}

object AppStrings {
    val homeTitle = "محول الوحدات"
    val lengthLabel = "الطول"
    val weightLabel = "الوزن"
    val tempLabel = "الحرارة"
    val favoriteTitle = "المفضلة"
    val saveButton = "حفظ"
    val convertButton = "حوّل"
    val emptyFavorites = "لا توجد تحويلات محفوظة"
}
