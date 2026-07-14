package com.example.noteapp.presentation.home

import com.example.noteapp.domain.model.Note
import com.example.noteapp.presentation.base.UiEvent

sealed interface HomeEvent : UiEvent {
    data class SearchQueryChanged(val query: String) : HomeEvent
    data class DeleteNote(val note: Note) : HomeEvent

    data class NoteClicked(val noteId: Int) : HomeEvent
}
