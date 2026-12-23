package com.cornucopiacruise.ccl.feature.auth.domain.repository

import com.cornucopiacruise.ccl.feature.auth.domain.model.DeleteUserResult
import com.cornucopiacruise.ccl.feature.auth.domain.model.RegisterResult
import com.cornucopiacruise.ccl.feature.auth.domain.model.SignInResult
import com.cornucopiacruise.ccl.feature.auth.domain.model.VerifyResult

interface AuthRepository {
    val currentUserId: String?

    suspend fun register(
        fullName: String,
        email: String,
        password: String
    ): RegisterResult
    suspend fun signIn(email: String, password: String): SignInResult
    suspend fun verify(): VerifyResult
    suspend fun resendVerification(): VerifyResult
    suspend fun deleteUser(): DeleteUserResult
}