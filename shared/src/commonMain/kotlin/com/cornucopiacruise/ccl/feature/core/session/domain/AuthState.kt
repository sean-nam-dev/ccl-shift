package com.cornucopiacruise.ccl.feature.core.session.domain

sealed interface AuthState {
    data object SignedOut : AuthState
    data object Unverified : AuthState
    data object Verified : AuthState
}