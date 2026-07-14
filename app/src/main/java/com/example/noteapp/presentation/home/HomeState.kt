package com.example.noteapp.presentation.home

import com.example.noteapp.domain.model.Note
import com.example.noteapp.presentation.base.IUiState

data class HomeState(
    val notes: List<Note> = emptyList(),
    val searchQuery: String = "",
    val isLoading: Boolean = true
) : IUiState
