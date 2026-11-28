package com.sabry.quiz

import androidx.compose.ui.text.font.FontWeight

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.PlayArrow
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizScreen(
    onFinished: (QuizResult) -> Unit,
    viewModel: QuizViewModel = viewModel()
) {
    val state by viewModel.state.collectAsState()
    val questions = viewModel.questions
    val currentQuestionIndex = viewModel.currentQuestionIndex
    val currentQuestion = if (currentQuestionIndex < questions.size) questions[currentQuestionIndex] else null

    AppScreen(
        title = "اختبار المعلومات",
        scroll = true,
        actions = {
            if (currentQuestionIndex > 0) {
                IconButton(onClick = { viewModel.previousQuestion() }) {
                    Icon(Icons.Outlined.ArrowBack, contentDescription = "السؤال السابق")
                }
            }
            Spacer(modifier = Modifier.weight(1f))
            Text(
                text = "${currentQuestionIndex + 1} / ${questions.size}",
                fontSize = 16.sp,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.weight(1f))
            IconButton(onClick = { viewModel.restartQuiz() }) {
                Icon(Icons.Outlined.Refresh, contentDescription = "إعادة الاختبار")
            }
        }
    ) {
        if (currentQuestion == null) {
            EmptyState(text = "لا توجد أسئلة")
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Progress Bar
                LinearProgressIndicator(
                    progress = (currentQuestionIndex + 1) / questions.size.toFloat(),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp)
                )

                // Question Text
                Text(
                    text = currentQuestion.question,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 24.dp)
                )

                // Options
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(currentQuestion.options.indices) { index ->
                        ChoiceCard(
                            text = currentQuestion.options[index],
                            state = when {
                                state.answered && index == currentQuestion.correctIndex -> 1
                                state.answered && index == state.selectedIndex && index != currentQuestion.correctIndex -> 2
                                !state.answered && index == state.selectedIndex -> 3
                                else -> 0
                            },
                            enabled = !state.answered,
                            onClick = {
                                if (!state.answered) {
                                    viewModel.selectAnswer(index)
                                }
                            }
                        )
                    }
                }

                // Navigation Buttons
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (state.answered) {
                        BigButton(
                            text = "التالي",
                            onClick = {
                                if (currentQuestionIndex + 1 < questions.size) {
                                    viewModel.nextQuestion()
                                } else {
                                    val result = QuizResult(
                                        score = viewModel.correctAnswers,
                                        total = questions.size,
                                        date = java.time.LocalDateTime.now().toString()
                                    )
                                    onFinished(result)
                                }
                            },
                            modifier = Modifier.weight(1f)
                        )
                    } else {
                        BigButton(
                            text = "تحقق",
                            onClick = {
                                if (state.selectedIndex != -1) {
                                    viewModel.checkAnswer()
                                }
                            },
                            modifier = Modifier.weight(1f),
                            enabled = state.selectedIndex != -1
                        )
                    }
                }
            }
        }
    }
}
