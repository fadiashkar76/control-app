package com.example.robotcontrolapp.ui.screens

import android.graphics.Color
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp

import com.example.robotcontrolapp.ui.components.ControlJoystick
import com.example.robotcontrolapp.ui.components.ScreenHeader
import com.example.robotcontrolapp.ui.components.VideoControls

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.*
import androidx.compose.ui.draw.clip

import androidx.compose.material3.Text
import com.example.robotcontrolapp.R


@Composable
fun ManualControlScreen(
    onBackClick: () -> Unit
) {
    var isPlaying by remember { mutableStateOf(true) }

    // Simuliere, ob ein Video verfügbar ist (du kannst dies durch echte Logik ersetzen)
    val isVideoAvailable by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        ScreenHeader(
            title = stringResource(R.string.manual_control),
            onBackClick = onBackClick
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            // Kein Video verfügbar – schwarzer Hintergrund mit Text
            if (!isVideoAvailable) {
                Box(
                    modifier = Modifier
                        .fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Kein Livevideo verfügbar",
                    )
                }
            }

            // Kamera-Feed (wird trotzdem geladen, wenn z. B. ein Standbild da ist)
            Image(
                painter = painterResource(id = R.drawable.camera_feed_placeholder),
                contentDescription = stringResource(R.string.verfuegbare),
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )

            // Linker Joystick (halbtransparent weiß)
            ControlJoystick(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(16.dp)
                    .size(120.dp)
                    .clip(CircleShape)
            )

            // Rechter Joystick
            ControlJoystick(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(16.dp)
                    .size(120.dp)
                    .clip(CircleShape)
            )

            // Video Controls
            VideoControls(
                time = "00:00:00",
                onPlayPause = { isPlaying = !isPlaying },
                isPlaying = isPlaying,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 16.dp)
            )
        }
    }
}
