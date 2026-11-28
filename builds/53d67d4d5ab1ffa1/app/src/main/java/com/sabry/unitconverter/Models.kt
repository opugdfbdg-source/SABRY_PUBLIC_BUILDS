package com.sabry.unitconverter

import androidx.compose.runtime.Immutable

@Immutable
data class Unit(val id: String, val name: String, val factor: Double)

@Immutable
data class Conversion(val fromUnit: Unit, val toUnit: Unit, val value: Double, val result: Double, val timestamp: Long)

val LengthUnits: List<Unit> = listOf(
    Unit("m", "متر", 1.0),
    Unit("km", "كيلومتر", 1000.0),
    Unit("cm", "سنتيمتر", 0.01),
    Unit("mm", "مليمتر", 0.001),
    Unit("mi", "ميل", 1609.344),
    Unit("ft", "قدم", 0.3048),
    Unit("in", "بوصة", 0.0254),
    Unit("yd", "ياردة", 0.9144)
)

val WeightUnits: List<Unit> = listOf(
    Unit("kg", "كيلوغرام", 1.0),
    Unit("g", "غرام", 0.001),
    Unit("mg", "ملغرام", 0.000001),
    Unit("lb", "باوند", 0.453592),
    Unit("oz", "أونصة", 0.0283495)
)

val TemperatureUnits: List<Unit> = listOf(
    Unit("c", "سيليزيوس", 1.0),
    Unit("f", "فهرنهايت", 1.0),
    Unit("k", "كلفن", 1.0)
)
