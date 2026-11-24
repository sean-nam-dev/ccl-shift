package com.cornucopiacruise.ccl.feature.auth.presentation.register

import com.cornucopiacruise.ccl.feature.auth.domain.model.AuthError

sealed interface RegisterEffect {
    data object NavigateToLogin : RegisterEffect
    data object NavigateToVerification : RegisterEffect
    data class ShowAuthError(val error: AuthError) : RegisterEffect
}