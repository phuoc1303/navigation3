package com.base.sample.ui.activities.main

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.base.sample.base.BaseActivity
import com.base.sample.ext.ObserveAsEvents
import com.base.sample.ui.activities.main.navigation.MainNavGraph
import com.base.sample.ui.activities.main.navigation.MainNavKey
import com.base.sample.ui.activities.main.navigation.Navigator
import com.base.sample.ui.activities.main.navigation.rememberNavigationState
import com.base.sample.ui.theme.MyApplicationTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : BaseActivity() {
    private val viewModel by viewModels<MainViewModel>()

    override fun initViews(savedInstanceState: Bundle?) {
        setContent {
            MyApplicationTheme {

                val navigationState = rememberNavigationState(
                    startRoute = MainNavKey.Home,
                    topLevelRoutes = setOf(MainNavKey.Home)
                )

                val navigator = remember { Navigator(navigationState) }

                ObserveAsEvents(viewModel.events) { event ->
                    when (event) {
                        is MainEvent.NavigateToScreen -> {
                            navigator.navigate(event.navKey)
                            // AdsProvider.interAppAd.showAds(this@MainActivity, object : InterstitialAdCallback {
                            //     override fun onNextAction(show: Boolean) {
                            //         backStack.add(event)
                            //     }
                            // })
                        }

                        is MainEvent.PopBackStack -> {
                            navigator.goBack()
                        }
                    }
                }
                MainNavGraph(
                    modifier = Modifier.Companion.fillMaxSize(),
                    navigator = navigator,
                    navigationState = navigationState,
                )

            }
        }
    }
}