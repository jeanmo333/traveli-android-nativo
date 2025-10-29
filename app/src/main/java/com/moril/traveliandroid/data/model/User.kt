package com.moril.traveliandroid.data.model

import com.google.gson.annotations.SerializedName

data class User(
    @SerializedName("_id")
    val id: String,
    val firstname: String,
    val lastname: String,
    val email: String,
    val points: Int,
    val isActive: Boolean,
    val avatar: String?,
    val language: String,
    val paypalTransactionId: String?,
    val plan: String,
    val hasPaid: Boolean,
    val planExpirationDate: String?,
    val createdAt: String,
    val updatedAt: String,
    val customUserId: String,
    val isGoogle: Boolean,
    val provider: String
)