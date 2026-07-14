package com.example.noteapp.domain.model

data class Note(
    val id: Int = 0,
    val title: String,
    val description: String,
    val timestamp: Long = System.currentTimeMillis(),
    val dateString: String = ""
)
