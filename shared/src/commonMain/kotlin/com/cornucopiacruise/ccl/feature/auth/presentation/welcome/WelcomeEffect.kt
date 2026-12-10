package com.cornucopiacruise.ccl.feature.auth.presentation.welcome

sealed interface WelcomeEffect {

    data object NavigateToSignIn : WelcomeEffect

    data object NavigateToRegister : WelcomeEffect
}