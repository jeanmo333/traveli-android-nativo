package com.moril.traveliandroid.presentation.screens.auth.sendOtp

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import com.moril.traveliandroid.presentation.screens.auth.sendOtp.components.OtpContent

@Composable
fun SendotpScreen(navController: NavHostController) {

    Scaffold { paddingValues ->
        OtpContent(paddingValues, navController)
    }

}