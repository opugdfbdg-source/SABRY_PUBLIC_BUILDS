package com.sabry.unitconverter

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavoritesScreen(
    onBack: () -> Unit,
    viewModel: FavoritesViewModel = viewModel()
) {
    val favorites by viewModel.favorites.collectAsState()

    AppScreen(
        title = "المفضلة",
        onBack = onBack,
        scroll = true,
        actions = {
            IconButton(onClick = { viewModel.clearAll() }) {
                Icon(Icons.Default.Delete, contentDescription = "مسح الكل")
            }
        }
    ) {
        if (favorites.isEmpty()) {
            EmptyState(text = "لا توجد تحويلات في المفضلة")
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(favorites) { item ->
                    FavoriteCard(
                        item = item,
                        onRemove = { viewModel.remove(item.id) }
                    )
                }
            }
        }
    }
}

@Composable
private fun FavoriteCard(
    item: FavoriteItem,
    onRemove: () -> Unit
) {
    var showDelete by remember { mutableStateOf(false) }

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
                Column {
                    Text(
                        text = "${item.fromValue} ${item.fromUnit}",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = "${item.toValue} ${item.toUnit}",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                IconButton(onClick = { showDelete = true }) {
                    Icon(Icons.Default.Delete, contentDescription = "حذف")
                }
            }
            if (showDelete) {
                ConfirmDialog(
                    title = "حذف التحويل",
                    confirm = "حذف",
                    cancel = "إلغاء",
                    onConfirm = {
                        onRemove()
                        showDelete = false
                    },
                    onDismiss = { showDelete = false }
                )
            }
        }
    }
}
