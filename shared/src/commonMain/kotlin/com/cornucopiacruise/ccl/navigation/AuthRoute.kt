package com.cornucopiacruise.ccl.navigation

import kotlinx.serialization.Serializable

sealed interface AuthRoute {
    @Serializable
    data object Welcome : AuthRoute

    @Serializable
    data object SignIn : AuthRoute

    @Serializable
    data object Register : AuthRoute

    @Serializable
    data object Verify : AuthRoute

    @Serializable
    data object Loading : AuthRoute
}