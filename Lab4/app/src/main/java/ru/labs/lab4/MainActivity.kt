package ru.labs.lab4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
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
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.platform.LocalFocusManager
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme(colorScheme = lightColorScheme(primary = Color(0xFF126955), surface = Color.White)) {
                Surface(Modifier.fillMaxSize(), color = Color(0xFFF0F6F3)) {
                    TaskScreen(viewModel())
                }
            }
        }
    }
}

@Composable
private fun TaskScreen(model: TaskViewModel) {
    val tasks by model.tasks.collectAsStateWithLifecycle(emptyList())
    var title by rememberSaveable { mutableStateOf("") }
    val focus = LocalFocusManager.current
    val date = remember { SimpleDateFormat("d MMM, HH:mm", Locale.forLanguageTag("ru")) }
    val done = tasks.count { it.isDone }
    fun submit() {
        if (title.isBlank()) return
        model.add(title)
        title = ""
        focus.clearFocus()
    }

    LazyColumn(Modifier.safeDrawingPadding().imePadding(), contentPadding = PaddingValues(18.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            Column(Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.primary,
                RoundedCornerShape(24.dp)).padding(20.dp)) {
                Text("Мои задачи", fontSize = 28.sp, color = Color.White, fontWeight = FontWeight.Bold)
                Text("Выполнено $done из ${tasks.size}", Modifier.padding(vertical = 12.dp), color = Color.White)
                LinearProgressIndicator(progress = { done.toFloat() / tasks.size.coerceAtLeast(1) },
                    modifier = Modifier.fillMaxWidth(), color = Color(0xFFACF7C1),
                    trackColor = Color.White.copy(alpha = 0.2f))
            }
        }
        item {
            OutlinedTextField(title, { title = it }, Modifier.fillMaxWidth(),
                label = { Text("Новая задача") }, singleLine = true,
                shape = RoundedCornerShape(16.dp),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                keyboardActions = KeyboardActions(onDone = { submit() }))
            Button(onClick = ::submit, enabled = title.isNotBlank(),
                modifier = Modifier.fillMaxWidth().padding(top = 12.dp)) { Text("Добавить") }
        }
        if (tasks.isEmpty()) item {
            Text("Задач пока нет", Modifier.padding(12.dp), color = Color.DarkGray)
        }
        items(tasks, key = { it.id }) { task ->
            Surface(shape = RoundedCornerShape(18.dp)) {
                Row(Modifier.fillMaxWidth().padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(task.isDone, { model.setDone(task, it) })
                    Column(Modifier.weight(1f)) {
                        Text(task.title, fontWeight = FontWeight.Medium,
                            textDecoration = if (task.isDone) TextDecoration.LineThrough else null)
                        Text(date.format(Date(task.createdAt)), fontSize = 12.sp, color = Color.DarkGray)
                    }
                    TextButton(onClick = { model.delete(task) }) { Text("Удалить", color = Color(0xFFAD3441)) }
                }
            }
        }
    }
}
