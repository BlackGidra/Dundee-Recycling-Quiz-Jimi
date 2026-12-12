package com.daniel.recyclingquiz.ui.components.results

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.daniel.recyclingquiz.ui.theme.DarkGreen
import com.daniel.recyclingquiz.ui.theme.LightGreen

@Composable
fun QuizCompleteCard(score: Int){
    //Change colors and text depends on answer
    val bgColor = when{
        score <= 6 ->Color(0xFFF0ACAC)
        6 < score && score <= 12 ->Color(0xFFEDD6B6)
        else -> Color(0xFFF0FDF4)
    }
    val borderColor = when{
        score <= 6 ->Color(0xFFDC2626)
        6 < score && score <= 12 ->Color(0xFFEB8900)
        else -> Color(0xFF15803D)
    }
    val textColor = when{
        score <= 6 ->Color(0xFFDC2626)
        6 < score && score <= 12 ->Color(0xFFEB8900)
        else -> Color(0xFF15803D)
    }
    val textContent = when{
        score <= 6 -> "Don't worry! Review\n" +
                       "Dundee's bin rules!"
        6 < score && score <= 12 -> "Good effort! Keep\n" +
                                     "learning Dundee's rules!"
        else -> "Great job recycling\n" +
                "right in Dundee!"
    }

    Column(
        modifier = Modifier
            .height(210.dp)
            .fillMaxWidth()
            .padding(start = 28.dp, end = 28.dp)
            .background(bgColor, RoundedCornerShape(20.dp))
            .border(2.dp, borderColor, RoundedCornerShape(20.dp)),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Text(
            text = "Quiz Complete!",
            fontSize = 22.sp,
            fontWeight = FontWeight.SemiBold,
            color = textColor,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(15.dp))
        Text(
            text = score.toString() + " /16",
            fontSize = 44.sp,
            fontWeight = FontWeight.Bold,
            color = textColor,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(15.dp))
        Text(
            text = textContent,
            fontSize = 18.sp,
            color = textColor,
            textAlign = TextAlign.Center
        )
    }
}