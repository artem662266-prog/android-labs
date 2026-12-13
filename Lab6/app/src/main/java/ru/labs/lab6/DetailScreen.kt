package ru.labs.lab6

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import coil.compose.AsyncImage
import com.google.gson.Gson

@Composable
fun DetailScreen(model: DetailViewModel, back: () -> Unit, favorites: () -> Unit) {
    val state by model.state.collectAsStateWithLifecycle()
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(bottom = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            TextButton(onClick = back) { Text("Назад") }
            TextButton(onClick = favorites) { Text("Избранное") }
        }
        val row = (state as? ScreenState.Content)?.data
        val sprite = row?.spriteUrl ?: model.preview
        Column(Modifier.fillMaxWidth().background(Color(0xFFE2E5FF), RoundedCornerShape(24.dp))
            .padding(14.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            if (sprite != null) AsyncImage(sprite, model.key, Modifier.size(144.dp))
            Text(model.key.replaceFirstChar { it.uppercase() }, fontSize = 26.sp, fontWeight = FontWeight.Bold)
            if (row != null) Text(row.types, color = MaterialTheme.colorScheme.primary)
        }
        when (val result = state) {
            ScreenState.Loading -> LinearProgressIndicator(Modifier.fillMaxWidth())
            is ScreenState.Error -> Failure(result.message, model::reload)
            is ScreenState.Content -> {
                val p = result.data
                val favorite by remember(p.id) { model.favorite(p.id) }.collectAsStateWithLifecycle(false)
                Button(onClick = { model.toggle(p) }, modifier = Modifier.fillMaxWidth()) {
                    Text(if (favorite) "Убрать из избранного" else "В избранное")
                }
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                    Text("Рост  ${p.height / 10.0} м")
                    Text("Вес  ${p.weight / 10.0} кг")
                }
                val stats = remember(p.statsJson) { Gson().fromJson(p.statsJson, Array<Stat>::class.java) }
                Surface(shape = RoundedCornerShape(20.dp)) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("Характеристики", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        stats.forEach { stat ->
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(stat.stat.name, Modifier.weight(1f), fontSize = 14.sp)
                                LinearProgressIndicator(progress = { (stat.value / 255f).coerceIn(0f, 1f) },
                                    modifier = Modifier.weight(1f).padding(end = 10.dp))
                                Text(stat.value.toString(), fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }
    }
}
