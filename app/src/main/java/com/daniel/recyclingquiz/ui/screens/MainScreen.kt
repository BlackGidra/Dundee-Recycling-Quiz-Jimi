package com.daniel.recyclingquiz.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.daniel.recyclingquiz.domain.QuizQuestions
import com.daniel.recyclingquiz.domain.QuizTopic
import com.daniel.recyclingquiz.domain.Topics
import com.daniel.recyclingquiz.ui.components.DescriptionCard
import com.daniel.recyclingquiz.ui.components.TopBar
import com.daniel.recyclingquiz.ui.components.TopicsCard

@Composable
fun MainScreen() {
    Column(modifier = Modifier.fillMaxSize()) {
//        HomeScreen()
        QuizScreen()
//        QuizResultsScreen()
    }
}

@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    MainScreen()
}
