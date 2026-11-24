package com.cornucopiacruise.ccl.feature.core.session.domain

sealed interface AppSessionState {
    data object SignedOut : AppSessionState
    data class EmailNotVerified(val email: String) : AppSessionState
    data object Loading : AppSessionState
    data object Pending : AppSessionState
    data object Active : AppSessionState
    data object Disabled : AppSessionState
    data object ProfileUnavailable : AppSessionState
}