package com.moril.traveliandroid.data.model

import com.google.gson.annotations.SerializedName

data class UserSave(
    val firstname: String,
    val lastname: String,
    val password: String,
    val provider: String,
    val email: String,
    val points: Int,
    val isActive: Boolean,
    val avatar: String,
    val language: String,
    val paypalTransactionId: String,
    val plan: String,
    val hasPaid: Boolean,
    @SerializedName("_id")
    val id: String,
    val planExpirationDate: String,
    val createdAt: String,
    val updatedAt: String,
    val customUserId: String,
    @SerializedName("__v")
    val version: Int
)

data class CreateUserResponse(
    val userSave: UserSave,
    val message: String
)