package com.example.noteapp.presentation.note_detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.example.noteapp.domain.usecase.NoteUseCases
import com.example.noteapp.presentation.base.MviViewModel
import com.example.noteapp.presentation.navigation.Screens
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NoteDetailViewModel @Inject constructor(
    private val noteUseCases: NoteUseCases,
    savedStateHandle: SavedStateHandle
) : MviViewModel<NoteDetailState, NoteDetailEvent, NoteDetailEffect>() {

    override fun createInitialState(): NoteDetailState = NoteDetailState()

    init {
        val args = savedStateHandle.toRoute<Screens.NoteDetail>()
        noteUseCases.getNoteFlow(args.noteId).onEach { note ->
                    setState { copy(note = note, isLoading = false) }
                }.launchIn(viewModelScope)
    }

    override fun handleEvent(event: NoteDetailEvent) {
        when (event) {
            is NoteDetailEvent.DeleteNote -> {
                viewModelScope.launch {
                    state.value.note?.let { note ->
                        noteUseCases.deleteNote(note)
                        setEffect(NoteDetailEffect.DeleteNote)
                    }
                }
            }
            is NoteDetailEvent.EditNote -> {
                state.value.note?.let { note ->
                    setEffect(NoteDetailEffect.NavigateToEditNote(note.id))
                }
            }
        }
    }
}
