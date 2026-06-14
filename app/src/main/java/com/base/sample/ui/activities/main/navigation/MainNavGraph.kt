package com.base.sample.ui.activities.main.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import com.base.sample.ui.activities.main.screen.home.HomeScreen
import com.base.sample.ui.activities.main.screen.settings.SettingsScreen


@Composable
fun MainNavGraph(
    navigator: Navigator,
    navigationState: NavigationState,
    modifier: Modifier = Modifier,
) {
    NavDisplay(
        modifier = modifier,
        onBack = navigator::goBack,
        entries = navigationState.toEntries(
            entryProvider {
                entry<MainNavKey.Home> {
                    HomeScreen()
                }

                entry<MainNavKey.Setting> {
                    SettingsScreen()
                }
            },
        ),
    )
}