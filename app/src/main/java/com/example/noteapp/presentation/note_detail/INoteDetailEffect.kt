package com.example.noteapp.presentation.note_detail

import com.example.noteapp.presentation.base.IUiEffect

sealed interface INoteDetailEffect : IUiEffect {
    object DeleteNote : INoteDetailEffect
    data class NavigateToEditNote(val noteId: Int) : INoteDetailEffect
}
