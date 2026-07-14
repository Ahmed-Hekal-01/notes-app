package com.example.noteapp.presentation.base

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch


abstract class MviViewModel<S : IUiState, E : IUiEvent, F : IUiEffect> : ViewModel() {

    private val initialState: S by lazy { createInitialState() }

    private val _state: MutableStateFlow<S> by lazy { MutableStateFlow(initialState) }

    val state: StateFlow<S> by lazy { _state.asStateFlow() }

    private val _effect = MutableSharedFlow<F>()

    val effect: SharedFlow<F> = _effect.asSharedFlow()

    abstract fun createInitialState(): S

    protected abstract fun handleEvent(event: E)

    fun onEvent(event: E) = handleEvent(event)

    protected fun setState(reduce: S.() -> S) {
        _state.update { it.reduce() }
    }

    protected fun setEffect(effect: F) {
        val emitted = _effect.tryEmit(effect)
        if (!emitted) {
            viewModelScope.launch { _effect.emit(effect) }
        }
    }
}
