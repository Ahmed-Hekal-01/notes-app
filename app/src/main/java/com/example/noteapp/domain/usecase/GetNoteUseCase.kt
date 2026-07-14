package com.example.noteapp.domain.usecase

import com.example.noteapp.domain.model.Note
import com.example.noteapp.domain.repository.INoteRepository
import javax.inject.Inject

class GetNoteUseCase @Inject constructor(private val repository: INoteRepository) {
    suspend operator fun invoke(id: Int): Note? {
        return repository.getNoteById(id)
    }
}
