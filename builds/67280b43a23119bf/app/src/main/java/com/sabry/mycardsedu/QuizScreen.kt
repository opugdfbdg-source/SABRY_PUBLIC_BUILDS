package com.sabry.mycardsedu

import androidx.lifecycle.viewmodel.compose.viewModel

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
fun QuizScreen(viewModel: QuizViewModel, onBack: () -> Unit, onResult: (Int) -> Unit) {
    val currentCard by viewModel.currentCard.collectAsState()
    val score by viewModel.score.collectAsState()
    val isFlipped by viewModel.isFlipped.collectAsState()

    AppScreen(
        title = "تدرب على البطاقات",
        onBack = onBack,
        actions = {
            IconButton(onClick = { viewModel.loadCardsForGroup(currentCard?.groupId ?: 1L) }) {
                Icon(Icons.Default.Refresh, contentDescription = "إعادة التحميل")
            }
        }
    ) {
        if (currentCard == null) {
            EmptyState(text = "لا توجد بطاقات في هذه المجموعة")
        } else {
            currentCard?.let { card ->
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    // عرض السؤال
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                            .height(200.dp),
                        shape = RoundedCornerShape(12.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                    ) {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = if (isFlipped) card.answer else card.question,
                                modifier = Modifier.padding(16.dp),
                                style = MaterialTheme.typography.headlineMedium,
                                textAlign = TextAlign.Center
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // أزرار التقييم
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        IconButton(onClick = { viewModel.recordAnswer(false) }) {
                            Icon(Icons.Default.Close, contentDescription = "خطأ", tint = MaterialTheme.colorScheme.error)
                        }
                        IconButton(onClick = { viewModel.nextCard() }) {
                            Icon(Icons.Default.ArrowForward, contentDescription = "التالي")
                        }
                        IconButton(onClick = { viewModel.recordAnswer(true) }) {
                            Icon(Icons.Default.Check, contentDescription = "صحيح", tint = MaterialTheme.colorScheme.primary)
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    // عرض التقدم
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = "النتيجة: $score")
                        BarMeter(fraction = score.toFloat() / 10f)
                    }
                }
            }
        }
    }
}
