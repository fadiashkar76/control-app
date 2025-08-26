package com.example.robotcontrolapp.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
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
import com.example.robotcontrolapp.R
import com.example.robotcontrolapp.ui.components.ScreenHeader
import com.example.robotcontrolapp.ui.components.VideoControls

@Composable
fun LiveCameraScreen(
    onBackClick: () -> Unit
) {
    var isPlaying by remember { mutableStateOf(true) }
    
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        ScreenHeader(
            title = stringResource(R.string.live_camera),
            onBackClick = onBackClick
        )
        
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            // Camera feed
            Image(
                painter = painterResource(id = R.drawable.live_camera_placeholder),
                contentDescription = "Live Camera Feed",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )

            // Video controls at top left
            VideoControls(
                time = "00:00:00",
                onPlayPause = { isPlaying = !isPlaying },
                isPlaying = isPlaying,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(16.dp)
            )
            
            // Video controls at top right
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(16.dp)
            )
        }
    }
}
