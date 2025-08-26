package com.example.robotcontrolapp.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.robotcontrolapp.R
import com.example.robotcontrolapp.ui.components.CircularProgressIndicator
import com.example.robotcontrolapp.ui.components.ScreenHeader
import com.example.robotcontrolapp.ui.components.StatisticsCard

@Composable
fun StatisticsScreen(
    onBackClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        ScreenHeader(
            title = stringResource(R.string.statistics),
            onBackClick = onBackClick
        )
        
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Battery usage
            StatisticsCard(
                title = stringResource(R.string.battery_usage)
            ) {
                CircularProgressIndicator(
                    percentage = 0.63f,
                    text = "63%"
                )
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // Distance
            StatisticsCard(
                title = stringResource(R.string.distance)
            ) {
                // Here we would add a chart component
                // For simplicity, we're using a placeholder
                androidx.compose.foundation.Image(
                    painter = androidx.compose.ui.res.painterResource(id = R.drawable.chart_placeholder),
                    contentDescription = "Distance Chart",
                    modifier = Modifier.padding(vertical = 16.dp)
                )
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // Operation time
            StatisticsCard(
                title = stringResource(R.string.operation_time)
            ) {
                CircularProgressIndicator(
                    percentage = 0.63f,
                    text = "1h 23min"
                )
            }
        }
    }
}
