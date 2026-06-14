package com.base.sample.base

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.base.sample.ext.ObserveAsEvents

@Composable
fun <A : UiAction, S : UiState, E : UiEffect, VM : BaseViewModel<A, S, E>> ScreenContent(
    viewModel: VM,
    onEffect: suspend (E) -> Unit,
    content: @Composable BoxScope.(uiState: S, sendAction: (A) -> Unit) -> Unit,
) {
    val uiState by viewModel.state.collectAsStateWithLifecycle()

    ObserveAsEvents(viewModel.effect) { effect ->
        onEffect(effect)
    }
    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        content(uiState, viewModel::sendAction)
    }
}
