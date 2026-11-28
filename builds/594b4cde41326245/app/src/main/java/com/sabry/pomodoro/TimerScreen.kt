package com.sabry.pomodoro

import kotlinx.coroutines.delay

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.ArrowForward
import androidx.compose.material.icons.outlined.PlayArrow
import androidx.compose.material.icons.outlined.Pause
import androidx.compose.material.icons.outlined.Replay
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.List
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TimerScreen(
    onNavigateSettings: () -> Unit,
    onNavigateHistory: () -> Unit
) {
    var timeLeft by remember { mutableStateOf(25 * 60L) }
    var isRunning by remember { mutableStateOf(false) }
    var isWorkSession by remember { mutableStateOf(true) }
    val settings = loadSettings()
    val workSeconds = settings.workMinutes * 60L
    val breakSeconds = settings.breakMinutes * 60L

    LaunchedEffect(isRunning, timeLeft) {
        if (isRunning) {
            while (timeLeft > 0) {
                delay(1000)
                timeLeft--
            }
            if (timeLeft == 0) {
                isRunning = false
                if (isWorkSession) {
                    isWorkSession = false
                    timeLeft = breakSeconds
                } else {
                    isWorkSession = true
                    timeLeft = workSeconds
                }
            }
        }
    }

    AppScreen(
        title = "مؤقت بومودورو",
        scroll = false,
        actions = {
            IconButton(onClick = { onNavigateSettings() }) {
                Icon(Icons.Outlined.Settings, contentDescription = "الإعدادات")
            }
            IconButton(onClick = { onNavigateHistory() }) {
                Icon(Icons.Outlined.List, contentDescription = "السجل")
            }
        },
        bottomBar = {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = {
                        if (isRunning) {
                            isRunning = false
                        } else {
                            isRunning = true
                        }
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(
                        if (isRunning) Icons.Outlined.Pause else Icons.Outlined.PlayArrow,
                        contentDescription = if (isRunning) "إيقاف" else "بدء"
                    )
                    Text(if (isRunning) "إيقاف" else "بدء")
                }
                Button(
                    onClick = {
                        isRunning = false
                        timeLeft = if (isWorkSession) workSeconds else breakSeconds
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(Icons.Outlined.Replay, contentDescription = "إعادة")
                    Text("إعادة")
                }
            }
        }
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = if (isWorkSession) "وقت العمل" else "وقت الراحة",
                style = MaterialTheme.typography.headlineMedium
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = formatTime(timeLeft),
                style = MaterialTheme.typography.displayLarge
            )
            Spacer(modifier = Modifier.height(32.dp))
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Button(onClick = {
                    if (isWorkSession) {
                        timeLeft = breakSeconds
                    } else {
                        timeLeft = workSeconds
                    }
                    isRunning = false
                }) {
                    Text("تبديل")
                }
            }
        }
    }
}

private fun formatTime(seconds: Long): String {
    val minutes = seconds / 60
    val secs = seconds % 60
    return String.format("%02d:%02d", minutes, secs)
}
