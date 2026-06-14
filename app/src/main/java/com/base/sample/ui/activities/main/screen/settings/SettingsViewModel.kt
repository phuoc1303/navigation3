package com.base.sample.ui.activities.main.screen.settings

import com.base.sample.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor() :
    BaseViewModel<SettingsAction, SettingsState, SettingsEffect>(SettingsState()) {
    override suspend fun handleAction(action: SettingsAction) {
        when (action) {
            is SettingsAction.OnBackPress -> {
                sendEffect(SettingsEffect.BackPressEffect)
            }
        }
    }
}