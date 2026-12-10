package com.cornucopiacruise.ccl.feature.auth.domain.model

sealed class SignInResult {
    data object Success : SignInResult()
    data class Failure(val error: SignInError) : SignInResult()
    data object VerificationRequired : SignInResult()
}

enum class SignInError {
    INVALID_CREDENTIALS,
    NETWORK,
    UNKNOWN
}