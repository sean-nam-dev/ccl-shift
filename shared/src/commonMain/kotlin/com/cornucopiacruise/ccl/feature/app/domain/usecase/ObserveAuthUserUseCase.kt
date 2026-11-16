package com.cornucopiacruise.ccl.feature.app.domain.usecase

import com.cornucopiacruise.ccl.feature.app.domain.user.AuthUser
import com.cornucopiacruise.ccl.feature.app.domain.repository.AppRepository
import kotlinx.coroutines.flow.Flow

class ObserveAuthUserUseCase(
    private val appRepository: AppRepository
) {
    operator fun invoke(): Flow<AuthUser?> = appRepository.observeUser()
}