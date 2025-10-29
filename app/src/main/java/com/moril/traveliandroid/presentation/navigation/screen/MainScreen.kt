
package com.moril.traveliandroid.presentation.navigation.screen
sealed class MainScreen(val route: String) {

    object Home : MainScreen("home")

}

