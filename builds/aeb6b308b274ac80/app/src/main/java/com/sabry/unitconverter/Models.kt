package com.sabry.unitconverter

import androidx.compose.runtime.*

data class UnitCategory(val id: String, val name: String, val units: List<UnitDef>)
data class UnitDef(val id: String, val name: String, val factor: Double)
data class ConversionResult(val from: String, val to: String, val value: Double, val timestamp: Long)

val CATEGORIES: List<UnitCategory> = listOf(
    UnitCategory(
        id = "length",
        name = "الطول",
        units = listOf(
            UnitDef("km", "كيلومتر", 1000.0),
            UnitDef("m", "متر", 1.0),
            UnitDef("cm", "سنتيمتر", 0.01),
            UnitDef("mm", "مليمتر", 0.001),
            UnitDef("mi", "ميل", 1609.344),
            UnitDef("yd", "ياردة", 0.9144),
            UnitDef("ft", "قدم", 0.3048),
            UnitDef("in", "بوصة", 0.0254)
        )
    ),
    UnitCategory(
        id = "weight",
        name = "الوزن",
        units = listOf(
            UnitDef("kg", "كيلوغرام", 1.0),
            UnitDef("g", "غرام", 0.001),
            UnitDef("mg", "ملغرام", 0.000001),
            UnitDef("lb", "رطل", 0.453592),
            UnitDef("oz", "أونصة", 0.0283495)
        )
    ),
    UnitCategory(
        id = "temperature",
        name = "الحرارة",
        units = listOf(
            UnitDef("c", "مئوية (°C)", 1.0),
            UnitDef("f", "فهرنهايت (°F)", 1.8),
            UnitDef("k", "كلفن (K)", 1.0)
        )
    )
)
