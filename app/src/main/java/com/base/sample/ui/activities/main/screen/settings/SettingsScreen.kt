package com.base.sample.ui.activities.main.screen.settings

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.base.sample.base.ScreenContent
import com.base.sample.ext.activityViewModel
import com.base.sample.ui.activities.main.MainEvent
import com.base.sample.ui.activities.main.MainViewModel

@Composable
fun SettingsScreen(
    activityViewModel: MainViewModel = activityViewModel(),
    viewModel: SettingsViewModel = activityViewModel()
) {
    ScreenContent(
        viewModel = viewModel,
        onEffect = { effect ->
            when (effect) {
                is SettingsEffect.BackPressEffect -> {
                    activityViewModel.emitEvent(MainEvent.PopBackStack)
                }
            }
        }) { uiState, sendAction ->
        SettingsScreen(uiState, sendAction)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    uiState: SettingsState,
    sendAction: (SettingsAction) -> Unit
) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Settings") },
                navigationIcon = {
                    IconButton(
                        onClick = {
                            sendAction(SettingsAction.OnBackPress)
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.ArrowBackIosNew,
                            contentDescription = null
                        )
                    }
                }
            )
        }
    ) { innerPaddings ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPaddings)
        ) {

        }
    }
}