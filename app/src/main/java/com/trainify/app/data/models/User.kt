package com.trainify.app.data.models

data class User(
    val uid: String = "",
    val name: String = "",
    val email: String = "",
    val role: String = "user", // "user" or "admin"
    val profileImageUrl: String? = null,
    val joinDate: Long = System.currentTimeMillis()
)
