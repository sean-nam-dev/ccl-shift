package com.cornucopiacruise.ccl.feature.auth.domain.usecase

import com.cornucopiacruise.ccl.feature.auth.domain.model.RegisterResult
import com.cornucopiacruise.ccl.feature.auth.domain.repository.AuthRepository
import com.cornucopiacruise.ccl.feature.core.user.domain.repository.UserRepository
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.withContext

class RegisterUseCase(
    private val authRepository: AuthRepository,
    private val userRepository: UserRepository
) {
    suspend operator fun invoke(
        fullName: String,
        email: String,
        password: String
    ): RegisterResult = withContext(NonCancellable) {
        val result = authRepository.register(fullName, email, password)
        val uid = authRepository.currentUserId
        if (result is RegisterResult.VerificationRequired && uid != null) {
            userRepository.createPendingProfile(uid, fullName, email)
        }
        result
    }
}