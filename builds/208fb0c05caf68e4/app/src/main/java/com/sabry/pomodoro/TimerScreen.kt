package com.sabry.pomodoro

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.outlined.PlayArrow
import androidx.compose.material.icons.outlined.Pause
import androidx.compose.material.icons.outlined.Replay
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.List
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.draw.clip

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TimerScreen(
    settings: PomodoroSettings,
    onSettingsClick: () -> Unit,
    onSessionsClick: () -> Unit,
    onComplete: () -> Unit
) {
    var timeLeft by remember { mutableStateOf(settings.workMinutes * 60L) }
    var isRunning by remember { mutableStateOf(false) }
    var isBreak by remember { mutableStateOf(false) }
    var totalSeconds by remember { mutableStateOf(settings.workMinutes * 60L) }
    var sessionCompleted by remember { mutableStateOf(false) }

    LaunchedEffect(isRunning, timeLeft) {
        if (isRunning && timeLeft > 0) {
            var delay = 1000L
            while (isRunning && timeLeft > 0) {
                delay = delay.toLong()
                kotlinx.coroutines.delay(delay)
                timeLeft--
            }
            if (timeLeft == 0L) {
                isRunning = false
                if (!isBreak) {
                    sessionCompleted = true
                    timeLeft = settings.breakMinutes * 60L
                    totalSeconds = settings.breakMinutes * 60L
                    isBreak = true
                    onComplete()
                } else {
                    isBreak = false
                    sessionCompleted = false
                    timeLeft = settings.workMinutes * 60L
                    totalSeconds = settings.workMinutes * 60L
                }
            }
        }
    }

    AppScreen(
        title = AppTitle,
        onBack = null,
        scroll = false,
        actions = {
            IconButton(onClick = onSettingsClick) {
                Icon(Icons.Outlined.Settings, contentDescription = "الإعدادات")
            }
            IconButton(onClick = onSessionsClick) {
                Icon(Icons.Outlined.List, contentDescription = "الجلسات")
            }
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Status indicator
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (isBreak) Color(0xFF4CAF50) else Color(0xFF2196F3)
                )
            ) {
                Text(
                    text = if (isBreak) "وقت الراحة" else "وقت العمل",
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    fontSize = 20.sp
                )
            }

            // Timer display
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = formatTime(timeLeft),
                        fontWeight = FontWeight.Bold,
                        fontSize = 48.sp,
                        color = if (isBreak) Color(0xFF4CAF50) else Color(0xFF2196F3)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "متبقي: ${formatTime(timeLeft)}",
                        fontSize = 16.sp,
                        color = Color.Gray
                    )
                }
            }

            // Progress bar
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp),
                shape = RoundedCornerShape(8.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .background(Color.LightGray, RoundedCornerShape(4.dp))
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(if (totalSeconds > 0) timeLeft.toFloat() / totalSeconds.toFloat() else 0f)
                            .height(8.dp)
                            .background(
                                if (isBreak) Color(0xFF4CAF50) else Color(0xFF2196F3),
                                RoundedCornerShape(4.dp)
                            )
                    )
                }
            }

            // Session completion indicator
            if (sessionCompleted) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 16.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Filled.Check,
                            contentDescription = "تمت الجلسة",
                            tint = Color(0xFF4CAF50),
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "تمت الجلسة بنجاح!",
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF2E7D32)
                        )
                    }
                }
            }

            // Control buttons
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                // Reset button
                OutlinedButton(
                    onClick = {
                        timeLeft = if (isBreak) settings.breakMinutes * 60L else settings.workMinutes * 60L
                        totalSeconds = if (isBreak) settings.breakMinutes * 60L else settings.workMinutes * 60L
                        isRunning = false
                        sessionCompleted = false
                    },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(Icons.Outlined.Replay, contentDescription = "إعادة ضبط")
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(ResetButton)
                }

                Spacer(modifier = Modifier.width(16.dp))

                // Play/Pause button
                Button(
                    onClick = { isRunning = !isRunning },
                    modifier = Modifier.weight(1.5f),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isRunning) Color(0xFFFF9800) else Color(0xFF4CAF50)
                    )
                ) {
                    Icon(
                        if (isRunning) Icons.Outlined.Pause else Icons.Outlined.PlayArrow,
                        contentDescription = if (isRunning) PauseButton else StartButton
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(if (isRunning) PauseButton else StartButton)
                }

                Spacer(modifier = Modifier.width(16.dp))

                // Complete button (only visible when break is active)
                if (isBreak) {
                    Button(
                        onClick = {
                            isBreak = false
                            sessionCompleted = false
                            timeLeft = settings.workMinutes * 60L
                            totalSeconds = settings.workMinutes * 60L
                            isRunning = false
                        },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2196F3))
                    ) {
                        Icon(Icons.Outlined.PlayArrow, contentDescription = "استئناف")
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(ResumeButton)
                    }
                }
            }

            // Settings info
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Text(
                        text = "الإعدادات الحالية:",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = Color.DarkGray
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "$WorkLabel: ${settings.workMinutes} دقيقة",
                        fontSize = 14.sp,
                        color = Color.Gray
                    )
                    Text(
                        text = "$BreakLabel: ${settings.breakMinutes} دقيقة",
                        fontSize = 14.sp,
                        color = Color.Gray
                    )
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
