package com.sabry.unitconverter

import androidx.compose.ui.draw.alpha

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

/** Verified building blocks. Prefer these over hand-written equivalents. */

/** Screen with a top bar. onBack != null shows a back arrow. scroll=true makes the content scrollable. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppScreen(
    title: String,
    onBack: (() -> Unit)? = null,
    scroll: Boolean = false,
    actions: @Composable RowScope.() -> Unit = {},
    bottomBar: @Composable () -> Unit = {},
    content: @Composable ColumnScope.() -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(title) },
                navigationIcon = {
                    if (onBack != null) IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = actions
            )
        },
        bottomBar = bottomBar
    ) { pad ->
        Column(
            Modifier.padding(pad).padding(16.dp).fillMaxSize().then(if (scroll) Modifier.verticalScroll(rememberScrollState()) else Modifier),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            content = content
        )
    }
}

@Composable
fun BigButton(text: String, onClick: () -> Unit, modifier: Modifier = Modifier, enabled: Boolean = true) {
    Button(onClick = onClick, enabled = enabled, modifier = modifier.fillMaxWidth().height(52.dp)) { Text(text) }
}

@Composable
fun SoftButton(text: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    OutlinedButton(onClick = onClick, modifier = modifier.fillMaxWidth().height(48.dp)) { Text(text) }
}

@Composable
fun InfoCard(title: String, value: String, modifier: Modifier = Modifier) {
    ElevatedCard(modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp)) {
            Text(title, style = MaterialTheme.typography.labelLarge)
            Text(value, style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.primary)
        }
    }
}

@Composable
fun EmptyState(text: String, modifier: Modifier = Modifier) {
    Box(modifier.fillMaxWidth().padding(32.dp), contentAlignment = Alignment.Center) {
        Text(text, style = MaterialTheme.typography.bodyLarge, textAlign = TextAlign.Center)
    }
}

/** Selectable option row (quiz answers, choices). state: 0 normal, 1 correct (green), 2 wrong (red), 3 selected. */
@Composable
fun ChoiceCard(text: String, state: Int, enabled: Boolean, onClick: () -> Unit) {
    val bg = when (state) {
        1 -> androidx.compose.ui.graphics.Color(0xFF2E7D32).copy(alpha = 0.35f)
        2 -> androidx.compose.ui.graphics.Color(0xFFC62828).copy(alpha = 0.35f)
        3 -> MaterialTheme.colorScheme.primaryContainer
        else -> MaterialTheme.colorScheme.surfaceVariant
    }
    Card(
        modifier = Modifier.fillMaxWidth().clickable(enabled = enabled) { onClick() },
        colors = CardDefaults.cardColors(containerColor = bg)
    ) { Text(text, modifier = Modifier.padding(16.dp), style = MaterialTheme.typography.bodyLarge) }
}

/** Single choice chips in a horizontal row. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChipRow(options: List<String>, selected: Int, onSelect: (Int) -> Unit) {
    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        items(options.size) { i ->
            FilterChip(selected = selected == i, onClick = { onSelect(i) }, label = { Text(options[i]) })
        }
    }
}

@Composable
fun SwitchRow(label: String, checked: Boolean, onChange: (Boolean) -> Unit) {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Text(label, Modifier.weight(1f), style = MaterialTheme.typography.titleMedium)
        Switch(checked = checked, onCheckedChange = onChange)
    }
}

@Composable
fun ConfirmDialog(title: String, confirm: String, cancel: String, onConfirm: () -> Unit, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        confirmButton = { TextButton(onClick = onConfirm) { Text(confirm) } },
        dismissButton = { TextButton(onClick = onDismiss) { Text(cancel) } }
    )
}

/** Horizontal bar, fraction 0..1. */
@Composable
fun BarMeter(fraction: Float, modifier: Modifier = Modifier) {
    Box(modifier.fillMaxWidth().height(10.dp).clip(RoundedCornerShape(5.dp)).background(MaterialTheme.colorScheme.surfaceVariant)) {
        Box(Modifier.fillMaxWidth(fraction.coerceIn(0.02f, 1f)).height(10.dp).clip(RoundedCornerShape(5.dp)).background(MaterialTheme.colorScheme.primary))
    }
}

/** Tiny persistent storage (SharedPreferences). Use: val store = rememberStore("name"); store.getInt("best", 0); store.putInt("best", 5). */
class Store(private val p: android.content.SharedPreferences) {
    fun getInt(k: String, d: Int = 0): Int = p.getInt(k, d)
    fun putInt(k: String, v: Int) { p.edit().putInt(k, v).apply() }
    fun getString(k: String, d: String = ""): String = p.getString(k, d) ?: d
    fun putString(k: String, v: String) { p.edit().putString(k, v).apply() }
    fun getBool(k: String, d: Boolean = false): Boolean = p.getBoolean(k, d)
    fun putBool(k: String, v: Boolean) { p.edit().putBoolean(k, v).apply() }
}

@Composable
fun rememberStore(name: String): Store {
    val ctx = LocalContext.current
    return remember(name) { Store(ctx.getSharedPreferences(name, Context.MODE_PRIVATE)) }
}
