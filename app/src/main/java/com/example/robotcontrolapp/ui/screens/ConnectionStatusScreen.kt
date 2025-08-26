package com.example.robotcontrolapp.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.robotcontrolapp.R
import com.example.robotcontrolapp.ui.components.ConnectionStatusItem
import com.example.robotcontrolapp.ui.components.ConnectionTypeItem
import com.example.robotcontrolapp.ui.components.ScreenHeader

@Composable
fun ConnectionStatusScreen(
    onBackClick: () -> Unit
) {
    var selectedConnectionType by remember { mutableStateOf("bluetooth") }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        ScreenHeader(
            title = stringResource(R.string.connection_status),
            onBackClick = onBackClick
        )
        
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            // Connection type
            ConnectionStatusItem(
                title = stringResource(R.string.connection_type)
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Connection types
            ConnectionTypeItem(
                title = stringResource(R.string.bluetooth),
                isSelected = selectedConnectionType == "bluetooth"
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            ConnectionTypeItem(
                title = stringResource(R.string.wifi),
                isSelected = selectedConnectionType == "wifi"
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            ConnectionTypeItem(
                title = stringResource(R.string.usb),
                isSelected = selectedConnectionType == "usb"
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // Status
            ConnectionStatusItem(
                title = stringResource(R.string.status),
                value = stringResource(R.string.not_connected)
            )
        }
    }
}
