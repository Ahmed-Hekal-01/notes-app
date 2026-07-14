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
) : MviViewModel<HomeState, HomeEvent, HomeEffect>() {

    override fun createInitialState(): HomeState = HomeState()
    private var getNotesJob: Job? = null

    init {
       // send event instead
        getNotes()
    }

    override fun handleEvent(event: HomeEvent) {
        when (event) {
            is HomeEvent.SearchQueryChanged -> {
                setState { copy(searchQuery = event.query) }

                getNotes()
            }

            is HomeEvent.DeleteNote -> {
                viewModelScope.launch {
                    noteUseCases.deleteNote(event.note)
                }
            }

            is HomeEvent.NoteClicked -> {
                setEffect(HomeEffect.NavigateToNoteDetail(event.noteId))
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
