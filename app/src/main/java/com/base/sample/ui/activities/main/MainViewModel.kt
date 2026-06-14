package com.base.sample.ui.activities.main

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.base.sample.ui.activities.main.navigation.MainNavKey
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    @param:ApplicationContext val context: Context,
) : ViewModel() {
    private val _events = Channel<MainEvent>(Channel.BUFFERED)
    val events = _events.receiveAsFlow()


    fun emitEvent(event: MainEvent) = viewModelScope.launch {
        _events.send(event)
    }
}

sealed interface MainEvent {
    data class NavigateToScreen(val navKey: MainNavKey) : MainEvent
    object PopBackStack : MainEvent
}
