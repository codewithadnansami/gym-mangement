package com.trainify.app.data.models

data class Exercise(
    val id: String = "",
    val name: String = "",
    val muscleGroup: String = "",
    val imageUrl: String = "",
    val videoUrl: String? = null,
    val description: String = "",
    val sets: String = "3",
    val reps: String = "12"
)
