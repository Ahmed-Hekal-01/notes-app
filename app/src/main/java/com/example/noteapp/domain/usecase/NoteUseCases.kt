package com.example.noteapp.domain.usecase

import com.example.noteapp.R
import com.example.noteapp.domain.model.Note
import com.example.noteapp.domain.repository.INoteRepository
import com.example.noteapp.util.UiText
import kotlinx.coroutines.flow.Flow

import javax.inject.Inject

class GetNotesUseCase @Inject constructor(private val repository: INoteRepository) {
    operator fun invoke(query: String = ""): Flow<List<Note>> {
        return if (query.isBlank()) {
            repository.getAllNotes()
        } else {
            repository.searchNotes(query)
        }
    }
}

class GetNoteUseCase @Inject constructor(private val repository: INoteRepository) {
    suspend operator fun invoke(id: Int): Note? {
        return repository.getNoteById(id)
    }
}

class GetNoteFlowUseCase @Inject constructor(private val repository: INoteRepository) {
    operator fun invoke(id: Int): Flow<Note?> {
        return repository.getNoteByIdFlow(id)
    }
}

class AddNoteUseCase @Inject constructor(private val repository: INoteRepository) {
    suspend operator fun invoke(note: Note): INoteValidationResult {
        if (note.title.isBlank()) {
            return INoteValidationResult.Error(
                titleError = UiText.StringResource(R.string.error_title_required)
            )
        }
        if (note.description.isBlank()) {
            return INoteValidationResult.Error(
                descriptionError = UiText.StringResource(R.string.error_description_required)
            )
        }
        repository.insertNote(note)
        return INoteValidationResult.Success
    }
}

class DeleteNoteUseCase @Inject constructor(private val repository: INoteRepository) {
    suspend operator fun invoke(note: Note) {
        repository.deleteNote(note)
    }
}

data class NoteUseCases @Inject constructor(
    val getNotes: GetNotesUseCase,
    val getNote: GetNoteUseCase,
    val getNoteFlow: GetNoteFlowUseCase,
    val addNote: AddNoteUseCase,
    val deleteNote: DeleteNoteUseCase
)

sealed interface INoteValidationResult {
    object Success : INoteValidationResult
    data class Error(
        val titleError: UiText? = null,
        val descriptionError: UiText? = null
    ) : INoteValidationResult
}
