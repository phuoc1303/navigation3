package com.base.sample.base

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

abstract class BaseViewModel<A : UiAction, S : UiState, E : UiEffect>(initialState: S) :
    ViewModel() {
    private val _stateFlow = MutableStateFlow(initialState)
    val state: StateFlow<S> = _stateFlow.asStateFlow()

    private val _effect = Channel<E>(Channel.BUFFERED)
    val effect = _effect.receiveAsFlow()

    fun sendAction(action: A) = viewModelScope.launch {
        handleAction(action)
    }

    protected abstract suspend fun handleAction(action: A)

    protected fun updateState(reducer: S.() -> S) {
        _stateFlow.update { currentState ->
            val newState = currentState.reducer()
            newState
        }
    }

    /** Emit one-time effect */
    protected suspend fun sendEffect(effect: E) {
        _effect.send(effect)
    }

    protected val currentState: S
        get() = _stateFlow.value
}