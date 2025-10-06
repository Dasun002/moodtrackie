package com.example.metracker.data

data class Habit(
    val id: Int,
    var name: String,
    var isCompleted: Boolean = false
)
