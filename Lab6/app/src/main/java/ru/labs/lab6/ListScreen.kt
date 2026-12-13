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
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction

@Composable
fun ListScreen(model: ListViewModel, open: (String) -> Unit, favorites: () -> Unit) {
    val state by model.state.collectAsStateWithLifecycle()
    val offset by model.offset.collectAsStateWithLifecycle()
    val search by model.search.collectAsStateWithLifecycle()
    var input by rememberSaveable { mutableStateOf(search) }
    val focus = LocalFocusManager.current
    fun submit() {
        focus.clearFocus()
        model.load(offset, input)
    }
    Column(Modifier.fillMaxSize()) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Покедекс", Modifier.weight(1f), fontSize = 26.sp, fontWeight = FontWeight.Bold)
            TextButton(onClick = favorites) { Text("Избранное") }
        }
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(input, { input = it }, Modifier.weight(1f), singleLine = true,
                label = { Text("Имя покемона") }, shape = RoundedCornerShape(16.dp),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                keyboardActions = KeyboardActions(onSearch = { submit() }))
            Button(onClick = ::submit) { Text("Найти") }
        }
        if (search.isNotEmpty()) TextButton(onClick = {
            input = ""
            model.load(offset)
        }) { Text("Все покемоны") }
        val result = state
        Box(Modifier.weight(1f).fillMaxWidth()) {
            when (result) {
                ScreenState.Loading -> CircularProgressIndicator(Modifier.align(Alignment.Center))
                is ScreenState.Error -> Failure(result.message, model::reload)
                is ScreenState.Content -> key(offset, search) {
                    LazyColumn(state = rememberLazyListState(), contentPadding = PaddingValues(vertical = 12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        if (result.data.isEmpty()) item { Text("Больше покемонов нет") }
                        items(result.data, key = { it.name }) { row ->
                            val id = row.url.trimEnd('/').substringAfterLast('/')
                            Surface(onClick = { open(row.name) }, shape = RoundedCornerShape(18.dp)) {
                                Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Text("#" + id.padStart(3, '0'), Modifier.width(64.dp),
                                        color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                                    Text(row.name.replaceFirstChar { it.uppercase() }, Modifier.weight(1f),
                                        fontWeight = FontWeight.Medium)
                                    Text("›", fontSize = 22.sp)
                                }
                            }
                        }
                    }
                }
            }
        }
        if (search.isEmpty()) Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween) {
            OutlinedButton(onClick = { model.load(offset - PAGE_SIZE) }, enabled = offset > 0) { Text("Назад") }
            Text("Стр. ${offset / PAGE_SIZE + 1}")
            Button(onClick = { model.load(offset + PAGE_SIZE) },
                enabled = result is ScreenState.Content && result.data.size == PAGE_SIZE) { Text("Далее") }
        }
    }
}

@Composable
fun Failure(message: String, retry: () -> Unit) {
    Column(Modifier.fillMaxWidth().padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Text(message)
        Button(onClick = retry, modifier = Modifier.padding(top = 12.dp)) { Text("Повторить") }
    }
}
