package com.example.noteapp.presentation.note_detail

sealed interface INoteDetailNavigation {
    object NavigateUp : INoteDetailNavigation
    data class ToEditNote(val noteId: Int) : INoteDetailNavigation
}
