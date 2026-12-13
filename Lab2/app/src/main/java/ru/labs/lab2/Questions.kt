package ru.labs.lab2

data class Question(val title: String, val options: List<String>, val correct: Int)

val questions = listOf(
    Question("На каком языке написана эта викторина?", listOf("Kotlin", "Python"), 0),
    Question("Какой компонент Compose размещает элементы по горизонтали?", listOf("Column", "Row"), 1),
    Question("Какой файл можно установить на Android?", listOf("APK", "EXE"), 0)
)

data class QuizState(
    val position: Int = 0,
    val choice: Int = -1,
    val score: Int = 0
) : java.io.Serializable {
    val finished get() = position == questions.size

    fun answer(index: Int): QuizState {
        if (finished || choice != -1) return this
        val question = questions[position]
        if (index !in question.options.indices) return this
        return copy(choice = index, score = if (index == question.correct) score + 1 else score)
    }

    fun next(): QuizState {
        if (finished || choice == -1) return this
        return copy(position = position + 1, choice = -1)
    }
}
