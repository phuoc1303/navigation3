package com.base.sample.ui.activities.main.screen.home

import androidx.lifecycle.viewModelScope
import com.base.sample.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor() :
    BaseViewModel<HomeAction, HomeState, HomeEffect>(HomeState()) {

    init {
        fetchData()
    }

    private fun fetchData() {
        viewModelScope.launch {
            delay(2000)
            updateState {
                copy(isLoading = false)
            }
        }
    }

    override suspend fun handleAction(action: HomeAction) {
        when (action) {
            is HomeAction.OnSettingsClick -> {
                sendEffect(HomeEffect.NavigateToSetting)
            }
        }
    }
}