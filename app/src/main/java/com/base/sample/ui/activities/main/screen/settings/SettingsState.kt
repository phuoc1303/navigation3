package com.base.sample.ui.activities.main.screen.settings

import com.base.sample.base.UiAction
import com.base.sample.base.UiEffect
import com.base.sample.base.UiState

data class SettingsState(
    val isLoading: Boolean = false
) : UiState {
}

sealed interface SettingsAction : UiAction {
    object OnBackPress : SettingsAction
}

sealed interface SettingsEffect : UiEffect {
    object BackPressEffect : SettingsEffect
}