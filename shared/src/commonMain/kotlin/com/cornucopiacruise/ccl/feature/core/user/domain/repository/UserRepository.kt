package com.cornucopiacruise.ccl.feature.core.user.domain.repository

import com.cornucopiacruise.ccl.feature.core.user.domain.UserStatus
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    suspend fun createPendingProfile(uid: String, fullName: String, email: String): Result<Unit>
    fun observeStatus(uid: String): Flow<UserStatus?>
}