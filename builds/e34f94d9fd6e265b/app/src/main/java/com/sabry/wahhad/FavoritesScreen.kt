package com.sabry.wahhad

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.List
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavoritesScreen(onBack: () -> Unit) {
    val store = rememberStore("favorites_store")
    var conversions by remember { mutableStateOf<List<ConversionRecord>>(emptyList()) }
    var showDeleteDialog by remember { mutableStateOf(false) }
    var itemToDelete by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(Unit) {
        conversions = getSavedConversions()
    }

    AppScreen(
        title = "التحويلات المحفوظة",
        onBack = onBack,
        scroll = true,
        actions = {
            IconButton(onClick = { conversions = getSavedConversions() }) {
                Icon(Icons.Outlined.Refresh, contentDescription = "تحديث")
            }
        }
    ) {
        if (conversions.isEmpty()) {
            EmptyState(text = "لا توجد تحويلات محفوظة بعد")
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(conversions) { record ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = MaterialTheme.shapes.medium,
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = record.fromName,
                                        style = MaterialTheme.typography.titleMedium,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    Text(
                                        text = "→ ${record.toName}",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    Text(
                                        text = "النتيجة: ${record.result}",
                                        style = MaterialTheme.typography.bodyLarge,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.padding(top = 4.dp)
                                    )
                                    Text(
                                        text = "التاريخ: ${record.timestamp}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.padding(top = 2.dp)
                                    )
                                }
                                IconButton(
                                    onClick = {
                                        itemToDelete = record.id
                                        showDeleteDialog = true
                                    },
                                    modifier = Modifier.size(40.dp)
                                ) {
                                    Icon(Icons.Outlined.Delete, contentDescription = "حذف", tint = MaterialTheme.colorScheme.error)
                                }
                            }
                        }
                    }
                }
            }
        }

        if (showDeleteDialog && itemToDelete != null) {
            ConfirmDialog(
                title = "تأكيد الحذف",
                confirm = "حذف",
                cancel = "إلغاء",
                onConfirm = {
                    itemToDelete?.let { id ->
                        deleteConversion(id)
                        conversions = getSavedConversions()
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
