package com.example.noteapp.presentation.add_edit_note

import com.example.noteapp.presentation.base.UiEffect

sealed interface AddEditNoteEffect : UiEffect {
    object NoteSavedSuccessfully : AddEditNoteEffect
}
