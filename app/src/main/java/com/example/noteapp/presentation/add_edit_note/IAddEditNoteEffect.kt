package com.example.noteapp.presentation.add_edit_note

import com.example.noteapp.presentation.base.IUiEffect

sealed interface IAddEditNoteEffect : IUiEffect {
    object NoteSavedSuccessfully : IAddEditNoteEffect
}
