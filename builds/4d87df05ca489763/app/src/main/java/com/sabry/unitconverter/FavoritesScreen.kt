package com.sabry.unitconverter

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.sabry.unitconverter.ui.components.*
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavoritesScreen(
    onBack: () -> Unit,
    onDelete: (SavedConversion) -> Unit
) {
    AppScreen(
        title = AppStrings.favoriteTitle,
        onBack = onBack,
        actions = {
            IconButton(onClick = onBack) {
                Icon(Icons.Default.Home, contentDescription = "الرئيسية")
            }
        }
    ) {
        val viewModel: FavoritesViewModel = viewModel()
        val conversions by viewModel.conversions.collectAsState()

        if (conversions.isEmpty()) {
            EmptyState(text = AppStrings.emptyFavorites)
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(conversions) { conversion ->
                    InfoCard(
                        title = "${conversion.fromValue} ${conversion.unitType} -> ${conversion.toValue}",
                        value = SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()).format(Date(conversion.timestamp))
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End
                    ) {
                        SoftButton(
                            text = "حذف",
                            onClick = { onDelete(conversion) },
                            modifier = Modifier.padding(start = 8.dp)
                        )
                    }
                }
            }
        }
    }
}
