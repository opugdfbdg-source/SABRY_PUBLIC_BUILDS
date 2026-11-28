package com.sabry.quiz

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ResultScreen(
    result: QuizResult,
    bestScore: Int,
    onRestart: () -> Unit,
    onHome: () -> Unit
) {
    AppScreen(
        title = "النتيجة",
        onBack = onHome,
        scroll = true,
        actions = {
            Text(
                text = "أفضل نتيجة: $bestScore",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.primary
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
            // عرض الدرجة
            Text(
                text = "نتيجتك",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            Text(
                text = "${result.score} / ${result.total}",
                style = MaterialTheme.typography.displayLarge,
                color = if (result.score == result.total) MaterialTheme.colorScheme.primary
                else MaterialTheme.colorScheme.onSurface
            )

            // شريط التقدم
            BarMeter(fraction = result.score.toFloat() / result.total.toFloat())

            // تاريخ الاختبار
            InfoCard(title = "تاريخ الاختبار", value = result.date)

            // مقارنة بأفضل نتيجة
            if (bestScore > 0) {
                InfoCard(
                    title = "أفضل نتيجة سابقة",
                    value = "$bestScore / $result.total"
                )
            } else {
                InfoCard(title = "أفضل نتيجة", value = "لم يتم الحفظ بعد")
            }

            Spacer(modifier = Modifier.height(16.dp))

    // أزرار التحكم
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                BigButton(
                    text = "إعادة الاختبار",
                    onClick = onRestart,
                    modifier = Modifier.weight(1f)
                )

                BigButton(
                    text = "الرئيسية",
                    onClick = onHome,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}
