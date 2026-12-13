package com.example.techstore.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.Canvas
import androidx.compose.ui.geometry.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import com.example.techstore.model.Product
import java.util.Locale

fun rubles(value: Number) = String.format(Locale.US, "%,d ₽", value.toLong()).replace(',', ' ')

@Composable
fun ProductCard(product: Product, onClick: () -> Unit) {
    Card(onClick = onClick, modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)) {
            ProductArt(product.id, Modifier.size(82.dp))
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(product.name, fontSize = 19.sp, fontWeight = FontWeight.Bold)
                Text(product.description, style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text(rubles(product.price), color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold, fontSize = 18.sp)
            }
        }
    }
}

@Composable
fun ProductArt(id: Int, modifier: Modifier) {
    val accent = when (id) {
        1 -> Color(0xFF687DF9)
        2 -> Color(0xFF059887)
        else -> Color(0xFFE97938)
    }
    val dark = Color(0xFF19233E)
    Canvas(modifier) {
        val u = size.minDimension / 100
        fun rect(x: Int, y: Int, w: Int, h: Int, radius: Int, color: Color) {
            drawRoundRect(color, Offset(x*u, y*u), Size(w*u, h*u), CornerRadius(radius*u))
        }
        rect(0, 0, 100, 100, 22, accent.copy(alpha = 0.14f))
        when (id) {
            1 -> {
                rect(18, 24, 64, 46, 5, dark)
                rect(22, 28, 56, 38, 2, accent)
                drawCircle(Color.White.copy(alpha = .4f), 12*u, Offset(60*u, 46*u))
                rect(10, 71, 80, 6, 3, dark)
            }
            2 -> {
                rect(29, 12, 42, 76, 8, dark)
                rect(32, 15, 36, 70, 6, accent)
                drawCircle(Color.White.copy(alpha = .35f), 16*u, Offset(50*u, 57*u))
                rect(43, 16, 14, 4, 2, dark)
                rect(43, 80, 14, 2, 1, Color.White)
            }
            else -> {
                drawArc(dark, 180f, 180f, false, Offset(20*u, 20*u), Size(60*u, 70*u),
                    style = Stroke(7*u))
                for (x in listOf(14, 64)) {
                    rect(x, 49, 22, 32, 9, dark)
                    rect(if (x == 14) 25 else 64, 48, 11, 34, 5, accent)
                }
            }
        }
    }
}
