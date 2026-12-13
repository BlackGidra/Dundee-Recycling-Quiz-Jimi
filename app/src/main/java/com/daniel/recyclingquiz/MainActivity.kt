package com.daniel.recyclingquiz

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.daniel.recyclingquiz.ui.screens.MainScreen
import com.daniel.recyclingquiz.ui.screens.SplashScreen
import com.daniel.recyclingquiz.ui.theme.RecyclingQuizTheme
import com.daniel.recyclingquiz.viewmodel.QuizViewModel

class MainActivity : ComponentActivity() {
    private val quizViewModel: QuizViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RecyclingQuizTheme {
                val uiState by quizViewModel.uiState.collectAsState()

                if (uiState.showSplash) {
                    SplashScreen(onFinished = { quizViewModel.finishSplash() })
                } else {
                    MainScreen(viewModel = quizViewModel)
                }
            }
        }
    }
}