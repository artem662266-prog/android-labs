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
import androidx.compose.ui.platform.LocalContext
import coil.compose.AsyncImage
import coil.request.CachePolicy
import coil.request.ImageRequest

@Composable
fun FavoriteScreen(model: FavoriteViewModel, back: () -> Unit, open: (FavoriteEntity) -> Unit) {
    val state by model.state.collectAsStateWithLifecycle()
    TextButton(onClick = back) { Text("Назад") }
    Text("Избранное", fontSize = 26.sp, fontWeight = FontWeight.Bold)
    when (val result = state) {
        ScreenState.Loading -> CircularProgressIndicator()
        is ScreenState.Error -> Text(result.message)
        is ScreenState.Content -> LazyColumn(contentPadding = PaddingValues(vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)) {
            if (result.data.isEmpty()) item { Text("Здесь появятся отмеченные покемоны.") }
            items(result.data, key = { it.pokemonId }) { p ->
                Surface(onClick = { open(p) }, shape = RoundedCornerShape(18.dp)) {
                    Row(Modifier.fillMaxWidth().padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
                        val image = ImageRequest.Builder(LocalContext.current).data(p.spriteUrl)
                            .networkCachePolicy(CachePolicy.DISABLED).build()
                        AsyncImage(image, null, Modifier.size(64.dp))
                        Text(p.name.replaceFirstChar { it.uppercase() }, Modifier.weight(1f),
                            fontWeight = FontWeight.Bold)
                        TextButton(onClick = { model.remove(p.pokemonId) }) { Text("Удалить") }
                    }
                }
            }
        }
    }
}
