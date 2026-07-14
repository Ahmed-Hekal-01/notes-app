package com.example.noteapp.presentation.add_edit_note

sealed interface IAddEditNoteNavigation {
    object NavigateUp : IAddEditNoteNavigation
}
