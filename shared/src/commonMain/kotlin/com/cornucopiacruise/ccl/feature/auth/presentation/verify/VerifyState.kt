package com.cornucopiacruise.ccl.feature.auth.presentation.verify

data class VerifyState(
    val isLoading: Boolean = false,
    val isResending: Boolean = false
)