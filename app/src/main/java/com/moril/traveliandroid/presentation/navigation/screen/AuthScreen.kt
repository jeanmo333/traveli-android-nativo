
package com.moril.traveliandroid.presentation.navigation.screen
sealed class AuthScreen(val route: String) {

    object Login: AuthScreen("login")
    object Register: AuthScreen("register")
    object SendOtp: AuthScreen("send_otp")
    object SuccessRegister: AuthScreen("success_register")
    object Home: AuthScreen("home")
    object Welcome: AuthScreen("welcome")
    object Splash: AuthScreen("splash")

}

