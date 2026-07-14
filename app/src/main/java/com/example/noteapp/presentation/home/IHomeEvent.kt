package com.example.noteapp.presentation.home

import com.example.noteapp.domain.model.Note
import com.example.noteapp.presentation.base.IUiEvent

sealed interface IHomeEvent : IUiEvent {
    object OnScreenOpened : IHomeEvent
    data class SearchQueryChanged(val query: String) : IHomeEvent
    data class DeleteNote(val note: Note) : IHomeEvent

    data class NoteClicked(val noteId: Int) : IHomeEvent
}
