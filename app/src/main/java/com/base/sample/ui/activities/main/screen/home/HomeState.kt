package com.base.sample.ui.activities.main.screen.home

import com.base.sample.base.UiAction
import com.base.sample.base.UiEffect
import com.base.sample.base.UiState

data class HomeState(
    val isLoading: Boolean = true
) : UiState

sealed interface HomeAction : UiAction {
    object OnSettingsClick : HomeAction
}

sealed interface HomeEffect : UiEffect {
    data object NavigateToSetting : HomeEffect
}
