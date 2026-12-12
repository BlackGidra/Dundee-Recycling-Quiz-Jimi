package com.daniel.recyclingquiz.ui.screens

import android.widget.Space
import androidx.compose.animation.AnimatedVisibility
import com.daniel.recyclingquiz.R
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.daniel.recyclingquiz.ui.theme.DarkGreen
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onFinished: () -> Unit = {}){
    var logoVisible by remember { mutableStateOf(false) }
    var textVisible by remember { mutableStateOf(false) }
    var subtitleVisible by remember { mutableStateOf(false) }
    var authorVisible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        logoVisible = true
        delay(400)
        textVisible = true
        delay(300)
        subtitleVisible = true
        delay(1500)
        authorVisible = true
        delay(1000)
        onFinished()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkGreen),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            AnimatedVisibility(
                visible = logoVisible,
                enter = fadeIn(animationSpec = tween(600)) +
                        slideInVertically(
                            animationSpec = tween(600),
                            initialOffsetY = { -40 }
                        )
            ) {
                Image(
                    painter = painterResource(id = R.mipmap.drq_icon_foreground),
                    contentDescription = "Logo",
                    modifier = Modifier.size(160.dp)
                )
            }

            AnimatedVisibility(
                visible = textVisible,
                enter = fadeIn(animationSpec = tween(500))
            ) {
                Text(
                    text = "Dundee\n\n" +
                            "Recycling Quiz",
                    fontSize = 40.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    textAlign = TextAlign.Center
                )

            }
            Spacer(modifier = Modifier.size(30.dp))
            AnimatedVisibility(
                visible = subtitleVisible,
                enter = fadeIn(animationSpec = tween(500))
            ) {
                Text(
                    text = "Recycle Right for Dundee\n" +
                            "UN SDG 12.5",
                    fontSize = 20.sp,
                    color = Color.White,
                    textAlign = TextAlign.Center
                )
            }
        }

        AnimatedVisibility(
            visible = authorVisible,
            enter = fadeIn(animationSpec = tween(500)),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 32.dp)
        ) {
            Text(
                text = "by Daniel",
                fontSize = 20.sp,
                color = Color.White
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LoadingScreenPreview() {
        SplashScreen()
}