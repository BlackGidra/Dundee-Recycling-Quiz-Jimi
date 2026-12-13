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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.daniel.recyclingquiz.ui.theme.Blue
import com.daniel.recyclingquiz.ui.theme.DarkBlue
import com.daniel.recyclingquiz.ui.theme.LightBlue

@Composable
fun TipCard(tip: String){
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 110.dp)
            .padding(start = 20.dp, end = 20.dp)
            .background(LightBlue)
            .border(width = 1.dp, Blue, RoundedCornerShape(10.dp))
            .padding(horizontal = 14.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.Center,
    ) {
        Text(
            text = "Dundee Local Tip:",
            fontSize = 18.sp,
            color = DarkBlue,
            textAlign = TextAlign.Start
        )
        Text(
            text = tip,
            fontSize = 18.sp,
            color = DarkBlue,
            textAlign = TextAlign.Start,
        )
    }
}