package com.daniel.recyclingquiz.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.daniel.recyclingquiz.domain.QuizTopic
import com.daniel.recyclingquiz.ui.components.quiz.AnswerButton
import com.daniel.recyclingquiz.ui.components.quiz.ExplanationCard
import com.daniel.recyclingquiz.ui.components.quiz.SubmitButton
import com.daniel.recyclingquiz.ui.components.quiz.TipCard
import com.daniel.recyclingquiz.ui.components.general.TopBar
import com.daniel.recyclingquiz.ui.theme.DarkGreen

@Composable
fun QuizScreen(onQuizFinished: (Int) -> Unit){
    val question = QuizTopic.entries
    var currentIndex by remember { mutableStateOf(15)}
    var selectedOption by remember {mutableStateOf<Int?>(null)}
    var isSubmitted by remember {mutableStateOf(false)}
    var score by remember {mutableStateOf(0)}

    val current = question[currentIndex]

    TopBar(title = current.topicTitle)
    //Progression block
    Spacer(modifier = Modifier.size(10.dp))

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 20.dp, end = 20.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Question " + current.questionNumber +"/4",
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                color = DarkGreen
            )
            Text(
                text = "Score: " + score,
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                color = DarkGreen
            )
        }

        Spacer(modifier = Modifier.size(5.dp))
        LinearProgressIndicator(
            progress = {current.questionNumber.toFloat() / 4f},
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(CircleShape),
            color = DarkGreen,
            trackColor = Color.Gray,
            strokeCap = StrokeCap.Round,
            gapSize = 0.dp,
            drawStopIndicator = {}
        )
    }

    Spacer(modifier = Modifier.size(12.dp))
    TipCard(tip = current.tip)
    Spacer(modifier = Modifier.size(12.dp))

    //Question block
    Column(modifier = Modifier
        .fillMaxWidth()
        .padding(start = 18.dp, end = 18.dp)
    ) {
        Text(
            text = current.questions,
            fontSize = 20.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color.Black
        )
        Spacer(modifier = Modifier.size(12.dp))
        current.options.forEachIndexed { index, option ->
            AnswerButton(
                title = option,
                isSelected = selectedOption == index,
                isSubmitted = isSubmitted,
                isCorrect = index == current.correctAnswer,
                onClick = {
                    if (!isSubmitted) {
                        selectedOption = index
                    }
                }
            )
            if (index < current.options.lastIndex) {
                Spacer(modifier = Modifier.size(10.dp))
            }
        }
    }
    if (isSubmitted) {
        Spacer(modifier = Modifier.size(10.dp))
        ExplanationCard(explanation = current.explanation, selectedOption == current.correctAnswer)
    }
    Spacer(modifier = Modifier.size(10.dp))
    SubmitButton(
        text = when {
            !isSubmitted -> "Submit Answer"
            currentIndex == question.lastIndex -> "See Results"
            (currentIndex + 1) % 4 == 0 -> "Next Topic"
            currentIndex < question.lastIndex -> "Next Question"
            else -> "Error"
        },
        enabled = selectedOption != null,
        onClick = {
            if (!isSubmitted) {
                isSubmitted = true
                if (selectedOption == current.correctAnswer) {
                    score++
                }
            } else if (currentIndex < question.lastIndex) {
                currentIndex++
                selectedOption = null
                isSubmitted = false
            } else {
                onQuizFinished(score)
            }
        }
    )


}