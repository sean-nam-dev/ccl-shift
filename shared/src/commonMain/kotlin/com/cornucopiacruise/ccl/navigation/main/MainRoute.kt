package com.cornucopiacruise.ccl.navigation.main

import kotlinx.serialization.Serializable

sealed class MainRoute {

    @Serializable
    data object Home : MainRoute()

    @Serializable
    data object Pending : MainRoute()

    @Serializable
    data object Disabled : MainRoute()

    @Serializable
    data object ProfileUnavailable : MainRoute()

    @Serializable
    data object Loading : MainRoute()
}