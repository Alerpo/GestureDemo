package com.example.gesturedemo

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun MainScreen(onNavigate: (String) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Выберите жест:",
            fontSize = 28.sp,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        Button(
            onClick = { onNavigate("tap") },
            modifier = Modifier.padding(bottom = 16.dp)
        ) {
            Text("Tap & DoubleTap", fontSize = 18.sp)
        }

        Button(
            onClick = { onNavigate("longpress") },
            modifier = Modifier.padding(bottom = 16.dp)
        ) {
            Text("Long Press", fontSize = 18.sp)
        }

        Button(
            onClick = { onNavigate("drag") },
            modifier = Modifier.padding(bottom = 16.dp)
        ) {
            Text("Drag", fontSize = 18.sp)
        }

        Button(
            onClick = { onNavigate("zoom") },
            modifier = Modifier.padding(bottom = 16.dp)
        ) {
            Text("Zoom (Scale)", fontSize = 18.sp)
        }

        Button(
            onClick = { onNavigate("rotate") },
            modifier = Modifier.padding(bottom = 16.dp)
        ) {
            Text("Rotate", fontSize = 18.sp)
        }

        Button(
            onClick = { onNavigate("combined") }
        ) {
            Text("🎯 Все жесты вместе", fontSize = 18.sp)
        }
    }
}