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
fun LongPressDemoScreen() {
    var pressDuration by remember { mutableStateOf(0L) }
    var isPressed by remember { mutableStateOf(false) }
    var boxColor by remember { mutableStateOf(Color.Cyan) }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = if (isPressed) "Держите..." else "Нажмите и держите",
            fontSize = 24.sp
        )
        Text(
            text = "Длительность: ${pressDuration}ms",
            fontSize = 18.sp,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        Box(
            modifier = Modifier
                .size(200.dp)
                .background(boxColor)
                .pointerInput(Unit) {
                    detectTapGestures(
                        onPress = {
                            isPressed = true
                            boxColor = Color.Yellow
                            pressDuration = 0
                            tryAwaitRelease()
                            isPressed = false
                            boxColor = Color.Cyan
                        },
                        onLongPress = {
                            pressDuration = 1000
                            boxColor = Color.Magenta
                        }
                    )
                }
        )
    }
}