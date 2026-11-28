package com.sabry.unitconverter

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

// Models.kt - تعريف البيانات الأساسية للتطبيق: أنواع الوحدات، قيم التحويل، والهيكل العام للتحويل
data class UnitCategory(val id: String, val name: String, val units: List<Unit>)
data class Unit(val id: String, val name: String, val factor: Double)
data class Conversion(val fromUnit: Unit, val toUnit: Unit, val result: Double, val timestamp: Long)
data class FavoriteConversion(val id: String, val from: String, val to: String, val result: Double)

// ViewModels.kt - إدارة حالة التطبيق والتحويلات
class ConverterViewModel : ViewModel() {
    private val _conversions = MutableStateFlow<List<Conversion>>(emptyList())
    val conversions: StateFlow<List<Conversion>> = _conversions.asStateFlow()

    private val _favorites = MutableStateFlow<List<FavoriteConversion>>(emptyList())
    val favorites: StateFlow<List<FavoriteConversion>> = _favorites.asStateFlow()

    private val _selectedCategory = MutableStateFlow<UnitCategory?>(null)
    val selectedCategory: StateFlow<UnitCategory?> = _selectedCategory.asStateFlow()

    private val _fromUnit = MutableStateFlow<Unit?>(null)
    val fromUnit: StateFlow<Unit?> = _fromUnit.asStateFlow()

    private val _toUnit = MutableStateFlow<Unit?>(null)
    val toUnit: StateFlow<Unit?> = _toUnit.asStateFlow()

    private val _inputValue = MutableStateFlow("")
    val inputValue: StateFlow<String> = _inputValue.asStateFlow()

    private val _result = MutableStateFlow<Double?>(null)
    val result: StateFlow<Double?> = _result.asStateFlow()

    private val _isConverting = MutableStateFlow(false)
    val isConverting: StateFlow<Boolean> = _isConverting.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    private val _selectedCategoryIndex = MutableStateFlow(0)
    val selectedCategoryIndex: StateFlow<Int> = _selectedCategoryIndex.asStateFlow()

    private val _fromUnitIndex = MutableStateFlow(0)
    val fromUnitIndex: StateFlow<Int> = _fromUnitIndex.asStateFlow()

    private val _toUnitIndex = MutableStateFlow(1)
    val toUnitIndex: StateFlow<Int> = _toUnitIndex.asStateFlow()

    private val categories = listOf(
        UnitCategory("length", "الطول", listOf(
            Unit("meter", "متر", 1.0),
            Unit("kilometer", "كيلومتر", 1000.0),
            Unit("centimeter", "سنتيمتر", 0.01),
            Unit("millimeter", "مليمتر", 0.001),
            Unit("inch", "بوصة", 0.0254),
            Unit("foot", "قدم", 0.3048),
            Unit("yard", "ياردة", 0.9144),
            Unit("mile", "ميل", 1609.344)
        )),
        UnitCategory("weight", "الوزن", listOf(
            Unit("kilogram", "كيلوغرام", 1.0),
            Unit("gram", "غرام", 0.001),
            Unit("milligram", "ميليغرام", 0.000001),
            Unit("pound", "رطل", 0.453592),
            Unit("ounce", "أونصة", 0.0283495),
            Unit("ton", "طن", 1000.0)
        )),
        UnitCategory("temperature", "الحرارة", listOf(
            Unit("celsius", "سلسيوس", 1.0),
            Unit("fahrenheit", "فهرنهايت", 1.8),
            Unit("kelvin", "كلفن", 1.0)
        ))
    )

    init {
        _selectedCategory.value = categories[0]
        _fromUnit.value = categories[0].units[0]
        _toUnit.value = categories[0].units[1]
    }

    fun selectCategory(index: Int) {
        if (index in categories.indices) {
            _selectedCategoryIndex.value = index
            val category = categories[index]
            _selectedCategory.value = category
            _fromUnit.value = category.units[0]
            _toUnit.value = category.units[1]
            _fromUnitIndex.value = 0
            _toUnitIndex.value = 1
            _result.value = null
            _error.value = null
        }
    }

    fun selectFromUnit(index: Int) {
        if (index in _selectedCategory.value?.units?.indices ?: 0) {
            _fromUnitIndex.value = index
            _fromUnit.value = _selectedCategory.value?.units?.get(index)
            _result.value = null
            _error.value = null
        }
    }

    fun selectToUnit(index: Int) {
        if (index in _selectedCategory.value?.units?.indices ?: 0) {
            _toUnitIndex.value = index
            _toUnit.value = _selectedCategory.value?.units?.get(index)
            _result.value = null
            _error.value = null
        }
    }

    fun updateInput(value: String) {
        _inputValue.value = value
        _result.value = null
        _error.value = null
    }

    fun convert() {
        val from = _fromUnit.value
        val to = _toUnit.value
        val input = _inputValue.value.trim()

        if (from == null || to == null) {
            _error.value = "يرجى اختيار الوحدات"
            return
        }

        val value = input.toDoubleOrNull()
        if (value == null) {
            _error.value = "يرجى إدخال رقم صحيح"
            return
        }

        _isConverting.value = true

        viewModelScope.launch {
            try {
                val result = getConversion(from, to, value)
                _result.value = result

                val conversion = Conversion(
                    fromUnit = from,
                    toUnit = to,
                    result = result,
                    timestamp = System.currentTimeMillis()
                )

                _conversions.value = listOf(conversion) + _conversions.value.take(49)

                _isConverting.value = false
            } catch (e: Exception) {
                _error.value = "حدث خطأ أثناء التحويل"
                _isConverting.value = false
            }
        }
    }

    fun addFavorite() {
        val from = _fromUnit.value
        val to = _toUnit.value
        val result = _result.value

        if (from != null && to != null && result != null) {
            val favorite = FavoriteConversion(
                id = System.currentTimeMillis().toString(),
                from = from.name,
                to = to.name,
                result = result
            )

            _favorites.value = listOf(favorite) + _favorites.value.take(99)
        }
    }

    fun removeFavorite(id: String) {
        _favorites.value = _favorites.value.filter { it.id != id }
    }

    fun clearError() {
        _error.value = null
    }

    fun getConversion(from: Unit, to: Unit, value: Double): Double {
        return when (from.id) {
            "celsius" -> {
                val fahrenheit = value * 1.8 + 32
                when (to.id) {
                    "fahrenheit" -> fahrenheit
                    "kelvin" -> fahrenheit / 1.8 + 273.15
                    else -> fahrenheit
                }
            }
            "fahrenheit" -> {
                val celsius = (value - 32) / 1.8
                when (to.id) {
                    "celsius" -> celsius
                    "kelvin" -> celsius + 273.15
                    else -> celsius
                }
            }
            "kelvin" -> {
                val celsius = value - 273.15
                when (to.id) {
                    "celsius" -> celsius
                    "fahrenheit" -> celsius * 1.8 + 32
                    else -> celsius
                }
            }
            else -> {
                val baseValue = value * from.factor
                baseValue / to.factor
            }
        }
    }
}
