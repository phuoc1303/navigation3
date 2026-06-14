package com.base.sample.ui.activities.main.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed interface MainNavKey : NavKey {

    @Serializable
    data object Home : MainNavKey


    @Serializable
    data object Setting : MainNavKey

}