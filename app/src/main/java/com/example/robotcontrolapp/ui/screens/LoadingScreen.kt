package com.example.robotcontrolapp.ui.screens

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.robotcontrolapp.R
import com.example.robotcontrolapp.ui.components.StatusBar
import com.example.robotcontrolapp.ui.theme.PrimaryDark
import com.example.robotcontrolapp.ui.theme.PrimaryMedium
import kotlinx.coroutines.delay

@Composable
fun LoadingScreen(
    onLoadingComplete: () -> Unit
) {
    // Simulate loading delay
    LaunchedEffect(key1 = true) {
        delay(3000)
        onLoadingComplete()
    }
    
    val infiniteTransition = rememberInfiniteTransition(label = "loading_rotation")
    val rotation by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(4000, easing = LinearEasing),
     repeatMode = RepeatMode.Restart
        ),
        label = "loading_rotation"
    )
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        PrimaryDark,
                        PrimaryMedium,
                        PrimaryDark
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {
     //   StatusBar()
        
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Logo
            Box(
                modifier = Modifier
                    .size(333.dp, 332.dp)
                    .clip(RoundedCornerShape(220.dp))
                   // .rotate(rotation),
                .background(PrimaryMedium), // Hintergrund damit die abgerundete Form sichtbar ist

            contentAlignment = Alignment.Center,
            ) {
                // Eyes
                Box(
                    modifier = Modifier
                        .size(254.dp, 178.dp)
                        .clip(RoundedCornerShape(7.dp))
                        .background(
                            brush = Brush.verticalGradient(
                                colors = listOf(
                                    Color(0xFF100F0F),
                                    Color(0xFF363333)
                                )
                            )
                        )
                ) {
                    // Left eye
                    Box(
                        modifier = Modifier
                            .size(80.dp)
                            .clip(CircleShape)
                            .background(Color.White)
                            .align(Alignment.CenterStart),
                        contentAlignment = Alignment.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .size(60.dp)
                                .clip(CircleShape)
                                .background(Color.Black)
                        )
                    }
                    
                    // Right eye
                    Box(
                        modifier = Modifier
                            .size(80.dp)
                            .clip(CircleShape)
                            .background(Color.White)
                            .align(Alignment.CenterEnd),
                        contentAlignment = Alignment.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .size(60.dp)
                                .clip(CircleShape)
                                .background(Color.Black)
                        )
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Text(
                text = "Lumo",
                color = Color.White,
                fontSize = 48.sp,
                fontWeight = FontWeight.Normal,
                letterSpacing = 12.96.sp
            )
            
            Spacer(modifier = Modifier.height(80.dp))
            
            Text(
                text = stringResource(R.string.loading),
                color = Color.White,
                fontSize = 24.sp,
                fontWeight = FontWeight.Normal,
                letterSpacing = 5.76.sp
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            CircularProgressIndicator(
                modifier = Modifier.size(56.dp),
                color = Color.White
            )
        }
    }
}
