package com.example.techstore.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import com.example.techstore.data.ProductCatalog
import com.example.techstore.ui.components.ProductCard

@Composable
fun HomeScreen(onSelect: (Int) -> Unit, onFavorites: () -> Unit) {
    LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(18.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)) {
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Каталог электроники", Modifier.weight(1f),
                    fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                FilledTonalButton(onClick = onFavorites) { Text("Избранное") }
            }
        }
        item { Text("Каталог товаров", fontSize = 28.sp, fontWeight = FontWeight.Bold) }
        items(ProductCatalog.products, key = { it.id }) { product ->
            ProductCard(product) { onSelect(product.id) }
        }
    }
}
