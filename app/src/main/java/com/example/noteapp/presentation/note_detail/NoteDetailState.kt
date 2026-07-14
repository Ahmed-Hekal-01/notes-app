package com.example.noteapp.presentation.note_detail

import com.example.noteapp.domain.model.Note
import com.example.noteapp.presentation.base.IUiState

data class NoteDetailState(
    val note: Note? = null,
    val isLoading: Boolean = true
) : IUiState
