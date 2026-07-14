package com.example.noteapp.presentation.note_detail

sealed interface NoteDetailNavigation {
    object NavigateUp : NoteDetailNavigation
    data class ToEditNote(val noteId: Int) : NoteDetailNavigation
}
