package com.cornucopiacruise.ccl.feature.auth.domain.usecase

import com.cornucopiacruise.ccl.feature.auth.domain.model.VerifyResult
import com.cornucopiacruise.ccl.feature.auth.domain.repository.AuthRepository

class ResendVerificationUseCase(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(): VerifyResult = authRepository.resendVerification()
}