package com.cornucopiacruise.ccl.feature.auth.domain.usecase

import com.cornucopiacruise.ccl.feature.auth.domain.model.SignInResult
import com.cornucopiacruise.ccl.feature.auth.domain.repository.AuthRepository
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.withContext

class SignInUseCase(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(
        email: String,
        password: String
    ): SignInResult {
        return withContext(NonCancellable) {
            authRepository.signIn(email, password)
        }
    }
}