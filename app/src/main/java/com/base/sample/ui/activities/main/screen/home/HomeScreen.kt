package com.base.sample.ui.activities.main.screen.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.base.sample.base.ScreenContent
import com.base.sample.ext.activityViewModel
import com.base.sample.ui.activities.main.MainEvent
import com.base.sample.ui.activities.main.MainViewModel
import com.base.sample.ui.activities.main.navigation.MainNavKey

@Composable
fun HomeScreen(
    activityViewModel: MainViewModel = activityViewModel(),
    homeViewModel: HomeViewModel = hiltViewModel()
) {
    ScreenContent(
        viewModel = homeViewModel,
        onEffect = {
            activityViewModel.emitEvent(MainEvent.NavigateToScreen(MainNavKey.Setting))
        }
    ) { uiState, sendAction ->
        HomeContent(uiState, sendAction)
    }
}

@Composable
fun HomeContent(
    uiState: HomeState,
    sendAction: (HomeAction) -> Unit
) {

    Scaffold { innerPaddings ->
        if (uiState.isLoading) {
            HomeLoadingContent(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPaddings)
            )
        } else {
            HomeNavigationButtons(
                modifier = Modifier.fillMaxSize(),
                sendAction = sendAction
            )
        }
    }
}

@Composable
fun HomeNavigationButtons(modifier: Modifier = Modifier, sendAction: (HomeAction) -> Unit) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(
            onClick = {
                sendAction(HomeAction.OnSettingsClick)
            }
        ) {
            Text(
                text = "Settings"
            )
        }
    }
}

@Composable
fun HomeLoadingContent(modifier: Modifier = Modifier) {
    Box(
        modifier,
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}