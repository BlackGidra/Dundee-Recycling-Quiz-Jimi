package com.daniel.recyclingquiz.viewmodel

import androidx.lifecycle.ViewModel
import com.daniel.recyclingquiz.domain.QuizQuestion
import com.daniel.recyclingquiz.domain.QuizSession
import com.daniel.recyclingquiz.domain.QuizTopic
import com.daniel.recyclingquiz.ui.screens.Screen
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class QuizUiState(
    val showSplash: Boolean = true,
    val currentScreen: Screen = Screen.Home,
    val currentQuestion: QuizQuestion,
    val score: Int = 0,
    val selectedOptionIndex: Int? = null,
    val isSubmitted: Boolean = false,
    val isSelectedCorrect: Boolean = false,
    val actionButtonText: String = "Submit Answer"
)

class QuizViewModel(
    private val session: QuizSession
) : ViewModel() {

    constructor() : this(QuizSession(QuizTopic.toQuestionList()))

    private val _uiState = MutableStateFlow(createUiState(showSplash = true, screen = Screen.Home))
    val uiState: StateFlow<QuizUiState> = _uiState.asStateFlow()

    fun finishSplash() {
        _uiState.value = _uiState.value.copy(showSplash = false)
    }

    fun startQuiz() {
        session.reset()
        _uiState.value = createUiState(showSplash = false, screen = Screen.Quiz)
    }

    fun backToHome() {
        _uiState.value = _uiState.value.copy(currentScreen = Screen.Home)
    }

    fun selectOption(index: Int) {
        session.selectOption(index)
        _uiState.value = createUiState(showSplash = false, screen = Screen.Quiz)
    }

    fun onPrimaryActionClick() {
        if (!session.isSubmitted) {
            session.submitAnswer()
            _uiState.value = createUiState(showSplash = false, screen = Screen.Quiz)
        } else if (session.nextQuestion()) {
            _uiState.value = createUiState(showSplash = false, screen = Screen.Quiz)
        } else {
            _uiState.value = createUiState(showSplash = false, screen = Screen.Results)
        }
    }

    private fun createUiState(showSplash: Boolean, screen: Screen): QuizUiState {
        return QuizUiState(
            showSplash = showSplash,
            currentScreen = screen,
            currentQuestion = session.currentQuestion(),
            score = session.score,
            selectedOptionIndex = session.selectedOptionIndex,
            isSubmitted = session.isSubmitted,
            isSelectedCorrect = session.isSelectedCorrect(),
            actionButtonText = session.getActionButtonText()
        )
    }
}