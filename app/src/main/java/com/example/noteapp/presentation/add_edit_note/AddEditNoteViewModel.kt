package com.example.noteapp.presentation.add_edit_note

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import com.example.noteapp.domain.model.Note
import com.example.noteapp.domain.usecase.NoteUseCases
import com.example.noteapp.domain.usecase.NoteValidationResult
import com.example.noteapp.presentation.base.MviViewModel
import androidx.navigation.toRoute
import com.example.noteapp.presentation.navigation.Screens
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddEditNoteViewModel @Inject constructor(
    private val noteUseCases: NoteUseCases,
    savedStateHandle: SavedStateHandle
) : MviViewModel<AddEditNoteState, AddEditNoteEvent, AddEditNoteEffect>() {

    init {
        val args = savedStateHandle.toRoute<Screens.AddEditNote>()
        args.noteId?.let { noteId ->
            viewModelScope.launch {
                noteUseCases.getNote(noteId)?.let { note ->
                    setState { 
                        copy(
                            title = note.title, 
                            description = note.description,
                            noteId = note.id,
                            timestamp = note.timestamp
                        ) 
                    }
                }
            }
        }
    }

    override fun createInitialState(): AddEditNoteState = AddEditNoteState()

    override fun handleEvent(event: AddEditNoteEvent) {
        when (event) {
            is AddEditNoteEvent.EnteredTitle -> {
                setState { copy(title = event.value, titleError = null) }
            }

            is AddEditNoteEvent.EnteredDescription -> {
                setState { copy(description = event.value, descriptionError = null) }
            }

            is AddEditNoteEvent.SaveNoteClicked -> {
                viewModelScope.launch {
                    val result = noteUseCases.addNote(
                        Note(
                            id = state.value.noteId ?: 0,
                            title = state.value.title,
                            description = state.value.description,
                            timestamp = state.value.timestamp ?: System.currentTimeMillis()
                        )
                    )
                    when (result) {
                        is NoteValidationResult.Success -> {
                            setEffect(AddEditNoteEffect.NoteSavedSuccessfully)
                        }

                        is NoteValidationResult.Error -> {
                            setState {
                                copy(
                                    titleError = result.titleError,
                                    descriptionError = result.descriptionError
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
