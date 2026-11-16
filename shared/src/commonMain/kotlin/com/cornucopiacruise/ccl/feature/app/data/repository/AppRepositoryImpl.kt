package com.cornucopiacruise.ccl.feature.app.data.repository

import com.cornucopiacruise.ccl.feature.app.domain.user.AuthUser
import com.cornucopiacruise.ccl.feature.app.domain.repository.AppRepository
import dev.gitlive.firebase.auth.FirebaseAuth
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class AppRepositoryImpl(
    private val firebase: FirebaseAuth
) : AppRepository {
    override fun observeUser(): Flow<AuthUser?> =
        firebase.authStateChanged.map { user -> user?.let { AuthUser(it.uid) } }
}