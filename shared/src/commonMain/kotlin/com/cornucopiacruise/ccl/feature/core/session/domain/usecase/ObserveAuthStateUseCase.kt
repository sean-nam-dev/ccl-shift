package com.cornucopiacruise.ccl.feature.core.session.domain.usecase

import com.cornucopiacruise.ccl.feature.core.session.domain.AuthState
import com.cornucopiacruise.ccl.feature.core.session.domain.SessionRepository
import kotlinx.coroutines.flow.Flow

class ObserveAuthStateUseCase(private val session: SessionRepository) {
    operator fun invoke(): Flow<AuthState> = session.observeAuthState()
}