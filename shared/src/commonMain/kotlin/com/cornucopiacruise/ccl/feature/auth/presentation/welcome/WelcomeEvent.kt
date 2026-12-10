package com.cornucopiacruise.ccl.feature.auth.presentation.welcome

sealed class WelcomeEvent {

    data object SignInClick : WelcomeEvent()

    data object CreateAccountClick : WelcomeEvent()
}