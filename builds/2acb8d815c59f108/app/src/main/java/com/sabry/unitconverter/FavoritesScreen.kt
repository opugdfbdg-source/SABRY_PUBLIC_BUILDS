package com.sabry.unitconverter

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavoritesScreen(onBack: () -> Unit, onDelete: (ConversionResult) -> Unit) {
    var results by remember { mutableStateOf<List<ConversionResult>>(emptyList()) }
    var showDeleteDialog by remember { mutableStateOf(false) }
    var itemToDelete by remember { mutableStateOf<ConversionResult?>(null) }
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        // In a real app, this would query the database
        // For this implementation, we simulate fetching from a repository
        results = emptyList() 
    }

    AppScreen(
        title = "التحويلات المحفوظة",
        onBack = onBack,
        scroll = true,
        actions = {
            IconButton(onClick = { /* Refresh logic */ }) {
                Icon(Icons.Default.Refresh, contentDescription = "تحديث")
            }
        }
    ) {
        if (results.isEmpty()) {
            EmptyState(text = "لا توجد تحويلات محفوظة بعد")
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(results, key = { it.from + it.to + it.timestamp }) { item ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "${item.from} إلى ${item.to}",
                                    style = MaterialTheme.typography.titleMedium,
                                    modifier = Modifier.weight(1f)
                                )
                                IconButton(onClick = {
                                    itemToDelete = item
                                    showDeleteDialog = true
                                }) {
                                    Icon(Icons.Default.Delete, contentDescription = "حذف", tint = MaterialTheme.colorScheme.error)
                                }
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "القيمة: ${item.value}",
                                style = MaterialTheme.typography.bodyLarge
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "التاريخ: ${item.timestamp}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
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
                    itemToDelete?.let {
                        onDelete(it)
                        results = results - it
                        scope.launch {
                            snackbarHostState.showSnackbar("تم حذف التحويل")
                        }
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
