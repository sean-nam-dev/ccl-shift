package com.cornucopiacruise.ccl.feature.auth.domain.model

sealed class VerifyResult {
    data object Success : VerifyResult()
    data class Failure(val error: VerifyError) : VerifyResult()
}

enum class VerifyError {
    TOO_MANY_ATTEMPTS,
    EMAIL_NOT_VERIFIED,
    NETWORK,
    UNKNOWN
}