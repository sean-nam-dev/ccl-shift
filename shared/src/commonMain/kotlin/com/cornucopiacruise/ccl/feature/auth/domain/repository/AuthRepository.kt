package com.cornucopiacruise.ccl.feature.auth.domain.repository

import com.cornucopiacruise.ccl.feature.auth.domain.model.AuthResult

interface AuthRepository {
    suspend fun register(fullName: String, email: String, password: String): AuthResult
    suspend fun login(email: String, password: String): AuthResult
    suspend fun resendVerification(): AuthResult
}