package com.cornucopiacruise.ccl.feature.app.domain.repository

import com.cornucopiacruise.ccl.feature.app.domain.AppState
import kotlinx.coroutines.flow.Flow

interface SessionRepository {

    fun observeAppState(): Flow<AppState>
}