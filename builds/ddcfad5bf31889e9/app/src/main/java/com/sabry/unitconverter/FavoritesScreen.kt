package com.sabry.unitconverter

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.StarBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.flow.collectLatest

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavoritesScreen(
    onBack: () -> Unit,
    onDelete: (String) -> Unit,
    viewModel: ConverterViewModel = viewModel()
) {
    var favorites by remember { mutableStateOf(listOf<FavoriteConversion>()) }
    
    LaunchedEffect(Unit) {
        viewModel.favorites.collect { list ->
            favorites = list
        }
    }

    AppScreen(
        title = "المفضلة",
        onBack = onBack,
        scroll = true,
        actions = {
            if (favorites.isNotEmpty()) {
                Text(
                    text = "$favorites تحويل",
                    style = MaterialTheme.typography.labelMedium,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }
        },
        content = {
            if (favorites.isEmpty()) {
                EmptyState(text = "لا توجد تحويلات في المفضلة")
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(favorites) { fav ->
                        FavoriteItemCard(
                            fav = fav,
                            onDelete = { onDelete(fav.id) }
                        )
                    }
                }
            }
        }
    )
}

@Composable
fun FavoriteItemCard(
    fav: FavoriteConversion,
    onDelete: () -> Unit
) {
    var showDelete by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Star,
                        contentDescription = "مفضل",
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Column {
                        Text(
                            text = fav.from,
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = "→ ${fav.to}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                
                IconButton(
                    onClick = { showDelete = true },
                    contentDescription = "حذف"
                ) {
                    Icon(
                        imageVector = Icons.Filled.Delete,
                        contentDescription = "حذف",
                        tint = MaterialTheme.colorScheme.error
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Text(
                text = "النتيجة: ${String.format("%.4f", fav.result)}",
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
            )
        }
    }

    if (showDelete) {
        ConfirmDialog(
            title = "حذف التحويل",
            confirm = "حذف",
            cancel = "إلغاء",
            onConfirm = {
                onDelete()
                showDelete = false
            },
            onDismiss = { showDelete = false }
        )
    }
}
