package com.moril.traveliandroid.presentation.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock

@Composable
fun CustomTextField(
    modifier: Modifier = Modifier,
    value: String,
    onValueChange: (value: String) -> Unit,
    label: String,
    icon: ImageVector,
    keyboardType: KeyboardType = KeyboardType.Text,
    hideText: Boolean = false,
    isPassword: Boolean = false,
    enabled: Boolean = true,
    singleLine: Boolean = true
) {
    var isPasswordVisible by remember { mutableStateOf(false) }
    
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        leadingIcon = {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = Color.Gray
            )
        },
        trailingIcon = if (isPassword) {
            {
                IconButton(
                    onClick = { isPasswordVisible = !isPasswordVisible }
                ) {
                    Text(
                        text = if (isPasswordVisible) "👁️" else "🙈",
                        fontSize = 20.sp,
                        color = Color.Gray
                    )
                }
            }
        } else null,
        visualTransformation = when {
            isPassword && !isPasswordVisible -> PasswordVisualTransformation()
            hideText -> PasswordVisualTransformation()
            else -> VisualTransformation.None
        },
        modifier = modifier
            .fillMaxWidth()
            .height(60.dp),
        shape = RoundedCornerShape(12.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Color(0xFF1976D2),
            unfocusedBorderColor = Color.Gray.copy(alpha = 0.5f),
            focusedLabelColor = Color(0xFF1976D2),
            unfocusedLabelColor = Color.Gray,
            disabledBorderColor = Color.Gray.copy(alpha = 0.3f),
            disabledLabelColor = Color.Gray.copy(alpha = 0.5f)
        ),
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        enabled = enabled,
        singleLine = singleLine
    )
}

@Preview(showBackground = true)
@Composable
fun DefaultTextFieldPreview() {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    
    androidx.compose.foundation.layout.Column(
        modifier = Modifier.padding(16.dp)
    ) {
        CustomTextField(
            value = email,
            onValueChange = { email = it },
            label = "Your email",
            icon = Icons.Default.Email,
            keyboardType = KeyboardType.Email
        )
        
        androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(16.dp))

        CustomTextField(
            value = password,
            onValueChange = { password = it },
            label = "Your password",
            icon = androidx.compose.material.icons.Icons.Default.Lock,
            keyboardType = KeyboardType.Password,
            isPassword = true
        )
    }
}