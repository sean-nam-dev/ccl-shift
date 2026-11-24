package com.cornucopiacruise.ccl.feature.auth.domain.model

sealed class AuthResult {
    data object Success : AuthResult()
    data class Failure(val reason: AuthError) : AuthResult()
    data object VerificationRequired : AuthResult()
}

enum class AuthError {
    EMAIL_ALREADY_IN_USE,
    INVALID_CREDENTIALS,
    NETWORK,
    UNKNOWN,
    USER_DOES_NOT_EXIST,
    EMAIL_IS_NOT_VERIFIED
}