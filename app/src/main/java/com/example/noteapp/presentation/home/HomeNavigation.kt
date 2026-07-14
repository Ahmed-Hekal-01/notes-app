package com.example.noteapp.presentation.home

sealed interface HomeNavigation {
    object ToAddEditNote : HomeNavigation
    data class ToNoteDetail(val noteId: Int) : HomeNavigation
}
