package com.cornucopiacruise.ccl.feature.core.session.domain

sealed interface AuthState {
    data object SignedOut : AuthState
    data class EmailNotVerified(val email: String) : AuthState
    data class Verified(val uid: String) : AuthState
}