package com.sabry.gkquiz

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.outlined.Timer
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizScreen(
    questions: List<Question>,
    onFinished: (Int) -> Unit
) {
    var currentIndex by remember { mutableStateOf(0) }
    var score by remember { mutableStateOf(0) }
    var selectedOption by remember { mutableStateOf<Int?>(null) }
    var isAnswered by remember { mutableStateOf(false) }
    var timeLeft by remember { mutableStateOf(10L) }
    var isRunning by remember { mutableStateOf(true) }

    LaunchedEffect(isRunning, timeLeft) {
        if (isRunning && timeLeft > 0) {
            delay(1000)
            timeLeft--
        } else if (timeLeft == 0 && !isAnswered) {
            isAnswered = true
            // Time's up, treat as wrong
            selectedOption = -1
        }
    }

    AppScreen(
        title = "اختبار المعرفة",
        scroll = true,
        actions = {
            Text(
                text = if (timeLeft > 0) "$timeLeft" else "انتهى الوقت",
                modifier = Modifier.padding(horizontal = 12.dp),
                color = if (timeLeft > 3) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.titleMedium
            )
        },
        content = {
            if (currentIndex < questions.size) {
                val currentQuestion = questions[currentIndex]
                
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Progress Bar
                    LinearProgressIndicator(
                        progress = (currentIndex.toFloat() + 1) / questions.size.toFloat(),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 16.dp),
                        trackColor = MaterialTheme.colorScheme.surfaceVariant
                    )

                    Text(
                        text = "السؤال ${currentIndex + 1} من ${questions.size}",
                        modifier = Modifier.padding(bottom = 8.dp),
                        style = MaterialTheme.typography.bodyMedium
                    )

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        shape = MaterialTheme.shapes.medium
                    ) {
                        Text(
                            text = currentQuestion.text,
                            modifier = Modifier.padding(16.dp),
                            style = MaterialTheme.typography.titleLarge
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        itemsIndexed(currentQuestion.options) { index, option ->
                            ChoiceCard(
                                text = option,
                                state = when {
                                    isAnswered && index == currentQuestion.answer -> 1
                                    isAnswered && index == selectedOption -> 2
                                    selectedOption == index -> 3
                                    else -> 0
                                },
                                enabled = !isAnswered,
                                onClick = {
                                    if (!isAnswered) {
                                        selectedOption = index
                                        isAnswered = true
                                        if (index == currentQuestion.answer) {
                                            score++
                                        }
                                    }
                                },
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    if (isAnswered) {
                        Button(
                            onClick = {
                                if (currentIndex + 1 < questions.size) {
                                    currentIndex++
                                    selectedOption = null
                                    isAnswered = false
                                    timeLeft = 10L
                                } else {
                                    onFinished(score)
                                }
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(if (currentIndex + 1 < questions.size) "التالي" else "عرض النتيجة")
                        }
                    } else {
                        Button(
                            onClick = {
                                selectedOption = if (selectedOption == null) 0 else selectedOption
                                isAnswered = true
                                if (selectedOption == currentQuestion.answer) {
                                    score++
                                }
                            },
                            modifier = Modifier.fillMaxWidth(),
                            enabled = selectedOption != null
                        ) {
                            Text("تأكيد الإجابة")
                        }
                    }
                }
            } else {
                onFinished(score)
            }
        }
    )
}
