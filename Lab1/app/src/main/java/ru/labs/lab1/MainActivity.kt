package ru.labs.lab1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val ink = Color(0xFF14213D)
private val muted = Color(0xFF53627A)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { OrderScreen() }
    }
}

@Composable
fun OrderScreen() {
    Column(
        Modifier.fillMaxSize().background(Color(0xFFF2F6FC)).safeDrawingPadding()
            .verticalScroll(rememberScrollState()).padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Card(
            modifier = Modifier.widthIn(max = 480.dp).fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White, contentColor = ink),
            elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
        ) {
            Column(Modifier.padding(20.dp)) {
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Text("Заказ #12345", Modifier.weight(1f), fontSize = 19.sp, fontWeight = FontWeight.Bold)
                    Box(Modifier.background(Color(0xFFD8F6E6), RoundedCornerShape(10.dp))
                        .padding(horizontal = 10.dp, vertical = 6.dp)) {
                        Text("Доставлен", color = Color(0xFF096342), fontSize = 13.sp)
                    }
                }
                ProductRow("MacBook Air", "1 × 129 990 ₽", "129 990 ₽")
                ProductRow("iPhone 17", "2 × 89 990 ₽", "179 980 ₽")
                OrderDivider()
                Row(Modifier.fillMaxWidth().padding(top = 20.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text("Итого", Modifier.weight(1f), fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    Text("309 970 ₽", fontSize = 22.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
private fun ProductRow(name: String, details: String, amount: String) {
    OrderDivider()
    Row(Modifier.fillMaxWidth().padding(top = 18.dp)) {
        Column(Modifier.weight(1f).padding(end = 8.dp)) {
            Text(name, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
            Text(details, Modifier.padding(top = 5.dp), color = muted, fontSize = 14.sp)
        }
        Text(amount, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
private fun OrderDivider() {
    Box(Modifier.padding(top = 18.dp).fillMaxWidth().height(1.dp).background(Color(0xFFE5EAF2)))
}
