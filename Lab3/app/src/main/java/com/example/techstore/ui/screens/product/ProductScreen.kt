package com.example.techstore.ui.screens.product

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import com.example.techstore.model.Product
import com.example.techstore.ui.components.ProductArt
import com.example.techstore.ui.components.rubles

@Composable
fun ProductScreen(
    product: Product?,
    quantity: Int,
    total: Long,
    isFavorite: Boolean,
    onPlus: () -> Unit,
    onMinus: () -> Unit,
    onFavorite: () -> Unit,
    onBack: () -> Unit
) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)) {
        TextButton(onClick = onBack) { Text("Назад") }
        if (product == null) {
            Text("Товар не найден", fontSize = 24.sp, fontWeight = FontWeight.Bold)
            return@Column
        }
        ProductArt(product.id, Modifier.size(152.dp).align(Alignment.CenterHorizontally))
        Text(product.name, fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Text(product.description, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(rubles(product.price) + " за шт.", fontWeight = FontWeight.SemiBold)
        Surface(shape = RoundedCornerShape(22.dp)) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Количество", Modifier.weight(1f))
                    FilledTonalIconButton(onClick = onMinus, enabled = quantity > 1) {
                        Text("−", fontSize = 22.sp)
                    }
                    Text(quantity.toString(), Modifier.padding(horizontal = 10.dp), fontWeight = FontWeight.Bold)
                    FilledTonalIconButton(onClick = onPlus) { Text("+", fontSize = 22.sp) }
                }
                HorizontalDivider()
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Итого", Modifier.weight(1f))
                    Text(rubles(total), fontSize = 22.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
        Button(onClick = onFavorite, modifier = Modifier.fillMaxWidth().heightIn(min = 52.dp)) {
            Text(if (isFavorite) "В избранном" else "В избранное", fontSize = 16.sp)
        }
    }
}
