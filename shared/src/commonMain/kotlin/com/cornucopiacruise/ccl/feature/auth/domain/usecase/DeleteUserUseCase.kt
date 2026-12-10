package com.cornucopiacruise.ccl.feature.auth.domain.usecase

import com.cornucopiacruise.ccl.feature.auth.domain.repository.AuthRepository

class DeleteUserUseCase(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke() = authRepository.deleteUser()
}