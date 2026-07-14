package com.example.noteapp.domain.usecase

import com.example.noteapp.domain.model.Note
import com.example.noteapp.domain.repository.INoteRepository
import javax.inject.Inject

class DeleteNoteUseCase @Inject constructor(private val repository: INoteRepository) {
    suspend operator fun invoke(note: Note) {
        repository.deleteNote(note)
    }
}
