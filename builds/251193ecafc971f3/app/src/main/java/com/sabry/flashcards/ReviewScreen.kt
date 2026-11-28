package com.sabry.flashcards

import androidx.compose.material.icons.automirrored.filled.ArrowBack

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Shuffle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReviewScreen(
    cards: List<Card>,
    onBack: () -> Unit
) {
    var currentIndex by remember { mutableStateOf(0) }
    var isFlipped by remember { mutableStateOf(false) }
    var isShuffled by remember { mutableStateOf(false) }
    var currentCards by remember { mutableStateOf(cards) }

    AppScreen(
        title = "مراجعة البطاقات",
        onBack = onBack,
        scroll = false,
        actions = {
            IconButton(onClick = {
                currentCards = currentCards.shuffled()
                isShuffled = !isShuffled
                currentIndex = 0
                isFlipped = false
            }) {
                Icon(Icons.Filled.Shuffle, contentDescription = "خلط البطاقات")
            }
            IconButton(onClick = {
                currentCards = cards
                isShuffled = false
                currentIndex = 0
                isFlipped = false
            }) {
                Icon(Icons.Filled.Refresh, contentDescription = "إعادة تعيين")
            }
        },
        bottomBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = {
                    if (currentIndex > 0) {
                        currentIndex--
                        isFlipped = false
                    }
                }) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "البطاقة السابقة")
                }
                Text(
                    text = "${currentIndex + 1} / ${currentCards.size}",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
                IconButton(onClick = {
                    if (currentIndex < currentCards.size - 1) {
                        currentIndex++
                        isFlipped = false
                    }
                }) {
                    Icon(Icons.Filled.ArrowForward, contentDescription = "البطاقة التالية")
                }
            }
        }
    ) {
        if (currentCards.isEmpty()) {
            EmptyState(text = "لا توجد بطاقات للمراجعة")
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp)
                        .clickable { isFlipped = !isFlipped }
                        .padding(8.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (isFlipped) Color(0xFFE3F2FD) else Color(0xFFF5F5F5)
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = if (isFlipped) currentCards[currentIndex].answer else currentCards[currentIndex].question,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth()
                        )
                        if (isFlipped) {
                            Spacer(modifier = Modifier.height(16.dp))
                            Text(
                                text = "اضغط للعودة للسؤال",
                                fontSize = 14.sp,
                                color = Color.Gray
                            )
                        } else {
                            Spacer(modifier = Modifier.height(16.dp))
                            Text(
                                text = "اضغط لرؤية الجواب",
                                fontSize = 14.sp,
                                color = Color.Gray
                            )
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(24.dp))
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    BigButton(
                        text = "علامة صحيحة",
                        onClick = {
                            // يمكن إضافة منطق لتمييز الإجابات الصحيحة
                        },
                        modifier = Modifier.weight(1f)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    BigButton(
                        text = "علامة خاطئة",
                        onClick = {
                            // يمكن إضافة منطق لتمييز الإجابات الخاطئة
                        },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}
```
