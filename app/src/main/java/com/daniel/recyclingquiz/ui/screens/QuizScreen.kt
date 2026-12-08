package com.daniel.recyclingquiz.ui.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import com.daniel.recyclingquiz.domain.QuizQuestions
import com.daniel.recyclingquiz.domain.Topics
import com.daniel.recyclingquiz.ui.components.TopBar

@Composable
fun QuizScreen(topic: Topics,
               questions: List<QuizQuestions>,
               onQuizFinished: (score: Int) -> Unit
){
//    var currentIndex by remember { mutableStateOf(0) }
//    var selectedIndex by remember { mutableStateOf<Int?>(null) }
//    var isSubmitted by remember { mutableStateOf(false) }
//    var score by remember { mutableStateOf(0) }

//    val question = questions[currentIndex]

    TopBar(title = topic.title)

}