package com.daniel.recyclingquiz.ui.screens

import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.daniel.recyclingquiz.ui.components.results.BackToHomeButton
import com.daniel.recyclingquiz.ui.components.general.ExitAppButton
import com.daniel.recyclingquiz.ui.components.results.QuizCompleteCard
import com.daniel.recyclingquiz.ui.components.home.StartQuizButton
import com.daniel.recyclingquiz.ui.components.general.TopBar

@Composable
fun QuizResultsScreen(score: Int, onRetryQuiz: () -> Unit, onBackToHome: () -> Unit,){
    val activity = LocalActivity.current

    TopBar(title = "Quiz Results")
    Spacer(modifier = Modifier.height(28.dp))

    QuizCompleteCard(score)
    Spacer(modifier = Modifier.height(28.dp))

    StartQuizButton(onClick = onRetryQuiz, title = "Retry Quiz")
    Spacer(modifier = Modifier.height(28.dp))

    BackToHomeButton(onClick = onBackToHome)
    Spacer(modifier = Modifier.height(28.dp))

    ExitAppButton(onClick = {activity?.finish()})
}