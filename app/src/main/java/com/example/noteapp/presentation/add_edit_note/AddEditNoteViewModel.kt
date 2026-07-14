package com.example.noteapp.presentation.add_edit_note

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import com.example.noteapp.domain.model.Note
import com.example.noteapp.domain.usecase.NoteUseCases
import com.example.noteapp.domain.usecase.INoteValidationResult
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
) : MviViewModel<AddEditNoteState, IAddEditNoteEvent, IAddEditNoteEffect>() {

    private val args = savedStateHandle.toRoute<Screens.AddEditNote>()

    init {
        onEvent(IAddEditNoteEvent.OnScreenOpened)
    }

    override fun createInitialState(): AddEditNoteState = AddEditNoteState()

    override fun handleEvent(event: IAddEditNoteEvent) {
        when (event) {
            is IAddEditNoteEvent.OnScreenOpened -> {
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
            is IAddEditNoteEvent.EnteredTitle -> {
                setState { copy(title = event.value, titleError = null) }
            }

            is IAddEditNoteEvent.EnteredDescription -> {
                setState { copy(description = event.value, descriptionError = null) }
            }

            is IAddEditNoteEvent.SaveNoteClicked -> {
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
                        is INoteValidationResult.Success -> {
                            setEffect(IAddEditNoteEffect.NoteSavedSuccessfully)
                        }

                        is INoteValidationResult.Error -> {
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
