package com.cornucopiacruise.ccl.feature.auth.presentation.signIn

sealed interface SignInEvent {

    data class EmailChange(val email: String) : SignInEvent

    data object EmailClear : SignInEvent

    data class PasswordChange(val password: String) : SignInEvent

    data object TogglePasswordVisibility : SignInEvent

    data object SignInClick : SignInEvent

    data object BackClick : SignInEvent
}