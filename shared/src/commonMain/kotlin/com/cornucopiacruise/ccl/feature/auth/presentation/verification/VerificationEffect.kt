package com.cornucopiacruise.ccl.feature.auth.presentation.verification

import com.cornucopiacruise.ccl.feature.auth.domain.model.AuthError

sealed interface VerificationEffect {
    data object NavigateToRegister : VerificationEffect
    data object NavigateToHome : VerificationEffect
    data class ShowVerificationError(val error: AuthError) : VerificationEffect
}