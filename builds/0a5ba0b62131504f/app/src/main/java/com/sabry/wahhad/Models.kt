package com.sabry.wahhad

import androidx.compose.runtime.Immutable

@Immutable
data class UnitDef(val id: String, val name: String, val symbol: String, val factor: Double)

data class ConversionRecord(val id: String, val fromUnit: String, val toUnit: String, val inputValue: Double, val resultValue: Double, val timestamp: Long)

fun convert(value: Double, from: UnitDef, to: UnitDef): Double {
    val baseValue = value * from.factor
    return baseValue / to.factor
}

val LengthUnits = listOf(
    UnitDef("m", "متر", "m", 1.0),
    UnitDef("km", "كيلومتر", "km", 1000.0),
    UnitDef("cm", "سنتيمتر", "cm", 0.01),
    UnitDef("mm", "مليمتر", "mm", 0.001),
    UnitDef("mi", "ميل", "mi", 1609.344),
    UnitDef("ft", "قدم", "ft", 0.3048),
    UnitDef("in", "بوصة", "in", 0.0254)
)

val WeightUnits = listOf(
    UnitDef("kg", "كيلوغرام", "kg", 1.0),
    UnitDef("g", "غرام", "g", 0.001),
    UnitDef("mg", "ميليغرام", "mg", 0.000001),
    UnitDef("lb", "رطل", "lb", 0.453592),
    UnitDef("oz", "أونصة", "oz", 0.0283495)
)

val TempUnits = listOf(
    UnitDef("c", "سلسيوس", "°C", 1.0),
    UnitDef("f", "فهرنهايت", "°F", 1.0),
    UnitDef("k", "كلفن", "K", 1.0)
)
