package ru.labs.lab2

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
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.text.style.TextAlign

private val blue = Color(0xFF245DE6)
private val ink = Color(0xFF14213D)
private val green = Color(0xFF087451)
private val red = Color(0xFFB32A40)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { MaterialTheme { QuizScreen() } }
    }
}

@Composable
fun QuizScreen() {
    var quiz by rememberSaveable { mutableStateOf(QuizState()) }
    val (position, choice, score) = quiz


    Column(
        Modifier.fillMaxSize().background(Color(0xFFF2F6FC)).safeDrawingPadding()
            .verticalScroll(rememberScrollState()).padding(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Card(
            Modifier.widthIn(max = 480.dp).fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White, contentColor = ink)
        ) {
            Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(20.dp)) {
                Text("ANDROID   /   МИНИ-ВИКТОРИНА", color = blue, fontSize = 12.sp,
                    fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    questions.indices.forEach { index ->
                        Box(Modifier.weight(1f).height(5.dp).background(
                            if (index <= position) blue else Color(0xFFE6ECFA), RoundedCornerShape(4.dp)))
                    }
                }
                if (quiz.finished) {
                    Text("Ваш результат", fontSize = 22.sp, fontWeight = FontWeight.Bold)
                    Text("$score из ${questions.size}", color = blue, fontSize = 36.sp, fontWeight = FontWeight.Bold)
                    QuizButton("Пройти заново") {
                        quiz = QuizState()
                    }
                } else {
                    val question = questions[position]
                    val answered = choice != -1
                    Text("Вопрос ${position + 1} из ${questions.size}", color = Color(0xFF50617D))
                    Text(question.title, fontSize = 22.sp, lineHeight = 29.sp, fontWeight = FontWeight.Bold)
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        question.options.forEachIndexed { index, label ->
                            val tint = when {
                                index == question.correct -> green
                                index == choice -> red
                                else -> Color(0xFF56627A)
                            }
                            Button(
                                modifier = Modifier.weight(1f).heightIn(min = 52.dp),
                                enabled = !answered,
                                onClick = {
                                    quiz = quiz.answer(index)
                                },
                                shape = RoundedCornerShape(14.dp),
                                contentPadding = PaddingValues(8.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color(0xFFEAF0FF), contentColor = blue,
                                    disabledContainerColor = tint.copy(alpha = 0.12f),
                                    disabledContentColor = tint
                                )
                            ) { Text(label, fontSize = 16.sp, textAlign = TextAlign.Center) }
                        }
                    }
                    if (answered) {
                        val right = choice == question.correct
                        val color = if (right) green else red
                        Column(Modifier.fillMaxWidth().background(color.copy(alpha = 0.08f),
                            RoundedCornerShape(14.dp)).padding(16.dp)) {
                            Text(if (right) "Правильно!" else "Верный ответ — ${question.options[question.correct]}",
                                color = color, fontWeight = FontWeight.Bold)
                            Text("Ваш счёт: $score", Modifier.padding(top = 4.dp))
                        }
                        QuizButton(if (position == questions.lastIndex) "Показать результат" else "Следующий вопрос") {
                            quiz = quiz.next()
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun QuizButton(label: String, onClick: () -> Unit) {
    Button(onClick, Modifier.fillMaxWidth().heightIn(min = 52.dp),
        shape = RoundedCornerShape(14.dp), colors = ButtonDefaults.buttonColors(containerColor = blue)) {
        Text(label, fontSize = 16.sp)
    }
}
