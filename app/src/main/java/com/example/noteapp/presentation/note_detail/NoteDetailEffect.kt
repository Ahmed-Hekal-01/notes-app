package com.example.noteapp.presentation.note_detail

import com.example.noteapp.presentation.base.UiEffect

sealed interface NoteDetailEffect : UiEffect {
    object DeleteNote : NoteDetailEffect
    data class NavigateToEditNote(val noteId: Int) : NoteDetailEffect
}
