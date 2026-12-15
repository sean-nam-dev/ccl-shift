package com.cornucopiacruise.ccl.feature.app.domain.usecase

import com.cornucopiacruise.ccl.feature.app.domain.AppState
import com.cornucopiacruise.ccl.feature.app.domain.repository.SessionRepository
import kotlinx.coroutines.flow.Flow

class ObserveAppStateUseCase(private val session: SessionRepository) {
    operator fun invoke(): Flow<AppState> = session.observeAppState()
}