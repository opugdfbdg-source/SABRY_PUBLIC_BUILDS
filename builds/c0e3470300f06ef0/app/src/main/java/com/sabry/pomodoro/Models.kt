package com.sabry.pomodoro

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

data class PomodoroSettings(
    val workMinutes: Int = 25,
    val breakMinutes: Int = 5
)

val AppTitle = "مؤقت بومودورو"
val WorkLabel = "وقت العمل (دقائق)"
val BreakLabel = "وقت الراحة (دقائق)"
val StartButton = "ابدأ"
val PauseButton = "إيقاف مؤقت"
val ResumeButton = "استئناف"
val ResetButton = "إعادة ضبط"
val SettingsTitle = "الإعدادات"
val SessionsTitle = "سجل الجلسات"
val SessionsToday = "الجلسات المكتملة اليوم:"
val NoSessions = "لم تكمل أي جلسة بعد"
val SettingsSaved = "تم حفظ الإعدادات"
val ConfirmReset = "هل تريد إعادة المؤقت؟"
val Yes = "نعم"
val No = "لا"
