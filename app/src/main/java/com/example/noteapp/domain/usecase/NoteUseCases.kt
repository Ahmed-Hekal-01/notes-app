package com.example.noteapp.domain.usecase

import javax.inject.Inject

data class NoteUseCases @Inject constructor(
    val getNotes: GetNotesUseCase,
    val getNote: GetNoteUseCase,
    val getNoteFlow: GetNoteFlowUseCase,
    val addNote: AddNoteUseCase,
    val deleteNote: DeleteNoteUseCase
)
