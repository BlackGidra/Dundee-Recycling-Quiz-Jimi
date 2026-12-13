package com.daniel.recyclingquiz

import com.daniel.recyclingquiz.domain.QuizQuestion
import com.daniel.recyclingquiz.domain.QuizTopic
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class QuizQuestionTest {

    private val sampleQuestion = QuizQuestion(
        id = 1,
        topicTitle = "Topic 1 of 4: Plastic & Metal",
        questionNumber = 2,
        tip = "Rinse bottles before recycling.",
        questionText = "Where should a rinsed plastic milk bottle go?",
        options = listOf("A. Blue bin", "B. Burgundy bin", "C. Grey general bin"),
        correctAnswerIndex = 1,
        explanation = "Plastic bottles go in the Burgundy bin."
    )

    @Test
    fun isCorrect_returnsTrueForCorrectIndex() {
        assertTrue(sampleQuestion.isCorrect(1))
    }

    @Test
    fun isCorrect_returnsFalseForWrongOrOutOfBoundsIndex() {
        assertFalse(sampleQuestion.isCorrect(0))
        assertFalse(sampleQuestion.isCorrect(2))
        assertFalse(sampleQuestion.isCorrect(-1))
    }

    @Test
    fun getTopicProgress_calculatesQuarterSteps() {
        assertEquals(0.25f, sampleQuestion.copy(questionNumber = 1).getTopicProgress(), 0.001f)
        assertEquals(0.50f, sampleQuestion.copy(questionNumber = 2).getTopicProgress(), 0.001f)
        assertEquals(0.75f, sampleQuestion.copy(questionNumber = 3).getTopicProgress(), 0.001f)
        assertEquals(1.00f, sampleQuestion.copy(questionNumber = 4).getTopicProgress(), 0.001f)
    }

    @Test
    fun quizTopicToQuestionList_contains16ValidQuestions() {
        val questions = QuizTopic.toQuestionList()
        assertEquals(16, questions.size)
        questions.forEachIndexed { index, question ->
            assertEquals(index + 1, question.id)
            assertTrue(question.correctAnswerIndex in question.options.indices)
        }
    }
}