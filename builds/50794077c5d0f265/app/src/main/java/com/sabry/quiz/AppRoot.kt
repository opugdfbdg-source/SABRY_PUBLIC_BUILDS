package com.sabry.quiz

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*

import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable

@Composable
fun AppRoot() {
    val store = rememberStore("quiz_prefs")
    var bestScore by remember { mutableIntStateOf(store.getInt("best", 0)) }
    var currentScreen by remember { mutableIntStateOf(0) }
    var currentScore by remember { mutableIntStateOf(0) }
    var currentQuestionIndex by remember { mutableIntStateOf(0) }
    var timeLeft by remember { mutableIntStateOf(30) }
    var isFinished by remember { mutableStateOf(false) } // Line 17: Fixed to mutableStateOf

    LaunchedEffect(currentScreen) {
        if (currentScreen == 0) {
            currentScore = 0
            currentQuestionIndex = 0
            timeLeft = 30
            isFinished = false // Line 24: Correct
        }
    }

    when (currentScreen) {
        0 -> StartScreen(
            onStart = { currentScreen = 1 },
            bestScore = bestScore
        )
        1 -> QuizScreen(
            question = Questions[currentQuestionIndex],
            onAnswer = { isCorrect ->
                if (isCorrect) currentScore++
                if (currentQuestionIndex < Questions.size - 1) {
                    currentQuestionIndex++
                    timeLeft = 30
                } else {
                    isFinished = true // Line 41: Correct
                    if (currentScore > bestScore) {
                        bestScore = currentScore
                        store.putInt("best", bestScore)
                    }
                    currentScreen = 2
                }
            },
            timeLeft = timeLeft,
            currentQuestionIndex = currentQuestionIndex,
            totalQuestions = Questions.size
        )
        2 -> ResultScreen(
            score = currentScore,
            bestScore = bestScore,
            onRetry = {
                currentScore = 0
                currentQuestionIndex = 0
                timeLeft = 30
                isFinished = false // Line 60: Correct
                currentScreen = 1
            }
        )
    }
}
