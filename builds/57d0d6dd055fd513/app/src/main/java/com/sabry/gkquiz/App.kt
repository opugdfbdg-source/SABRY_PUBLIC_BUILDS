package com.sabry.gkquiz

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.PlayArrow
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.material3.*
import androidx.compose.foundation.clickable

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppRoot() {
    var currentScreen by remember { mutableStateOf("start") }
    var currentScore by remember { mutableStateOf(0) }
    var currentTotal by remember { mutableStateOf(0) }
    var bestScore by remember { mutableStateOf(0) }
    var totalQuizzes by remember { mutableStateOf(0) }
    var history by remember { mutableStateOf<List<QuizResult>>(emptyList()) }
    var showHistory by remember { mutableStateOf(false) }

    val store = rememberStore("quiz_data")

    LaunchedEffect(Unit) {
        bestScore = store.getInt(BestScoreKey, 0)
        totalQuizzes = store.getInt(TotalQuizzesKey, 0)
    }

    when (currentScreen) {
        "start" -> StartScreen(
            onStart = {
                currentScreen = "quiz"
            },
            onHistory = {
                showHistory = true
            }
        )
        "quiz" -> QuizScreen(
            questions = Questions,
            onFinished = { score ->
                currentScore = score
                currentTotal = Questions.size
                val newBest = if (score > bestScore) score else bestScore
                val newTotal = totalQuizzes + 1

                store.putInt(BestScoreKey, newBest)
                store.putInt(TotalQuizzesKey, newTotal)

                bestScore = newBest
                totalQuizzes = newTotal

                val newResult = QuizResult(score, Questions.size, "2026-11-28")
                history = history + newResult

                currentScreen = "result"
            }
        )
        "result" -> ResultScreen(
            score = currentScore,
            total = currentTotal,
            bestScore = bestScore,
            onRetry = {
                currentScreen = "start"
            },
            onHome = {
                currentScreen = "start"
            }
        )
    }

    if (showHistory) {
        ModalBottomSheet(
            onDismissRequest = { showHistory = false },
            containerColor = MaterialTheme.colorScheme.surface
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Text(
                    text = "سجل النتائج",
                    style = MaterialTheme.typography.headlineMedium,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )

                if (history.isEmpty()) {
                    EmptyState(text = "لا توجد نتائج بعد")
                } else {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                    ) {
                        items(history) { result ->
                            InfoCard(
                                title = "النتيجة: ${result.score}/${result.total}",
                                value = "التاريخ: ${result.date}"
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                BigButton(
                    text = "إغلاق",
                    onClick = { showHistory = false }
                )
            }
        }
    }
}
```
