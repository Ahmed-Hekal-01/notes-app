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
) : MviViewModel<NoteDetailState, INoteDetailEvent, INoteDetailEffect>() {

    override fun createInitialState(): NoteDetailState = NoteDetailState()
    private val args = savedStateHandle.toRoute<Screens.NoteDetail>()

    init {
        onEvent(INoteDetailEvent.OnScreenOpened)
    }

    override fun handleEvent(event: INoteDetailEvent) {
        when (event) {
            is INoteDetailEvent.OnScreenOpened -> {
                noteUseCases.getNoteFlow(args.noteId).onEach { note ->
                    setState { copy(note = note, isLoading = false) }
                }.launchIn(viewModelScope)
            }

            is INoteDetailEvent.DeleteNote -> {
                viewModelScope.launch {
                    state.value.note?.let { note ->
                        noteUseCases.deleteNote(note)
                        setEffect(INoteDetailEffect.DeleteNote)
                    }
                }
            }

            is INoteDetailEvent.EditNote -> {
                state.value.note?.let { note ->
                    setEffect(INoteDetailEffect.NavigateToEditNote(note.id))
                }
            }
        }
    }
}
