package com.example.noteapp.presentation.note_detail

import com.example.noteapp.presentation.base.IUiEvent

sealed interface INoteDetailEvent : IUiEvent {
    object OnScreenOpened : INoteDetailEvent
    object DeleteNote : INoteDetailEvent
    object EditNote : INoteDetailEvent
}
