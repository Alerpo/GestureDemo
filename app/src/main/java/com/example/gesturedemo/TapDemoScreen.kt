package com.example.gesturedemo

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun TapDemoScreen() {
    var tapCount by remember { mutableStateOf(0) }
    var lastAction by remember { mutableStateOf("Нет действий") }
    var boxColor by remember { mutableStateOf(Color.Blue) }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Нажатий: $tapCount",
            fontSize = 24.sp
        )
        Text(
            text = lastAction,
            fontSize = 18.sp,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        Box(
            modifier = Modifier
                .size(200.dp)
                .background(boxColor)
                .pointerInput(Unit) {
                    detectTapGestures(
                        onTap = {
                            tapCount++
                            lastAction = "Одиночное нажатие (Tap)"
                            boxColor = Color.Green
                        },
                        onDoubleTap = {
                            tapCount += 2
                            lastAction = "Двойное нажатие (Double Tap)"
                            boxColor = Color.Red
                        }
                    )
                }
        )
    }
}