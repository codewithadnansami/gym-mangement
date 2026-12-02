package com.trainify.app.data.models

data class Attendance(
    val id: String = "",
    val userId: String = "",
    val userName: String = "",
    val date: Long = System.currentTimeMillis(),
    val status: String = "present"
)
