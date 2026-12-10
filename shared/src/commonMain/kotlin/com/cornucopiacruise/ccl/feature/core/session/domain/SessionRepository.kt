package com.cornucopiacruise.ccl.feature.core.session.domain

import kotlinx.coroutines.flow.Flow

interface SessionRepository {
    fun observeAuthState(): Flow<AuthState>
    val currentEmail: String?
    suspend fun signOut()
}