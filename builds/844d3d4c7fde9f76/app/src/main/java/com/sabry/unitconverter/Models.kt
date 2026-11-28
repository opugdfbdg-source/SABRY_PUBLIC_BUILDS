package com.sabry.unitconverter

data class UnitCategory(val id: String, val name: String, val units: List<Unit>)
data class Unit(val id: String, val name: String, val symbol: String, val factor: Double)
data class ConversionRecord(val fromUnit: String, val toUnit: String, val inputValue: Double, val result: Double, val timestamp: Long)

val categories: List<UnitCategory> = listOf(
    UnitCategory(
        id = "length",
        name = "الطول",
        units = listOf(
            Unit(id = "m", name = "متر", symbol = "م", factor = 1.0),
            Unit(id = "km", name = "كيلومتر", symbol = "كم", factor = 1000.0),
            Unit(id = "cm", name = "سنتيمتر", symbol = "سم", factor = 0.01),
            Unit(id = "mm", name = "مليمتر", symbol = "مم", factor = 0.001),
            Unit(id = "mi", name = "ميل", symbol = "ميل", factor = 1609.344),
            Unit(id = "ft", name = "قدم", symbol = "قدم", factor = 0.3048),
            Unit(id = "in", name = "بوصة", symbol = "بوصة", factor = 0.0254)
        )
    ),
    UnitCategory(
        id = "weight",
        name = "الوزن",
        units = listOf(
            Unit(id = "kg", name = "كيلوغرام", symbol = "كجم", factor = 1.0),
            Unit(id = "g", name = "غرام", symbol = "جم", factor = 0.001),
            Unit(id = "mg", name = "ملغرام", symbol = "ملجم", factor = 0.000001),
            Unit(id = "lb", name = "رطل", symbol = "رطل", factor = 0.453592),
            Unit(id = "oz", name = "أونصة", symbol = "أونصة", factor = 0.0283495)
        )
    ),
    UnitCategory(
        id = "temperature",
        name = "الحرارة",
        units = listOf(
            Unit(id = "c", name = "سلسيوس", symbol = "°س", factor = 1.0),
            Unit(id = "f", name = "فهرنهايت", symbol = "°ف", factor = 1.0),
            Unit(id = "k", name = "كلفن", symbol = "ك", factor = 1.0)
        )
    )
)

fun convert(value: Double, from: Unit, to: Unit): Double {
    return when (from.id) {
        "c" -> {
            val celsius = when (to.id) {
                "c" -> value
                "f" -> (value * 9.0 / 5.0) + 32.0
                "k" -> value + 273.15
                else -> value
            }
            celsius
        }
        "f" -> {
            val celsius = (value - 32.0) * 5.0 / 9.0
            when (to.id) {
                "c" -> celsius
                "f" -> value
                "k" -> celsius + 273.15
                else -> value
            }
        }
        "k" -> {
            val celsius = value - 273.15
            when (to.id) {
                "c" -> celsius
                "f" -> (celsius * 9.0 / 5.0) + 32.0
                "k" -> value
                else -> value
            }
        }
        else -> {
            val baseValue = value * from.factor
            baseValue / to.factor
        }
    }
}
