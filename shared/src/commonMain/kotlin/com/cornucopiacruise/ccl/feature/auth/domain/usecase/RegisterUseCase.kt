package com.cornucopiacruise.ccl.feature.auth.domain.usecase

import com.cornucopiacruise.ccl.feature.auth.domain.model.RegisterResult
import com.cornucopiacruise.ccl.feature.auth.domain.repository.AuthRepository
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.withContext

class RegisterUseCase(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(
        fullName: String,
        email: String,
        password: String
    ): RegisterResult {
        return withContext(NonCancellable) {
            authRepository.register(fullName, email, password)
        }
    }
}