package com.sabry.unitconverter

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val Light = lightColorScheme(
    primary = androidx.compose.ui.graphics.Color(0xFF4F46E5),
    secondary = androidx.compose.ui.graphics.Color(0xFF0EA5E9),
    tertiary = androidx.compose.ui.graphics.Color(0xFFF59E0B)
)
private val Dark = darkColorScheme(
    primary = androidx.compose.ui.graphics.Color(0xFFA5B4FC),
    secondary = androidx.compose.ui.graphics.Color(0xFF7DD3FC),
    tertiary = androidx.compose.ui.graphics.Color(0xFFFCD34D)
)

@Composable
fun AppTheme(dark: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) {
    val ctx = LocalContext.current
    val scheme = when {
        Build.VERSION.SDK_INT >= 31 -> if (dark) dynamicDarkColorScheme(ctx) else dynamicLightColorScheme(ctx)
        dark -> Dark
        else -> Light
    }
    MaterialTheme(colorScheme = scheme, content = content)
}
