package com.daniel.recyclingquiz.ui.screens

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.daniel.recyclingquiz.ui.components.BackToHomeButton
import com.daniel.recyclingquiz.ui.components.ExitAppButton
import com.daniel.recyclingquiz.ui.components.QuizCompleteCard
import com.daniel.recyclingquiz.ui.components.StartQuizButton
import com.daniel.recyclingquiz.ui.components.TopBar

@Composable
fun QuizResultsScreen(){
    TopBar(title = "Quiz Results")
    Spacer(modifier = Modifier.height(28.dp))
    QuizCompleteCard()
    Spacer(modifier = Modifier.height(28.dp))
    StartQuizButton(title = "Retry Quiz")
    Spacer(modifier = Modifier.height(28.dp))
    BackToHomeButton()
    Spacer(modifier = Modifier.height(28.dp))
    ExitAppButton()
}