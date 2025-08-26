package com.example.robotcontrolapp.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
//import androidx.I'll continue from where I left off with the CircularProgressIndicator component and complete the remaining files for the Robot Control App.

//```kotlin
import androidx.compose.ui.unit.sp
import com.example.robotcontrolapp.ui.theme.AccentBlue

@Composable
fun CircularProgressIndicator(
    percentage: Float,
    text: String,
    modifier: Modifier = Modifier,
    color: Color = AccentBlue,
    backgroundColor: Color = Color.LightGray
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier.size(142.dp)
    ) {
        Canvas(modifier = Modifier.size(142.dp)) {
            // Background circle
            drawArc(
                color = backgroundColor,
                startAngle = 0f,
                sweepAngle = 360f,
                useCenter = false,
                style = Stroke(width = 9.dp.toPx(), cap = StrokeCap.Round)
            )

            // Progress arc
            drawArc(
                color = color,
                startAngle = -90f,
                sweepAngle = 360f * percentage,
                useCenter = false,
                style = Stroke(width = 9.dp.toPx(), cap = StrokeCap.Round)
            )
        }

        Text(
            text = text,
            color = Color(0xFFE9E9E9),
            fontSize = 20.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}

