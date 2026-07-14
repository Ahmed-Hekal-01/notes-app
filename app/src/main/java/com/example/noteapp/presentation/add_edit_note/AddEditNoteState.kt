package com.example.noteapp.presentation.add_edit_note

import com.example.noteapp.presentation.base.UiState
import com.example.noteapp.util.UiText

data class AddEditNoteState(
    val title: String = "",
    val description: String = "",
    val titleError: UiText? = null,
    val descriptionError: UiText? = null,
    val noteId: Int? = null,
    val timestamp: Long? = null
) : UiState {
    val isEditing: Boolean get() = noteId != null
}
