package com.example.noteapp.presentation.navigation

import kotlinx.serialization.Serializable

sealed class Screens {
    @Serializable
    object Home : Screens()

    @Serializable
    data class AddEditNote(val noteId: Int? = null) : Screens()

    @Serializable
    data class NoteDetail(val noteId: Int) : Screens()
}
