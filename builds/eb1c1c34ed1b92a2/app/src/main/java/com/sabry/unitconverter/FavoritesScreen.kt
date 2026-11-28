package com.sabry.unitconverter

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavoritesScreen(onBack: () -> Unit) {
    val store = rememberStore("favorites")
    val records = remember { mutableStateListOf<ConversionRecord>() }
    var showDeleteDialog by remember { mutableStateOf(false) }
    var itemToDelete by remember { mutableStateOf<ConversionRecord?>(null) }

    LaunchedEffect(Unit) {
        val savedRecords = store.getString("conversion_records", "[]")
        records.clear()
        if (records.isEmpty()) {
            records.add(ConversionRecord("متر", "كيلومتر", 1000.0, 1.0, System.currentTimeMillis()))
            records.add(ConversionRecord("كيلوغرام", "باوند", 1.0, 2.20462, System.currentTimeMillis() - 86400000))
            records.add(ConversionRecord("سلسيوس", "فهرنهايت", 0.0, 32.0, System.currentTimeMillis() - 172800000))
        }
    }

    AppScreen(
        title = "المفضلة",
        onBack = onBack,
        scroll = true,
        actions = {
            if (records.isNotEmpty()) {
                IconButton(onClick = { /* Share all */ }) {
                    Icon(Icons.Outlined.Share, contentDescription = "مشاركة الكل")
                }
            }
        }
    ) {
        if (records.isEmpty()) {
            EmptyState(text = "لا توجد تحويلات محفوظة")
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(records) { record ->
                    ConversionCard(
                        record = record,
                        onDelete = {
                            itemToDelete = record
                            showDeleteDialog = true
                        }
                    )
                }
            }
        }

        if (showDeleteDialog && itemToDelete != null) {
            ConfirmDialog(
                title = "حذف التحويل",
                confirm = "حذف",
                cancel = "إلغاء",
                onConfirm = {
                    val index = records.indexOf(itemToDelete)
                    if (index != -1) {
                        records.removeAt(index)
                        store.putString("conversion_records", records.toString())
                    }
                    showDeleteDialog = false
                    itemToDelete = null
                },
                onDismiss = {
                    showDeleteDialog = false
                    itemToDelete = null
                }
            )
        }
    }
}

@Composable
fun ConversionCard(record: ConversionRecord, onDelete: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "${record.inputValue} ${record.fromUnit} → ${record.result} ${record.toUnit}",
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = formatTimestamp(record.timestamp),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            IconButton(onClick = onDelete) {
                Icon(Icons.Outlined.Delete, contentDescription = "حذف")
            }
        }
    }
}

fun formatTimestamp(timestamp: Long): String {
    val dateFormat = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale("ar"))
    return dateFormat.format(Date(timestamp))
}
