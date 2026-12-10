package com.cornucopiacruise.ccl.feature.auth.presentation.verify

sealed interface VerifyEvent {
    data object VerifyClick : VerifyEvent
    data object ResendVerificationClick : VerifyEvent
    data object Back : VerifyEvent
}