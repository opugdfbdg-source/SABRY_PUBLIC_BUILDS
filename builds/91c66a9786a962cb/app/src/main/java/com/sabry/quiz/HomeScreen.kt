package com.sabry.quiz

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(onStart: () -> Unit) {
    AppScreen(
        title = "اختبار معلومات عامة",
        scroll = false,
        actions = {
            IconButton(onClick = { /* يمكن إضافة إعدادات لاحقاً */ }) {
                Icon(Icons.Default.Info, contentDescription = "معلومات")
            }
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // أيقونة التطبيق
            Icon(
                imageVector = Icons.Default.PlayArrow,
                contentDescription = "شعار التطبيق",
                modifier = Modifier
                    .size(120.dp)
                    .padding(bottom = 32.dp),
                tint = MaterialTheme.colorScheme.primary
            )

            // العنوان الرئيسي
            Text(
                text = "اختبار المعلومات العامة",
                style = MaterialTheme.typography.headlineLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                ),
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            // وصف التطبيق
            Text(
                text = "اختبر معلوماتك في مختلف المجالات\nهل أنت مستعد للتحدي؟",
                style = MaterialTheme.typography.bodyLarge,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(bottom = 48.dp)
            )

            // زر بدء الاختبار
            BigButton(
                text = "ابدأ الاختبار",
                onClick = onStart,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                enabled = true
            )

            Spacer(modifier = Modifier.height(24.dp))

            // معلومات إضافية
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                InfoCard(title = "10", value = "أسئلة")
                InfoCard(title = "1", value = "دقيقة")
                InfoCard(title = "100", value = "درجة")
            }
        }
    }
}
