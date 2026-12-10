package com.cornucopiacruise.ccl.feature.auth.domain.model

sealed class DeleteUserResult {
    data object Success : DeleteUserResult()
    data class Failure(val error: DeleteUserError) : DeleteUserResult()
}

enum class DeleteUserError {
    NETWORK,
    UNKNOWN
}