package ru.labs.lab5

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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.selection.SelectionContainer

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme(colorScheme = lightColorScheme(primary = Color(0xFF4353BD), surface = Color.White)) {
                Surface(Modifier.fillMaxSize(), color = Color(0xFFF3F4FC)) {
                    UserScreen(viewModel())
                }
            }
        }
    }
}

@Composable
fun UserScreen(model: UserViewModel) {
    val state by model.state.collectAsStateWithLifecycle()
    LazyColumn(Modifier.safeDrawingPadding(), contentPadding = PaddingValues(18.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Пользователи", Modifier.weight(1f), fontSize = 25.sp, fontWeight = FontWeight.Bold)
                if (state is UserState.Content) TextButton(onClick = model::load) { Text("Обновить") }
            }
        }
        when (val result = state) {
            UserState.Loading -> item {
                Box(Modifier.fillMaxWidth().padding(32.dp), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }
            is UserState.Error -> item {
                Text(result.message, Modifier.padding(vertical = 16.dp))
                Button(onClick = model::load) { Text("Повторить") }
            }
            is UserState.Content -> {
                if (result.users.isEmpty()) item { Text("Список пуст") }
                items(result.users, key = { it.id }) { UserCard(it) }
            }
        }
    }
}

@Composable
private fun UserCard(user: User) {
    val tint = listOf(Color(0xFF4353BD), Color(0xFF146E60), Color(0xFF963B66))[user.id % 3]
    Surface(shape = RoundedCornerShape(20.dp)) {
        Row(Modifier.fillMaxWidth().padding(16.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Box(Modifier.size(44.dp).background(tint.copy(alpha = 0.12f), CircleShape),
                contentAlignment = Alignment.Center) {
                val initials = user.name.split(" ").take(2).joinToString("") { it.take(1) }
                Text(initials, color = tint, fontWeight = FontWeight.Bold)
            }
            SelectionContainer {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(user.name, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    Text(user.email, color = MaterialTheme.colorScheme.primary, fontSize = 14.sp)
                    Text(user.phone, color = Color.DarkGray, fontSize = 14.sp)
                }
            }
        }
    }
}
