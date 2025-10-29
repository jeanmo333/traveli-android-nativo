package com.moril.traveliandroid.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.moril.traveliandroid.R

@Composable
fun CustomHeader(
    modifier: Modifier = Modifier,
    title: String = "traveli",
    showBackButton: Boolean = true,
    backButtonIcon: ImageVector = Icons.AutoMirrored.Filled.ArrowBack,
    backButtonColor: Color = Color(0xFF1976D2),
    titleColor: Color = Color.Black,
    titleFontSize: Int = 28,
    onBackClick: () -> Unit = {},
    useLogo: Boolean = false,
    logoSize: Int = 100,
    topOffset: Int = 0
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .offset(y = topOffset.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Back button
        if (showBackButton) {
            Icon(
                imageVector = backButtonIcon,
                contentDescription = "Back",
                tint = backButtonColor,
                modifier = Modifier
                    .size(24.dp)
                    .clickable { onBackClick() }
            )
        }

        // Logo o título
        if (useLogo) {
            Image(
                painter = painterResource(id = R.drawable.logo_traveli),
                contentDescription = "Traveli Logo",
                modifier = Modifier
                    .height(logoSize.dp),
                contentScale = ContentScale.Fit
            )
        } else {
            Text(
                text = title,
                fontSize = titleFontSize.sp,
                fontWeight = FontWeight.Bold,
                color = titleColor
            )
        }
    }
}

@Composable
fun AuthHeader(
    navController: NavHostController,
    useLogo: Boolean = true,
    topOffset: Int = -40
) {
    CustomHeader(
        onBackClick = navController::goBack,
        title = "traveli",
        showBackButton = true,
        useLogo = useLogo,
        logoSize = 100,
        topOffset = topOffset
    )
}

// Función de extensión para NavHostController
fun NavHostController.goBack() {
    this.popBackStack()
}



