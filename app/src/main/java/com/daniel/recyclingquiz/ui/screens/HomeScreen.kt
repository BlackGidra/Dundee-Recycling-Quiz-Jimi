package com.daniel.recyclingquiz.ui.screens

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.daniel.recyclingquiz.ui.components.DescriptionCard
import com.daniel.recyclingquiz.ui.components.ExitAppButton
import com.daniel.recyclingquiz.ui.components.StartQuizButton
import com.daniel.recyclingquiz.ui.components.TopBar
import com.daniel.recyclingquiz.ui.components.TopicsCard

@Composable
fun HomeScreen(){
    TopBar()
    Spacer(modifier = Modifier.height(20.dp))
    DescriptionCard()
    Spacer(modifier = Modifier.height(20.dp))
    TopicsCard()
    Spacer(modifier = Modifier.height(20.dp))
    StartQuizButton(onClick = { })
    Spacer(modifier = Modifier.height(20.dp))
    ExitAppButton(onClick = { })
}