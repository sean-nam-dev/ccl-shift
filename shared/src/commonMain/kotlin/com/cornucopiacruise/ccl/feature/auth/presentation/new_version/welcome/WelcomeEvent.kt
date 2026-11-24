package com.cornucopiacruise.ccl.feature.auth.presentation.new_version.welcome

sealed class WelcomeEvent {

    data object SignInClick : WelcomeEvent()

    data object CreateAccountClick : WelcomeEvent()
}