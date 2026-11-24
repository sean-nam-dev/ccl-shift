package com.cornucopiacruise.ccl.feature.core.session.domain.repository

import com.cornucopiacruise.ccl.feature.core.session.domain.AuthState
import kotlinx.coroutines.flow.Flow

interface SessionRepository {
    fun observeAuthState(): Flow<AuthState>
    suspend fun reload(): Result<Boolean>
    suspend fun logout()
}