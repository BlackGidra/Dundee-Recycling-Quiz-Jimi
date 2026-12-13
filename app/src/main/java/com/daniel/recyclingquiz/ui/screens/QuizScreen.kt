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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.daniel.recyclingquiz.ui.components.general.TopBar
import com.daniel.recyclingquiz.ui.components.quiz.AnswerButton
import com.daniel.recyclingquiz.ui.components.quiz.ExplanationCard
import com.daniel.recyclingquiz.ui.components.quiz.SubmitButton
import com.daniel.recyclingquiz.ui.components.quiz.TipCard
import com.daniel.recyclingquiz.ui.theme.DarkGreen
import com.daniel.recyclingquiz.viewmodel.QuizUiState

@Composable
fun QuizScreen(
    uiState: QuizUiState,
    onOptionSelected: (Int) -> Unit,
    onPrimaryActionClick: () -> Unit
) {
    val current = uiState.currentQuestion

    TopBar(title = current.topicTitle)
    // Progression block
    Spacer(modifier = Modifier.size(10.dp))

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 20.dp, end = 20.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Question ${current.questionNumber}/4",
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                color = DarkGreen
            )
            Text(
                text = "Score: ${uiState.score}",
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                color = DarkGreen
            )
        }

        Spacer(modifier = Modifier.size(5.dp))
        LinearProgressIndicator(
            progress = { current.getTopicProgress() },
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

    // Question block
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 18.dp, end = 18.dp)
    ) {
        Text(
            text = current.questionText,
            fontSize = 20.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color.Black
        )
        Spacer(modifier = Modifier.size(12.dp))
        current.options.forEachIndexed { index, option ->
            AnswerButton(
                title = option,
                isSelected = uiState.selectedOptionIndex == index,
                isSubmitted = uiState.isSubmitted,
                isCorrect = current.isCorrect(index),
                onClick = { onOptionSelected(index) }
            )
            if (index < current.options.lastIndex) {
                Spacer(modifier = Modifier.size(10.dp))
            }
        }
    }

    if (uiState.isSubmitted) {
        Spacer(modifier = Modifier.size(10.dp))
        ExplanationCard(
            explanation = current.explanation,
            isCorrect = uiState.isSelectedCorrect
        )
    }

    Spacer(modifier = Modifier.size(10.dp))
    SubmitButton(
        text = uiState.actionButtonText,
        enabled = uiState.selectedOptionIndex != null,
        onClick = onPrimaryActionClick
    )
}