package com.daniel.recyclingquiz.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview


enum class Screen { Home, Quiz, Results}
@Composable
fun MainScreen() {
    var currentScreen by remember { mutableStateOf(Screen.Home)}
    //keep lastScore here to send it to resultScreen
    var lastScore by remember { mutableStateOf(0)}

    Column(modifier = Modifier.fillMaxSize()) {
        when (currentScreen) {
            Screen.Home -> HomeScreen(
                onStartQuiz = { currentScreen = Screen.Quiz }
            )
            Screen.Quiz -> QuizScreen(
                onQuizFinished = { score ->
                    lastScore = score
                    currentScreen = Screen.Results
                }
            )
            Screen.Results -> QuizResultsScreen(
                score = lastScore,
                onRetryQuiz = { currentScreen = Screen.Quiz },
                onBackToHome = { currentScreen = Screen.Home }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    MainScreen()
}
