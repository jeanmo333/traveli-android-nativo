package com.moril.traveliandroid.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.moril.traveliandroid.presentation.navigation.graph.RootNavGraph
import com.moril.traveliandroid.ui.theme.TraveliAndroidTheme
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private lateinit var navController: NavHostController;

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TraveliAndroidTheme {
                navController = rememberNavController()
                RootNavGraph(navController = navController)
            }
        }
    }
}


