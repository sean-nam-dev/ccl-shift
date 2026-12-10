package com.cornucopiacruise.ccl.feature.auth.presentation.signIn

import com.cornucopiacruise.ccl.feature.core.util.EmailError

data class SignInState(
    val email: String = "",
    val emailError: EmailError? = null,
    val password: String = "",
    val isPasswordVisible: Boolean = false,
    val isLoading: Boolean = false
)
