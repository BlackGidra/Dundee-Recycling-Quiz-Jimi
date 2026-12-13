package com.daniel.recyclingquiz.ui.components.quiz

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ExplanationCard(explanation: String, isCorrect: Boolean = false){
    //Change colors and text depends on answer
    val bgColor = when{
        isCorrect ->Color(0xFFF0FDF4)
        else -> Color(0xFFF0ACAC)
    }
    val borderColor = when{
        isCorrect ->Color(0xFF15803D)
        else -> Color(0xFFDC2626)
    }
    val textColor = when{
        isCorrect ->Color(0xFF14532D)
        else -> Color(0xFFDC2626)
    }
    val explanationType = when{
        isCorrect -> "Correct! " + explanation
        else -> "Incorrect! " + explanation
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 100.dp)
            .padding(start = 20.dp, end = 20.dp)
            .background(bgColor, RoundedCornerShape(10.dp))
            .border(width = 1.dp, borderColor, RoundedCornerShape(10.dp))
            .padding(horizontal = 14.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.Center,
    ) {
        Text(
            text = explanationType,
            fontSize = 18.sp,
            color = textColor,
            textAlign = TextAlign.Start,
        )
    }
}