package com.example.noteapp.domain.usecase

import com.example.noteapp.domain.model.Note
import com.example.noteapp.domain.repository.INoteRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetNoteFlowUseCase @Inject constructor(private val repository: INoteRepository) {
    operator fun invoke(id: Int): Flow<Note?> {
        return repository.getNoteByIdFlow(id)
    }
}
