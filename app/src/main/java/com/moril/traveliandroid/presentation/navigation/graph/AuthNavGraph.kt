package com.moril.traveliandroid.presentation.navigation.graph


import androidx.navigation.compose.composable
import androidx.navigation.navigation
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import com.moril.traveliandroid.presentation.navigation.Graph
import com.moril.traveliandroid.presentation.navigation.screen.AuthScreen
import com.moril.traveliandroid.presentation.screens.auth.login.LoginScreen
import com.moril.traveliandroid.presentation.screens.auth.register.RegisterScreen
import com.moril.traveliandroid.presentation.screens.auth.welcome.WelcomeScreen
import com.moril.traveliandroid.presentation.screens.auth.sendOtp.SendotpScreen
import com.moril.traveliandroid.presentation.screens.auth.SuccessRegister.SuccessRegisterScreen

fun NavGraphBuilder.AuthNavGraph(navController: NavHostController) {
    navigation(
        route = Graph.AUTH,
        startDestination = AuthScreen.Welcome.route
    ) {
        composable(route = AuthScreen.Welcome.route) {
            WelcomeScreen(navController)
        }

        composable(route = AuthScreen.Register.route) {
            RegisterScreen(navController)
        }

        composable(route = AuthScreen.SendOtp.route) {
            SendotpScreen(navController)
        }

        composable(route = AuthScreen.SuccessRegister.route) {
            SuccessRegisterScreen(navController)
        }

        composable(route = AuthScreen.Login.route) {
            LoginScreen(navController)
        }
    }
}