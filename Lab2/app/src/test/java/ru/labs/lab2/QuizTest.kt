package ru.labs.lab2

import org.junit.Assert.*
import org.junit.Test

class QuizTest {
    @Test fun allAnswerCombinations() {
        assertEquals(3, questions.size)
        for (mask in 0..7) {
            var quiz = QuizState()
            questions.forEachIndexed { index, question ->
                assertEquals(2, question.options.size)
                assertEquals(index, quiz.position)
                assertEquals(-1, quiz.choice)
                assertEquals(quiz, quiz.next())
                val correct = mask and (1 shl index) != 0
                val choice = if (correct) question.correct else 1 - question.correct
                quiz = quiz.answer(choice)
                assertEquals(choice, quiz.choice)
                assertEquals(quiz, quiz.answer(1 - choice))
                assertEquals(quiz, quiz.answer(choice))
                quiz = quiz.next()
            }
            assertTrue(quiz.finished)
            assertEquals(Integer.bitCount(mask), quiz.score)
            assertEquals(quiz, quiz.next())
            assertEquals(quiz, quiz.answer(0))
        }
    }
}
