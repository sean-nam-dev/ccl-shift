package com.cornucopiacruise.ccl.navigation.auth

import kotlinx.serialization.Serializable

sealed interface AuthRoute {
    @Serializable data object Welcome : AuthRoute

    @Serializable data object SignIn : AuthRoute

    @Serializable data object Register : AuthRoute

    @Serializable data object Verify : AuthRoute
}