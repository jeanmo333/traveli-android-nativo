package com.moril.traveliandroid.presentation.screens.auth.welcome.components
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.moril.traveliandroid.R
import com.moril.traveliandroid.presentation.components.CustomButton
import com.moril.traveliandroid.presentation.components.ButtonType
import com.moril.traveliandroid.presentation.components.HeadingLarge
import com.moril.traveliandroid.presentation.components.BodyLarge
import com.moril.traveliandroid.presentation.components.BodyMedium
import com.moril.traveliandroid.presentation.navigation.screen.AuthScreen

@Composable
fun WelcomeContent(paddingValues: PaddingValues, navController: NavHostController) {
    val scrollState = rememberScrollState()
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(top =  0.dp, start = 16.dp, end = 16.dp, bottom = 10.dp)
            .padding(paddingValues)
            .verticalScroll(scrollState)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Language selector
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                LanguageSelector()

                Image(
                 painter = painterResource(id = R.drawable.logo_traveli),
                 contentDescription = "Traveli Logo",
                 modifier = Modifier
                    .height(100.dp)
                    .offset(y = (-30).dp),
                 contentScale = ContentScale.Fit
            )
            }

            Spacer(modifier = Modifier.height(60.dp))

            // Travel illustration
            Image(
                painter = painterResource(id = R.drawable.wellcome),
                contentDescription = "Travel illustration",
                modifier = Modifier
                    .size(300.dp),
                contentScale = ContentScale.Fit
            )

            Spacer(modifier = Modifier.height(40.dp))

            // Title and description
            HeadingLarge(
                text = "AI Travel Planner",
                textAlign = TextAlign.Center
            )

           Spacer(modifier = Modifier.height(8.dp))

            BodyLarge(
                text = "Discover your next adventure effortlessly. Personalized itineraries at your fingertips.",
                color = Color.Gray,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )

            Spacer(modifier = Modifier.weight(1f))

            // Buttons
            CustomButton(
                text = "Sign up",
                onClick = { navController.navigate(route = AuthScreen.Register.route) },
                buttonType = ButtonType.FILLED
            )

            Spacer(modifier = Modifier.height(16.dp))

            CustomButton(
                text = "Sign in",
                onClick = { navController.navigate(route = AuthScreen.Login.route)},
                buttonType = ButtonType.OUTLINED,
                containerColor = Color.Gray,
                contentColor = Color.Black
            )

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Composable
fun LanguageSelector() {
    Row(
        modifier = Modifier
            .background(
                Color.Gray.copy(alpha = 0.1f),
                RoundedCornerShape(8.dp)
            )
            .padding(horizontal = 12.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        BodyLarge(
            text = "🇺🇸",
            modifier = Modifier,
            textAlign = TextAlign.Start
        )
        Spacer(modifier = Modifier.width(8.dp))
        BodyLarge(
            text = "English",
            color = Color.Black,
            modifier = Modifier,
            textAlign = TextAlign.Start
        )
        Spacer(modifier = Modifier.width(4.dp))
        BodyMedium(
            text = "▼",
            color = Color.Gray,
            modifier = Modifier,
            textAlign = TextAlign.Start
        )
    }
}