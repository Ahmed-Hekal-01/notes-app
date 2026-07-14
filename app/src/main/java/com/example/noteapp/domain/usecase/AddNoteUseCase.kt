package com.example.noteapp.domain.usecase

import com.example.noteapp.R
import com.example.noteapp.domain.model.Note
import com.example.noteapp.domain.repository.INoteRepository
import com.example.noteapp.util.UiText
import javax.inject.Inject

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
