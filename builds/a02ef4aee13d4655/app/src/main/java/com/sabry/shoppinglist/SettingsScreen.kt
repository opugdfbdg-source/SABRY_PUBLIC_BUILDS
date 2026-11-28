package com.sabry.shoppinglist

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    onBack: () -> Unit
) {
    var currency by remember { mutableStateOf("جنيه مصري") }
    var notificationsEnabled by remember { mutableStateOf(true) }

    AppScreen(
        title = "الإعدادات",
        onBack = onBack
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "تخصيص التطبيق",
                modifier = Modifier.padding(bottom = 8.dp)
            )

            Spacer(modifier = Modifier.height(8.dp))

            ChoiceCard(
                text = "العملة: $currency",
                state = 0,
                enabled = true,
                onClick = {
                    currency = when (currency) {
                        "جنيه مصري" -> "دولار أمريكي"
                        "دولار أمريكي" -> "يورو"
                        "يورو" -> "جنيه مصري"
                        else -> "جنيه مصري"
                    }
                }
            )

            Spacer(modifier = Modifier.height(16.dp))

            SwitchRow(
                label = "تفعيل التنبيهات",
                checked = notificationsEnabled,
                onChange = { notificationsEnabled = it }
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "تم حفظ الإعدادات",
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                textAlign = TextAlign.Center,
                color = androidx.compose.material3.MaterialTheme.colorScheme.primary
            )
        }
    }
}
