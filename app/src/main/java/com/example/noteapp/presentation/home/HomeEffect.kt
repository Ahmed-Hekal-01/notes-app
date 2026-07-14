package com.example.noteapp.presentation.home

import com.example.noteapp.presentation.base.UiEffect

sealed interface HomeEffect : UiEffect {
    data class NavigateToNoteDetail(val noteId: Int) : HomeEffect
}
