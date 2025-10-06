package com.example.metracker.data

import java.util.Date

data class MoodEntry(
    val id: Int,
    val mood: String, // For now, we'll use a string for the emoji
    val timestamp: Date = Date()
)
