package com.sabry.gkquiz

import androidx.compose.material3.*

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.History
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun StartScreen(onStart: () -> Unit, onHistory: () -> Unit) {
    AppScreen(
        title = "اختبار معلومات عامة",
        scroll = true,
        content = {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                Text(
                    text = "مرحباً بك في تطبيق اختبار المعلومات العامة",
                    fontSize = 20.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )

                Text(
                    text = "اختبر معلوماتك مع أسئلة متنوعة وعداد زمني",
                    fontSize = 16.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )

                BigButton(
                    text = "ابدأ الاختبار",
                    onClick = onStart,
                    modifier = Modifier.fillMaxWidth()
                )

                SoftButton(
                    text = "عرض السجل",
                    onClick = onHistory,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    )
}
