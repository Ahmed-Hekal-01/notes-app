package com.example.noteapp.presentation.home

import androidx.lifecycle.viewModelScope
import com.example.noteapp.domain.usecase.NoteUseCases
import com.example.noteapp.presentation.base.MviViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val noteUseCases: NoteUseCases
) : MviViewModel<HomeState, IHomeEvent, IHomeEffect>() {

    override fun createInitialState(): HomeState = HomeState()
    private var getNotesJob: Job? = null

    init {
        onEvent(IHomeEvent.OnScreenOpened)
    }

    override fun handleEvent(event: IHomeEvent) {
        when (event) {
            is IHomeEvent.OnScreenOpened -> {
                getNotes()
            }
            is IHomeEvent.SearchQueryChanged -> {
                setState { copy(searchQuery = event.query) }

                getNotes()
            }

            is IHomeEvent.DeleteNote -> {
                viewModelScope.launch {
                    noteUseCases.deleteNote(event.note)
                }
            }

            is IHomeEvent.NoteClicked -> {
                setEffect(IHomeEffect.NavigateToNoteDetail(event.noteId))
            }
        }
    }

    private fun getNotes() {
        val query = state.value.searchQuery
        getNotesJob?.cancel()
        setState { copy(isLoading = true) }
        getNotesJob = noteUseCases.getNotes(query)
            .onEach { notes ->
                setState { copy(notes = notes, isLoading = false) }
            }.launchIn(viewModelScope)
    }

}
