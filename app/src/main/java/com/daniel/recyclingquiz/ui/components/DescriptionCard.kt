package com.daniel.recyclingquiz.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.daniel.recyclingquiz.ui.theme.DarkGreen
import com.daniel.recyclingquiz.ui.theme.LightGreen

@Composable
fun DescriptionCard(){
    Column(
        modifier = Modifier
            .height(168.dp)
            .fillMaxWidth()
            .padding(start = 28.dp, end = 28.dp)
            .background(LightGreen, RoundedCornerShape(20.dp))
            .border(2.dp, DarkGreen, RoundedCornerShape(20.dp)),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Text(
            text = "Recycle Right\n" +
                    "in Dundee",
            fontSize = 23.sp,
            fontWeight = FontWeight.Bold,
            color = DarkGreen,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(15.dp))
        Text(
            text = "4 local topics + quick quiz\n" +
                    "Aligned with UN SDG 12.5",
            fontSize = 14.sp,
            color = DarkGreen,
            textAlign = TextAlign.Center
        )
    }
}