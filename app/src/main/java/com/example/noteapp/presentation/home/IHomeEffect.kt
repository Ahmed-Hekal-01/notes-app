package com.example.noteapp.presentation.home

import com.example.noteapp.presentation.base.IUiEffect

sealed interface IHomeEffect : IUiEffect {
    data class NavigateToNoteDetail(val noteId: Int) : IHomeEffect
}
