package com.cornucopiacruise.ccl.feature.auth.presentation.new_version.welcome

sealed interface WelcomeEffect {

    data object NavigateToSignIn : WelcomeEffect

    data object NavigateToRegister : WelcomeEffect
}