package com.moril.traveliandroid.presentation.screens.auth.SuccessRegister.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.moril.traveliandroid.presentation.components.CustomButton
import com.moril.traveliandroid.presentation.components.ButtonType
import com.moril.traveliandroid.presentation.components.AuthHeader
import com.moril.traveliandroid.presentation.components.HeadingLarge
import com.moril.traveliandroid.presentation.components.BodyLarge
import com.moril.traveliandroid.presentation.components.BodyMedium
import com.moril.traveliandroid.presentation.components.ProgressIndicator
import com.moril.traveliandroid.presentation.screens.auth.SuccessRegister.SuccessRegisterViewModel
import androidx.hilt.navigation.compose.hiltViewModel
import android.widget.Toast
import androidx.compose.ui.platform.LocalContext
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import com.moril.traveliandroid.presentation.navigation.Graph
import com.moril.traveliandroid.presentation.navigation.screen.MainScreen
import com.moril.traveliandroid.R

@Composable
fun SuccessRegisterContent(
    paddingValues: PaddingValues,
    navController: NavHostController,
    vm: SuccessRegisterViewModel = hiltViewModel()
) {
    val context = LocalContext.current

    LaunchedEffect(key1 = vm.errorMessage) {
        if (vm.errorMessage != "") {
            Toast.makeText(context, vm.errorMessage, Toast.LENGTH_LONG).show()
            vm.errorMessage = ""
        }
    }

    val scrollState = rememberScrollState()
    
    // Navegación automática cuando el login automático es exitoso
    LaunchedEffect(vm.loginSuccess) {
        if (vm.loginSuccess) {
            // Navegar a la pantalla Home y limpiar el stack de auth
            navController.navigate(MainScreen.Home.route) {
                popUpTo(Graph.AUTH) { 
                    inclusive = true 
                }
            }
            // Resetear el estado para evitar navegaciones múltiples
            vm.resetLoginSuccess()
        }
    }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(paddingValues)
            .padding(16.dp)
            .verticalScroll(scrollState),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        AuthHeader(navController = navController)

        ProgressIndicator(
            currentStep = 3,
            totalSteps = 3
        )
        
     Spacer(modifier = Modifier.height(80.dp))

        Image(
            painter = painterResource(id = R.drawable.ganador),
            contentDescription = "success register Logo",
            modifier = Modifier
                .height(150.dp),
            contentScale = ContentScale.Fit
        )
        
        Spacer(modifier = Modifier.height(40.dp))
        
        // Título principal
        HeadingLarge(
            text = "Your account was created successfully",
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Descripción
        BodyLarge(
            text = "You can now enjoy all the benefits offered by our app TRAVELI.",
            color = Color.Gray,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
        
        Spacer(modifier = Modifier.height(32.dp))

        // Error message
        if (vm.errorMessage.isNotEmpty()) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.Red.copy(alpha = 0.1f)
                )
            ) {
                BodyMedium(
                    text = vm.errorMessage,
                    color = Color.Red,
                    modifier = Modifier.padding(12.dp)
                )
            }
        }
        
        Spacer(modifier = Modifier.weight(1f))
        
        // Botón Continue
        CustomButton(
            text = if (vm.isLoading) "Signing in..." else "Continue",
            onClick = { 
                vm.performAutoLogin()
            },
            buttonType = ButtonType.FILLED,
            loading = vm.isLoading
        )
        
        Spacer(modifier = Modifier.height(32.dp))
    }
}