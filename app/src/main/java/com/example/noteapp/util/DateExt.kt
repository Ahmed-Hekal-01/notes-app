package com.example.noteapp.util

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun Long.formatToNoteDate(): String {
    val formatter = SimpleDateFormat("MMM d, yyyy '·' hh:mm a", Locale.getDefault())
    return formatter.format(Date(this))
        .replace("am", "AM", ignoreCase = true)
        .replace("pm", "PM", ignoreCase = true)
}
