package com.moril.traveliandroid.presentation.screens.splash

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.moril.traveliandroid.presentation.components.HeadingLarge
import com.moril.traveliandroid.presentation.navigation.Graph
import com.moril.traveliandroid.presentation.navigation.screen.AuthScreen
import com.moril.traveliandroid.presentation.navigation.screen.MainScreen

@Composable
fun SplashScreen(
    navController: NavHostController,
    viewModel: SplashViewModel = hiltViewModel()
) {
    val isLoggedIn by viewModel.isLoggedIn.collectAsState()
    val isCheckingAuth by viewModel.isCheckingAuth.collectAsState()

    LaunchedEffect(isLoggedIn, isCheckingAuth) {
        if (!isCheckingAuth) {
            if (isLoggedIn) {
                // Usuario ya está logueado, ir a Home
                navController.navigate(MainScreen.Home.route) {
                    popUpTo(AuthScreen.Splash.route) { inclusive = true }
                }
            } else {
                // Usuario no está logueado, ir a Auth
                navController.navigate(Graph.AUTH) {
                    popUpTo(AuthScreen.Splash.route) { inclusive = true }
                }
            }
        }
    }

    // UI del Splash Screen
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        HeadingLarge(
            text = "Traveli",
            color = Color.White
        )
        
        Spacer(modifier = Modifier.height(32.dp))
        
        CircularProgressIndicator(
            color = Color.White,
            modifier = Modifier.size(48.dp)
        )
    }
}