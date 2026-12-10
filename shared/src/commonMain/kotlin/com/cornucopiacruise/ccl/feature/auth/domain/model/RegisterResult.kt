package com.cornucopiacruise.ccl.feature.auth.domain.model

sealed class RegisterResult {
    data object VerificationRequired : RegisterResult()
    data class Failure(val error: RegisterError) : RegisterResult()
}

enum class RegisterError {
    EMAIL_ALREADY_IN_USE,
    NETWORK,
    UNKNOWN
}