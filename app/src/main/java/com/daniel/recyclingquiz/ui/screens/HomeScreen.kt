package com.daniel.recyclingquiz.ui.screens

import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.daniel.recyclingquiz.ui.components.home.DescriptionCard
import com.daniel.recyclingquiz.ui.components.general.ExitAppButton
import com.daniel.recyclingquiz.ui.components.home.StartQuizButton
import com.daniel.recyclingquiz.ui.components.general.TopBar
import com.daniel.recyclingquiz.ui.components.home.TopicsCard

@Composable
fun HomeScreen(onStartQuiz: () -> Unit){
    val activity = LocalActivity.current

    TopBar()
    Spacer(modifier = Modifier.height(20.dp))

    DescriptionCard()
    Spacer(modifier = Modifier.height(20.dp))

    TopicsCard()
    Spacer(modifier = Modifier.height(20.dp))

    StartQuizButton(onClick = onStartQuiz)
    Spacer(modifier = Modifier.height(20.dp))

    ExitAppButton(onClick = {activity?.finish()})
}