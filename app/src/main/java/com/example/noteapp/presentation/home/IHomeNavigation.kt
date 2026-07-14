package com.example.noteapp.presentation.home

sealed interface IHomeNavigation {
    object ToAddEditNote : IHomeNavigation
    data class ToNoteDetail(val noteId: Int) : IHomeNavigation
}
