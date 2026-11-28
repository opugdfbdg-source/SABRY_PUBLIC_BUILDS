package com.sabry.unitconverter

import androidx.compose.runtime.*

// Models.kt - تعريف البيانات الأساسية للتطبيق: أنواع الوحدات، قيم التحويل، والهيكل العام للتحويل

data class UnitCategory(val id: String, val name: String, val units: List<Unit>)
data class Unit(val id: String, val name: String, val factor: Double)
data class Conversion(val fromUnit: Unit, val toUnit: Unit, val result: Double, val timestamp: Long)
data class FavoriteConversion(val id: String, val from: String, val to: String, val result: Double)

object UnitData {
    val Length = UnitCategory("length", "الطول", listOf(
        Unit("m", "متر", 1.0),
        Unit("km", "كيلومتر", 1000.0),
        Unit("cm", "سنتيمتر", 0.01),
        Unit("mm", "مليمتر", 0.001),
        Unit("mi", "ميل", 1609.34),
        Unit("yd", "ياردة", 0.9144),
        Unit("ft", "قدم", 0.3048),
        Unit("in", "بوصة", 0.0254)
    ))

    val Weight = UnitCategory("weight", "الوزن", listOf(
        Unit("kg", "كيلوغرام", 1.0),
        Unit("g", "غرام", 0.001),
        Unit("mg", "مليغرام", 0.000001),
        Unit("ton", "طن", 1000.0),
        Unit("lb", "رطل", 0.453592),
        Unit("oz", "أونصة", 0.0283495)
    ))

    val Temperature = UnitCategory("temp", "الحرارة", listOf(
        Unit("c", "سيليزيوس", 1.0),
        Unit("f", "فهرنهايت", 1.0),
        Unit("k", "كلفن", 1.0)
    ))

    val Categories = listOf(Length, Weight, Temperature)

    fun getUnit(categoryId: String, unitId: String): Unit? {
        return Categories.find { it.id == categoryId }?.units?.find { it.id == unitId }
    }

    fun convert(value: Double, from: Unit, to: Unit): Double {
        if (from == to) return value
        val baseValue = value * from.factor
        return baseValue / to.factor
    }

    fun convertTemp(value: Double, from: Unit, to: Unit): Double {
        var celsius = when (from.id) {
            "c" -> value
            "f" -> (value - 32) * 5 / 9
            "k" -> value - 273.15
            else -> value
        }
        return when (to.id) {
            "c" -> celsius
            "f" -> celsius * 9 / 5 + 32
            "k" -> celsius + 273.15
            else -> celsius
        }
    }
}
