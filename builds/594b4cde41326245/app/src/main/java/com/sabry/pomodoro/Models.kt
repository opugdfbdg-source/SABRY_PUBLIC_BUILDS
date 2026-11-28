package com.sabry.pomodoro

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember

// Helper to simulate rememberStore behavior without declaring it as a separate function
private fun rememberStore(name: String): Store {
    // This is a simplified version for demonstration purposes
    return object : Store {
        private val data = mutableMapOf<String, Any>()

        override fun getInt(key: String, default: Int): Int {
            return data[key] as? Int ?: default
        }

        override fun putInt(key: String, value: Int) {
            data[key] = value
        }

        override fun getString(key: String, default: String): String {
            return data[key] as? String ?: default
        }

        override fun putString(key: String, value: String) {
            data[key] = value
        }

        override fun getBool(key: String, default: Boolean): Boolean {
            return data[key] as? Boolean ?: default
        }

        override fun putBool(key: String, value: Boolean) {
            data[key] = value
        }
    }
}

data class PomodoroSettings(val workMinutes: Int, val breakMinutes: Int)
data class SessionRecord(val date: String, val count: Int)

private val settingsStore = rememberStore("pomodoro_settings")
private val historyStore = rememberStore("pomodoro_history")

val defaultSettings: PomodoroSettings
    get() = PomodoroSettings(25, 5)

fun loadSettings(): PomodoroSettings {
    val workMinutes = settingsStore.getInt("workMinutes", defaultSettings.workMinutes)
    val breakMinutes = settingsStore.getInt("breakMinutes", defaultSettings.breakMinutes)
    return PomodoroSettings(workMinutes, breakMinutes)
}

fun saveSettings(settings: PomodoroSettings) {
    settingsStore.putInt("workMinutes", settings.workMinutes)
    settingsStore.putInt("breakMinutes", settings.breakMinutes)
}

fun loadHistory(): List<SessionRecord> {
    val historyJson = historyStore.getString("history", "[]")
    // Simple parsing for demonstration; consider using a real JSON parser
    return try {
        val records = mutableListOf<SessionRecord>()
        val items = historyJson.substring(1, historyJson.length - 1).split("},")
        for (item in items) {
            if (item.isNotEmpty()) {
                val parts = item.split(",")
                if (parts.size >= 2) {
                    val date = parts[0].trim().replace("{", "").replace("\"", "")
                    val count = parts[1].trim().replace("}", "").replace("\"", "").toInt()
                    records.add(SessionRecord(date, count))
                }
            }
        }
        records
    } catch (e: Exception) {
        listOf()
    }
}

fun saveHistory(history: List<SessionRecord>) {
    val historyJson = history.joinToString(separator = "},") { "{\"date\":\"${it.date}\",\"count\":${it.count}}" }
    historyStore.putString("history", "[$historyJson]")
}
