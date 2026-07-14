package com.example.noteapp.domain.usecase

import com.example.noteapp.util.UiText

sealed interface INoteValidationResult {
    object Success : INoteValidationResult
    data class Error(
        val titleError: UiText? = null,
        val descriptionError: UiText? = null
    ) : INoteValidationResult
}
