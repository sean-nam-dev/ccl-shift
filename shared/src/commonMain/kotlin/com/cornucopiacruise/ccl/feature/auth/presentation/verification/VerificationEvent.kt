package com.cornucopiacruise.ccl.feature.auth.presentation.verification

sealed interface VerificationEvent {
    data object VerifyClick : VerificationEvent
    data object Back : VerificationEvent
}