package com.moril.traveliandroid.data.model

data class RegisterRequest(
    val firstname: String,
    val email: String,
    val password: String,
    val language: String = "en"
)