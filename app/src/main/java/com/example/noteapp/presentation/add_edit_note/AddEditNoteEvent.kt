package com.example.noteapp.presentation.add_edit_note

import com.example.noteapp.presentation.base.UiEvent

sealed interface AddEditNoteEvent : UiEvent {
    data class EnteredTitle(val value: String) : AddEditNoteEvent
    data class EnteredDescription(val value: String) : AddEditNoteEvent
    object SaveNoteClicked : AddEditNoteEvent
}
