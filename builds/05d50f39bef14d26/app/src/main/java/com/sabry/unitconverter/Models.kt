package com.sabry.unitconverter

data class UnitCategory(val id: String, val name: String, val units: List<Unit>)
data class Unit(val id: String, val name: String, val symbol: String, val factor: Double)
data class ConversionResult(val fromValue: Double, val toValue: Double, val fromUnit: String, val toUnit: String)
data class FavoriteItem(val id: String, val fromValue: Double, val toValue: Double, val fromUnit: String, val toUnit: String, val category: String)

fun getUnits(): List<UnitCategory> = listOf(
    UnitCategory("length", "الطول", listOf(
        Unit("m", "متر", "م", 1.0),
        Unit("km", "كيلومتر", "كم", 1000.0),
        Unit("cm", "سنتيمتر", "سم", 0.01),
        Unit("mm", "مليمتر", "مم", 0.001),
        Unit("mi", "ميل", "ميل", 1609.344),
        Unit("yd", "ياردة", "ياردة", 0.9144),
        Unit("ft", "قدم", "قدم", 0.3048),
        Unit("in", "بوصة", "بوصة", 0.0254)
    )),
    UnitCategory("weight", "الوزن", listOf(
        Unit("kg", "كيلوغرام", "كجم", 1.0),
        Unit("g", "غرام", "جم", 0.001),
        Unit("mg", "مليغرام", "مجم", 0.000001),
        Unit("ton", "طن", "طن", 1000.0),
        Unit("lb", "رطل", "رطل", 0.453592),
        Unit("oz", "أونصة", "أونصة", 0.0283495)
    )),
    UnitCategory("temp", "الحرارة", listOf(
        Unit("c", "سيليزيوس", "°C", 1.0),
        Unit("f", "فهرنهايت", "°F", 1.0),
        Unit("k", "كلفن", "K", 1.0)
    ))
)

fun getCategories(): List<String> = getUnits().map { it.name }

fun getUnitsByCategory(category: String): List<Unit> {
    return getUnits().find { it.name == category }?.units ?: emptyList()
}

fun convert(value: Double, fromUnit: Unit, toUnit: Unit): Double {
    if (fromUnit.id == toUnit.id) return value
    val baseValue = when (fromUnit.id) {
        "m" -> value
        "km" -> value * 1000.0
        "cm" -> value * 0.01
        "mm" -> value * 0.001
        "mi" -> value * 1609.344
        "yd" -> value * 0.9144
        "ft" -> value * 0.3048
        "in" -> value * 0.0254
        "kg" -> value
        "g" -> value * 0.001
        "mg" -> value * 0.000001
        "ton" -> value * 1000.0
        "lb" -> value * 0.453592
        "oz" -> value * 0.0283495
        "c" -> value
        "f" -> (value - 32.0) * 5.0 / 9.0
        "k" -> value - 273.15
        else -> value
    }
    return when (toUnit.id) {
        "m" -> baseValue
        "km" -> baseValue / 1000.0
        "cm" -> baseValue / 0.01
        "mm" -> baseValue / 0.001
        "mi" -> baseValue / 1609.344
        "yd" -> baseValue / 0.9144
        "ft" -> baseValue / 0.3048
        "in" -> baseValue / 0.0254
        "kg" -> baseValue
        "g" -> baseValue / 0.001
        "mg" -> baseValue / 0.000001
        "ton" -> baseValue / 1000.0
        "lb" -> baseValue / 0.453592
        "oz" -> baseValue / 0.0283495
        "c" -> baseValue
        "f" -> (baseValue * 9.0 / 5.0) + 32.0
        "k" -> baseValue + 273.15
        else -> baseValue
    }
}
