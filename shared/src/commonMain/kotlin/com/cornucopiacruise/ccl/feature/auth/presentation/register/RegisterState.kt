package com.cornucopiacruise.ccl.feature.auth.presentation.register

import com.cornucopiacruise.ccl.feature.core.util.EmailError
import com.cornucopiacruise.ccl.feature.core.util.FullNameError
import com.cornucopiacruise.ccl.feature.core.util.PasswordError
import com.cornucopiacruise.ccl.feature.core.util.validateEmail
import com.cornucopiacruise.ccl.feature.core.util.validateFullName
import com.cornucopiacruise.ccl.feature.core.util.validatePassword

data class RegisterState(
    val fullName: String = "",
    val email: String = "",
    val password: String = "",
    val isPasswordVisible: Boolean = false,
    val fullNameError: FullNameError? = null,
    val emailError: EmailError? = null,
    val passwordError: PasswordError? = null,
    val isLoading: Boolean = false
) {
    fun hasErrors(): Boolean =
        fullNameError != null || emailError != null || passwordError != null

    fun validate(): RegisterState {
        val trimmedFullName = fullName.trim()
        val trimmedEmail = email.trim()

        return copy(
            fullName = trimmedFullName,
            fullNameError = validateFullName(trimmedFullName),
            email = trimmedEmail,
            emailError = validateEmail(trimmedEmail),
            passwordError = validatePassword(password)
        )
    }
}