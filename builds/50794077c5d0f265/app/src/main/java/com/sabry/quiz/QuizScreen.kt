package com.sabry.quiz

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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizScreen(
    question: Question,
    onAnswer: (Boolean) -> Unit,
    timeLeft: Int,
    currentQuestionIndex: Int,
    totalQuestions: Int,
    onBack: (() -> Unit)? = null
) {
    AppScreen(
        title = "السؤال $currentQuestionIndex من $totalQuestions",
        onBack = onBack,
        actions = {
            Icon(
                imageVector = if (timeLeft > 0) Icons.Filled.Timer else Icons.Outlined.Timer,
                contentDescription = "الوقت المتبقي",
                modifier = Modifier.padding(end = 16.dp)
            )
            Text(
                text = "$timeLeft ثانية",
                modifier = Modifier.padding(end = 16.dp)
            )
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            Text(
                text = question.text,
                style = MaterialTheme.typography.headlineSmall,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                itemsIndexed(question.options) { index, option ->
                    ChoiceCard(
                        text = option,
                        state = 0,
                        enabled = true,
                        onClick = {
                            val isCorrect = index == question.correctIndex
                            onAnswer(isCorrect)
                        }
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                BigButton(
                    text = "تأكيد الإجابة",
                    onClick = {
                        // يتم التعامل مع الإجابة عبر onClick في ChoiceCard
                    },
                    modifier = Modifier.fillMaxWidth(0.8f)
                )
            }
        }
    }
}
