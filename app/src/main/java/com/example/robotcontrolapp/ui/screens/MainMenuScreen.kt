package com.example.robotcontrolapp.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Gamepad
import androidx.compose.material.icons.filled.Radar
import androidx.compose.material.icons.filled.SignalWifiStatusbar4Bar
import androidx.compose.material.icons.filled.Videocam
import androidx.compose.material.icons.filled.WifiTethering
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.SegmentedButtonDefaults.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.robotcontrolapp.R
import androidx.compose.ui.graphics.vector.ImageVector

import com.example.robotcontrolapp.ui.components.MenuCard
import com.example.robotcontrolapp.ui.components.StatusBar
import com.example.robotcontrolapp.ui.theme.AccentPurple
@Composable
fun MainMenuScreen(
    onManualControlClick: () -> Unit,
    onAutonomousTargetClick: () -> Unit,
    onLiveCameraClick: () -> Unit,
    onStatisticsClick: () -> Unit,
    onConnectionStatusClick: () -> Unit
) {
    val menuItems = listOf(
        MenuItem(stringResource(R.string.manual_control), Icons.Default.Gamepad, onManualControlClick),
        MenuItem(stringResource(R.string.autonomous_target_mode), Icons.Default.Radar, onAutonomousTargetClick),
        MenuItem(stringResource(R.string.live_camera), Icons.Default.Videocam, onLiveCameraClick),
        MenuItem(stringResource(R.string.statistics), Icons.Default.WifiTethering, onStatisticsClick),
        MenuItem(stringResource(R.string.connection_status), Icons.Default.SignalWifiStatusbar4Bar, onConnectionStatusClick)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(30.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        StatusBar()

        Text(
            text = stringResource(R.string.main_menu),
            color = Color.White,
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold,
            maxLines = 1,
            softWrap = false,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(vertical = 16.dp),

        )

        Divider(
            modifier = Modifier.padding(bottom = 16.dp),
            color = Color.White.copy(alpha = 0.3f),
            thickness = 1.dp
        )

        // Grid Menü
        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 130.dp), // passt sich automatisch an
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.spacedBy(100.dp),
            verticalArrangement = Arrangement.spacedBy(100.dp),
            content = {
                items(menuItems) { item ->
                    MenuIconButton(item)
                }
            }
        )
    }
}

data class MenuItem(
    val label: String,
    val icon: ImageVector,
    val onClick: () -> Unit
)

@Composable
fun MenuIconButton(item: MenuItem) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable(onClick = item.onClick)
    ) {
        Icon(
            imageVector = item.icon,
            contentDescription = item.label,
            tint = Color.White,
            modifier = Modifier.size(200.dp) // größere Icons
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(item.label, color = Color.White, fontSize = 16.sp)
    }
}