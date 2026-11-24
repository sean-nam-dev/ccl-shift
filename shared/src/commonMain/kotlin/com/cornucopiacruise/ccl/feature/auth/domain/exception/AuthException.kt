package com.cornucopiacruise.ccl.feature.auth.domain.exception

sealed interface AuthException {
    data class UserDoesNotExist(override val message: String = "User does not exist") : AuthException, Exception(message)
    data class EmailIsNotVerified(override val message: String = "Email is not verified") : AuthException, Exception(message)
}