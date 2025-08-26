package com.example.robotcontrolapp.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.robotcontrolapp.ui.screens.AutonomousTargetScreen
import com.example.robotcontrolapp.ui.screens.ConnectionStatusScreen
import com.example.robotcontrolapp.ui.screens.LiveCameraScreen
import com.example.robotcontrolapp.ui.screens.LoadingScreen
import com.example.robotcontrolapp.ui.screens.MainMenuScreen
import com.example.robotcontrolapp.ui.screens.ManualControlScreen
import com.example.robotcontrolapp.ui.screens.StatisticsScreen

@Composable
fun RobotControlApp() {
    val navController = rememberNavController()
    var showLoading by remember { mutableStateOf(true) }
    
    if (showLoading) {
        LoadingScreen {
            showLoading = false
        }
    } else {
        NavHost(navController = navController, startDestination = "main_menu") {
            composable("main_menu") {
                MainMenuScreen(
                    onManualControlClick = { navController.navigate("manual_control") },
                    onAutonomousTargetClick = { navController.navigate("autonomous_target") },
                    onLiveCameraClick = { navController.navigate("live_camera") },
                    onStatisticsClick = { navController.navigate("statistics") },
                    onConnectionStatusClick = { navController.navigate("connection_status") }
                )
            }
            composable("manual_control") {
                ManualControlScreen(
                    onBackClick = { navController.navigateUp() }
                )
            }
            composable("autonomous_target") {
                AutonomousTargetScreen(
                    onBackClick = { navController.navigateUp() }
                )
            }
            composable("live_camera") {
                LiveCameraScreen(
                    onBackClick = { navController.navigateUp() }
                )
            }
            composable("statistics") {
                StatisticsScreen(
                    onBackClick = { navController.navigateUp() }
                )
            }
            composable("connection_status") {
                ConnectionStatusScreen(
                    onBackClick = { navController.navigateUp() }
                )
            }
        }
    }
}
