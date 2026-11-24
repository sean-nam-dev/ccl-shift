package com.cornucopiacruise.ccl.navigation.auth

import kotlinx.serialization.Serializable

sealed class AuthRoute {

    @Serializable
    data object Login : AuthRoute()

    @Serializable
    data object Register : AuthRoute()

    @Serializable
    data class Verification(val email: String) : AuthRoute()
}