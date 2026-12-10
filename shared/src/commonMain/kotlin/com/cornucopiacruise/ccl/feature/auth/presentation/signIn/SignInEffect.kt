package com.cornucopiacruise.ccl.feature.auth.presentation.signIn

import com.cornucopiacruise.ccl.feature.auth.domain.model.SignInError

sealed interface SignInEffect {
    data object Back : SignInEffect
    data class ShowError(val error: SignInError) : SignInEffect
}