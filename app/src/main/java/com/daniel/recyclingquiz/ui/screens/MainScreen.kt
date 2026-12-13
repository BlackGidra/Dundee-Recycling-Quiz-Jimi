package com.daniel.recyclingquiz.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.daniel.recyclingquiz.viewmodel.QuizViewModel

enum class Screen { Home, Quiz, Results } //Quick enum class just to make easier to work with screens.

@Composable
fun MainScreen(viewModel: QuizViewModel) {
    val uiState by viewModel.uiState.collectAsState()
    //All screens logic
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .navigationBarsPadding()
    ) {
        when (uiState.currentScreen) {
            Screen.Home -> HomeScreen(
                onStartQuiz = { viewModel.startQuiz() }
            )
            Screen.Quiz -> QuizScreen(
                uiState = uiState,
                onOptionSelected = { index -> viewModel.selectOption(index) },
                onPrimaryActionClick = { viewModel.onPrimaryActionClick() }
            )
            Screen.Results -> QuizResultsScreen(
                score = uiState.score,
                onRetryQuiz = { viewModel.startQuiz() },
                onBackToHome = { viewModel.backToHome() }
            )
        }
        Spacer(modifier = Modifier.height(24.dp))
    }
    //Logic for "Back" button on the phone
    BackHandler(enabled = uiState.currentScreen != Screen.Home) {
        viewModel.backToHome()
    }
}

@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    MainScreen(viewModel = QuizViewModel())
}