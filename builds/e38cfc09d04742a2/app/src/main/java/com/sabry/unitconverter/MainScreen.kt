package com.sabry.unitconverter

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.BuildOutlined
import androidx.compose.material.icons.filled.CenterFocusStrong
import androidx.compose.material.icons.filled.CenterFocusStrongOutlined
import androidx.compose.material.icons.filled.Scale
import androidx.compose.material.icons.filled.ScaleOutlined
import androidx.compose.material.icons.filled.Thermostat
import androidx.compose.material.icons.filled.ThermostatOutlined
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.Build
import androidx.compose.material.icons.outlined.BuildOutlined
import androidx.compose.material.icons.outlined.CenterFocusStrong
import androidx.compose.material.icons.outlined.CenterFocusStrongOutlined
import androidx.compose.material.icons.outlined.Scale
import androidx.compose.material.icons.outlined.ScaleOutlined
import androidx.compose.material.icons.outlined.Thermostat
import androidx.compose.material.icons.outlined.ThermostatOutlined
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(onSelectCategory: (UnitCategory) -> Unit) {
    AppScreen(
        title = "وحدة التحويل",
        onBack = null,
        scroll = true,
        actions = {
            IconButton(onClick = {}) {
                Icon(Icons.Filled.Build, contentDescription = "إعدادات")
            }
        },
        content = {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(CATEGORIES) { category ->
                    ChoiceCard(
                        text = category.name,
                        state = 0,
                        enabled = true,
                        onClick = { onSelectCategory(category) }
                    )
                }
            }
        }
    )
}
