package com.daniel.recyclingquiz.ui.components.quiz

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.daniel.recyclingquiz.ui.theme.DarkGreen

@Composable
fun AnswerButton(
    title: String,
    isSelected: Boolean = false,
    isSubmitted: Boolean = false,
    isCorrect: Boolean = false,
    onClick: () -> Unit = {}
) {
    //Change colors depends on answer
    val backgroundColor = when {
        isSubmitted && isCorrect ->Color(0xFFDCFCE7)
        isSubmitted && isSelected && !isCorrect -> Color(0xFFFEE2E2)
        isSelected -> Color(0xFFDCFCE7)
        else -> Color.White
    }
    val borderColor = when {
        isSubmitted && isCorrect -> DarkGreen
        isSubmitted && isSelected && !isCorrect -> Color(0xFFDC2626)
        isSelected -> DarkGreen
        else -> Color(0xFFD1D5DB)
    }
    val textColor = when {
        isSubmitted && isSelected && !isCorrect -> Color(0xFF991B1B)
        isSubmitted && isCorrect || isSelected -> DarkGreen
        else -> Color(0xFF374151)
    }


    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 28.dp)
            .heightIn(min = 60.dp),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(2.dp, borderColor),
        colors = ButtonDefaults.buttonColors(
            containerColor = backgroundColor,
            contentColor = textColor
        )
    ) {
        Text(
            text = title,
            fontSize = 20.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}