package com.example.noteapp.presentation.note_detail

import com.example.noteapp.presentation.base.UiEvent

sealed interface NoteDetailEvent : UiEvent {
    object DeleteNote : NoteDetailEvent
    object EditNote : NoteDetailEvent
}
