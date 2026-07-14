package com.example.noteapp.presentation.add_edit_note

import com.example.noteapp.presentation.base.IUiEvent

sealed interface IAddEditNoteEvent : IUiEvent {
    object OnScreenOpened : IAddEditNoteEvent
    data class EnteredTitle(val value: String) : IAddEditNoteEvent
    data class EnteredDescription(val value: String) : IAddEditNoteEvent
    object SaveNoteClicked : IAddEditNoteEvent
}
