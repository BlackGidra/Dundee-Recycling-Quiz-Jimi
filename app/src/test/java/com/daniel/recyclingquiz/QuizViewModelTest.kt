package com.daniel.recyclingquiz

import com.daniel.recyclingquiz.domain.QuizQuestion
import com.daniel.recyclingquiz.domain.QuizSession
import com.daniel.recyclingquiz.ui.screens.Screen
import com.daniel.recyclingquiz.viewmodel.QuizViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class QuizViewModelTest {

    private val shortQuiz = listOf(
        QuizQuestion(1, "Topic 1", 1, "Tip 1", "Q1?", listOf("A", "B", "C"), 1, "Exp 1"),
        QuizQuestion(2, "Topic 2", 2, "Tip 2", "Q2?", listOf("A", "B", "C"), 0, "Exp 2")
    )

    @Test
    fun splashAndNavigationFlow_updatesUiStateCorrectly() {
        val viewModel = QuizViewModel(QuizSession(shortQuiz))

        assertTrue(viewModel.uiState.value.showSplash)
        viewModel.finishSplash()
        assertFalse(viewModel.uiState.value.showSplash)
        assertEquals(Screen.Home, viewModel.uiState.value.currentScreen)

        viewModel.startQuiz()
        assertEquals(Screen.Quiz, viewModel.uiState.value.currentScreen)
        assertEquals(0, viewModel.uiState.value.score)
    }

    @Test
    fun fullRoundAndRetry_calculatesScoreAndResetsOnRetry() {
        val viewModel = QuizViewModel(QuizSession(shortQuiz))
        viewModel.startQuiz()

        //Question 1
        viewModel.selectOption(1)
        viewModel.onPrimaryActionClick()
        assertTrue(viewModel.uiState.value.isSubmitted)
        assertTrue(viewModel.uiState.value.isSelectedCorrect)
        assertEquals(1, viewModel.uiState.value.score)

        viewModel.onPrimaryActionClick()
        assertEquals(2, viewModel.uiState.value.currentQuestion.id)
        assertFalse(viewModel.uiState.value.isSubmitted)

        //Question 2
        viewModel.selectOption(2)
        viewModel.onPrimaryActionClick()
        assertFalse(viewModel.uiState.value.isSelectedCorrect)
        assertEquals(1, viewModel.uiState.value.score)
        assertEquals("See Results", viewModel.uiState.value.actionButtonText)

        viewModel.onPrimaryActionClick()
        assertEquals(Screen.Results, viewModel.uiState.value.currentScreen)
        assertEquals(1, viewModel.uiState.value.score)

        // Retry Quiz
        viewModel.startQuiz()
        assertEquals(Screen.Quiz, viewModel.uiState.value.currentScreen)
        assertEquals(0, viewModel.uiState.value.score)
        assertEquals(1, viewModel.uiState.value.currentQuestion.id)

        // Back to Home
        viewModel.backToHome()
        assertEquals(Screen.Home, viewModel.uiState.value.currentScreen)
    }
}