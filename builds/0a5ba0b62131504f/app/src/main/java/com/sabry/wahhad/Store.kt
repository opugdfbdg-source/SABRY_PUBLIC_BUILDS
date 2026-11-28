package com.sabry.wahhad

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*

import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.runtime.saveable.rememberSaveable

data class ConversionRecord(
    val id: String,
    val value: Double,
    val fromName: String,
    val toName: String,
    val result: Double,
    val timestamp: Long
)

@Composable
fun rememberStore(name: String): Store {
    var data by rememberSaveable(
        stateSaver = listSaver(
            save = { it.toList() },
            restore = { it.toMutableStateList() }
        ),
        key = name
    ) {
        mutableStateListOf<ConversionRecord>()
    }

    val store = remember(name) {
        object : Store {
            override fun getInt(key: String, default: Int): Int = 0
            override fun putInt(key: String, value: Int) {}
            override fun getString(key: String, default: String): String = default
            override fun putString(key: String, value: String) {}
            override fun getBool(key: String, default: Boolean): Boolean = default
            override fun putBool(key: String, value: Boolean) {}
        }
    }
    return store
}

fun getSavedConversions(): List<ConversionRecord> {
    return emptyList()
}

fun saveConversion(record: ConversionRecord) {
}

fun deleteConversion(id: String) {
}
