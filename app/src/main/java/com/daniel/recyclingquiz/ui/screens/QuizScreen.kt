package com.daniel.recyclingquiz.ui.screens

import android.widget.ProgressBar
import android.widget.Space
import androidx.compose.foundation.gestures.snapping.SnapPosition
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
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.daniel.recyclingquiz.domain.QuizQuestions
import com.daniel.recyclingquiz.domain.QuizTopic
import com.daniel.recyclingquiz.domain.Topics
import com.daniel.recyclingquiz.ui.components.AnswerButton
import com.daniel.recyclingquiz.ui.components.ExplanationCard
import com.daniel.recyclingquiz.ui.components.SubmitButton
import com.daniel.recyclingquiz.ui.components.TipCard
import com.daniel.recyclingquiz.ui.components.TopBar
import com.daniel.recyclingquiz.ui.theme.DarkGreen

@Composable
fun QuizScreen(){
    val question = QuizTopic.entries
    var currentIndex by remember { mutableStateOf(3) }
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
                text = "Score: 0",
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
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color.Black
        )
        Spacer(modifier = Modifier.size(12.dp))
        //AnswerButton(title = current.options[0], index = 0)
        Spacer(modifier = Modifier.size(10.dp))
        //AnswerButton(title = current.options[1], index = 1)
        Spacer(modifier = Modifier.size(10.dp))
        //AnswerButton(title = current.options[2], index = 2)
    }
    Spacer(modifier = Modifier.size(10.dp))
    ExplanationCard(explanation = current.explanation)
    Spacer(modifier = Modifier.size(10.dp))
    SubmitButton()


}