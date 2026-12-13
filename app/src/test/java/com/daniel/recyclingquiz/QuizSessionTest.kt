package com.daniel.recyclingquiz

import com.daniel.recyclingquiz.domain.QuizSession
import com.daniel.recyclingquiz.domain.QuizTopic
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class QuizSessionTest {

    private fun createSession(): QuizSession {
        return QuizSession(QuizTopic.toQuestionList())
    }

    @Test
    fun initialState_startsAtQuestionZeroWithZeroScore() {
        val session = createSession()
        assertEquals(0, session.currentIndex)
        assertEquals(0, session.score)
        assertNull(session.selectedOptionIndex)
        assertFalse(session.isSubmitted)
        assertEquals("Submit Answer", session.getActionButtonText())
    }

    @Test
    fun submitAnswer_correctOptionIncrementsScoreOnce() {
        val session = createSession()
        val correctIndex = session.currentQuestion().correctAnswerIndex

        session.selectOption(correctIndex)
        val firstResult = session.submitAnswer()
        val secondResult = session.submitAnswer()

        assertTrue(firstResult)
        assertFalse(secondResult)
        assertEquals(1, session.score)
        assertTrue(session.isSubmitted)
        assertEquals("Next Question", session.getActionButtonText())
    }

    @Test
    fun submitAnswer_wrongOptionDoesNotIncreaseScore() {
        val session = createSession()
        val wrongIndex = (session.currentQuestion().correctAnswerIndex + 1) % 3

        session.selectOption(wrongIndex)
        val result = session.submitAnswer()

        assertFalse(result)
        assertEquals(0, session.score)
        assertTrue(session.isSubmitted)
    }

    @Test
    fun selectOption_ignoredAfterSubmitAndForInvalidIndex() {
        val session = createSession()
        session.selectOption(-1)
        session.selectOption(99)
        assertNull(session.selectedOptionIndex)

        session.selectOption(0)
        session.submitAnswer()
        session.selectOption(2)
        assertEquals(0, session.selectedOptionIndex)
    }

    @Test
    fun nextQuestion_updatesButtonLabelsAndStopsAtEnd() {
        val session = createSession()

        repeat(3) { session.nextQuestion() }
        session.selectOption(0)
        session.submitAnswer()
        assertEquals("Next Topic", session.getActionButtonText())

        repeat(12) { assertTrue(session.nextQuestion()) }
        session.selectOption(0)
        session.submitAnswer()
        assertEquals("See Results", session.getActionButtonText())
        assertFalse(session.nextQuestion())
    }

    @Test
    fun reset_restoresInitialState() {
        val session = createSession()
        session.selectOption(session.currentQuestion().correctAnswerIndex)
        session.submitAnswer()
        session.nextQuestion()

        session.reset()

        assertEquals(0, session.currentIndex)
        assertEquals(0, session.score)
        assertNull(session.selectedOptionIndex)
        assertFalse(session.isSubmitted)
    }
}