package com.sabry.unitconverter

import androidx.compose.ui.text.font.FontWeight
import androidx.lifecycle.viewmodel.compose.viewModel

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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavoritesScreen(viewModel: MainViewModel, onBack: () -> Unit) {
    val favorites by remember { viewModel.getFavorites() }
    
    AppScreen(
        title = "المفضلة",
        onBack = onBack,
        scroll = true,
        actions = {
            if (favorites.isNotEmpty()) {
                IconButton(onClick = { /* Share all */ }) {
                    Icon(Icons.Outlined.Share, contentDescription = "مشاركة الكل")
                }
            }
        },
        bottomBar = {
            if (favorites.isNotEmpty()) {
                Text(
                    text = "${favorites.size} تحويل محفوظ",
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    ) {
        if (favorites.isEmpty()) {
            EmptyState(text = "لا توجد تحويلات في المفضلة بعد")
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(favorites, key = { it.timestamp }) { conversion ->
                    ConversionItem(
                        conversion = conversion,
                        onDelete = { viewModel.saveToFavorites(conversion.copy(timestamp = System.currentTimeMillis() - 1000)) },
                        onShare = { /* Share single */ }
                    )
                }
            }
        }
    }
}

@Composable
private fun ConversionItem(
    conversion: Conversion,
    onDelete: () -> Unit,
    onShare: () -> Unit
) {
    var showDeleteDialog by remember { mutableStateOf(false) }
    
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
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "${conversion.fromUnit.name} → ${conversion.toUnit.name}",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "القيمة: ${conversion.value}",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Text(
                        text = "النتيجة: ${conversion.result}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = formatDate(conversion.timestamp),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                
                Row {
                    IconButton(onClick = onShare) {
                        Icon(Icons.Outlined.Share, contentDescription = "مشاركة")
                    }
                    IconButton(onClick = { showDeleteDialog = true }) {
                        Icon(Icons.Outlined.Delete, contentDescription = "حذف")
                    }
                }
            }
        }
    }
    
    if (showDeleteDialog) {
        ConfirmDialog(
            title = "حذف التحويل",
            confirm = "حذف",
            cancel = "إلغاء",
            onConfirm = {
                showDeleteDialog = false
                onDelete()
            },
            onDismiss = { showDeleteDialog = false }
        )
    }
}

private fun formatDate(timestamp: Long): String {
    val dateFormat = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale("ar"))
    return dateFormat.format(Date(timestamp))
}
