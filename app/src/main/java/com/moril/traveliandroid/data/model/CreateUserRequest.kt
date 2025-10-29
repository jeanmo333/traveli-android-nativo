package com.moril.traveliandroid.data.model

data class CreateUserRequest(
    val activation_token: String,
    val activation_code: String
)