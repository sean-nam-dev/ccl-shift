package com.cornucopiacruise.ccl.feature.core.user.domain.repository

interface UserRepository {
    suspend fun createPendingProfile(
        uid: String,
        fullName: String,
        email: String
    ): Result<Unit>
}