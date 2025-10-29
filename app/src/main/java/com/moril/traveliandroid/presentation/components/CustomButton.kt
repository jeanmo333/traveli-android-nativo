package com.moril.traveliandroid.presentation.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CustomButton(
    modifier: Modifier = Modifier,
    text: String,
    onClick: () -> Unit,
    containerColor: Color = Color(0xFF1976D2),
    contentColor: Color = Color.White,
    icon: ImageVector? = null,
    iconPosition: IconPosition = IconPosition.END,
    buttonType: ButtonType = ButtonType.FILLED,
    enabled: Boolean = true,
    loading: Boolean = false
) {
    when (buttonType) {
        ButtonType.FILLED -> {
            Button(
                onClick = onClick,
                modifier = modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = containerColor,
                    contentColor = contentColor,
                    disabledContainerColor = containerColor.copy(alpha = 0.5f),
                    disabledContentColor = contentColor.copy(alpha = 0.5f)
                ),
                shape = RoundedCornerShape(12.dp),
                enabled = enabled && !loading
            ) {
                ButtonContent(
                    text = text,
                    icon = icon,
                    iconPosition = iconPosition,
                    loading = loading,
                    contentColor = contentColor
                )
            }
        }
        
        ButtonType.OUTLINED -> {
            OutlinedButton(
                onClick = onClick,
                modifier = modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = containerColor,
                    disabledContentColor = containerColor.copy(alpha = 0.5f)
                ),
                border = BorderStroke(
                    width = 1.dp,
                    color = if (enabled && !loading) containerColor else containerColor.copy(alpha = 0.5f)
                ),
                shape = RoundedCornerShape(12.dp),
                enabled = enabled && !loading
            ) {
                ButtonContent(
                    text = text,
                    icon = icon,
                    iconPosition = iconPosition,
                    loading = loading,
                    contentColor = containerColor
                )
            }
        }
        
        ButtonType.TEXT -> {
            TextButton(
                onClick = onClick,
                modifier = modifier.height(56.dp),
                colors = ButtonDefaults.textButtonColors(
                    contentColor = containerColor,
                    disabledContentColor = containerColor.copy(alpha = 0.5f)
                ),
                enabled = enabled && !loading
            ) {
                ButtonContent(
                    text = text,
                    icon = icon,
                    iconPosition = iconPosition,
                    loading = loading,
                    contentColor = containerColor
                )
            }
        }
    }
}

@Composable
private fun ButtonContent(
    text: String,
    icon: ImageVector?,
    iconPosition: IconPosition,
    loading: Boolean,
    contentColor: Color
) {
    if (loading) {
        CircularProgressIndicator(
            modifier = Modifier.size(20.dp),
            color = contentColor,
            strokeWidth = 2.dp
        )
    } else {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            if (icon != null && iconPosition == IconPosition.START) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
            }
            
            Text(
                text = text,
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium
            )
            
            if (icon != null && iconPosition == IconPosition.END) {
                Spacer(modifier = Modifier.width(8.dp))
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}

enum class ButtonType {
    FILLED,
    OUTLINED,
    TEXT
}

enum class IconPosition {
    START,
    END
}

@Preview(showBackground = true)
@Composable
fun CustomButtonPreview() {
    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Filled button
        CustomButton(
            text = "Sign up",
            onClick = { },
            buttonType = ButtonType.FILLED
        )
        
        // Outlined button
        CustomButton(
            text = "Sign in",
            onClick = { },
            buttonType = ButtonType.OUTLINED,
            containerColor = Color.Gray
        )
        
        // Button with icon
        CustomButton(
            text = "Continue",
            onClick = { },
            icon = Icons.Default.ArrowForward,
            iconPosition = IconPosition.END
        )
        
        // Loading button
        CustomButton(
            text = "Loading...",
            onClick = { },
            loading = true
        )
        
        // Disabled button
        CustomButton(
            text = "Disabled",
            onClick = { },
            enabled = false
        )
    }
}
