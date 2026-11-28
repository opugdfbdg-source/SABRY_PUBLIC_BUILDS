package com.sabry.pomodoro

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistoryScreen(onBack: () -> Unit) {
    val history by remember { mutableStateOf(loadHistory()) }
    val todaySessions = history.filter { it.date == "اليوم" }
    val totalSessions = history.sumOf { it.count }

    AppScreen(
        title = "سجل الجلسات",
        onBack = onBack,
        scroll = true,
        actions = {
            IconButton(onClick = { /* إعادة تحميل */ }) {
                Icon(Icons.Outlined.Refresh, contentDescription = "تحديث")
            }
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // ملخص اليوم
            InfoCard(
                title = "جلسات اليوم",
                value = "${todaySessions.sumOf { it.count }} جلسة"
            )

            // ملخص إجمالي
            InfoCard(
                title = "إجمالي الجلسات",
                value = "$totalSessions جلسة"
            )

            // إحصائيات مبسطة
            if (history.isNotEmpty()) {
                Text(
                    text = "تاريخ الجلسات",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.fillMaxWidth()
                )

                history.forEach { record ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = record.date,
                                style = MaterialTheme.typography.bodyLarge,
                                modifier = Modifier.fillMaxWidth()
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            BarMeter(fraction = record.count.toFloat() / 10f)
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "${record.count} جلسة",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                }
            } else {
                EmptyState(text = "لا توجد جلسات مسجلة بعد")
            }
        }
    }
}
