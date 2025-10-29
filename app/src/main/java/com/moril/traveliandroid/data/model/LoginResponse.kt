package com.moril.traveliandroid.data.model

data class LoginResponse(
    val token: String,
    val user: User,
    val isPlanExpired: Boolean,
    val message: String
)