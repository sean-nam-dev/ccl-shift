package com.cornucopiacruise.ccl.feature.core.session.data

import co.touchlab.kermit.Logger
import com.cornucopiacruise.ccl.feature.core.session.domain.AuthState
import com.cornucopiacruise.ccl.feature.core.session.domain.SessionRepository
import dev.gitlive.firebase.auth.FirebaseAuth
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach

class SessionRepositoryImpl(
    logger: Logger,
    private val firebase: FirebaseAuth
) : SessionRepository {
    private val log = logger.withTag("SessionRepositoryImpl")

    override fun observeAuthState(): Flow<AuthState> =
        firebase.idTokenChanged
            .map {
                val user = firebase.currentUser
                when {
                    user == null -> AuthState.SignedOut
                    user.isEmailVerified -> AuthState.Verified
                    else -> AuthState.Unverified
                }
            }
            .distinctUntilChanged()
            .onEach { state -> log.d { "auth state: $state" } }


    override val currentEmail: String?
        get() = firebase.currentUser?.email

    override suspend fun signOut() {
        try {
            firebase.signOut()
            log.i { "signed out" }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            log.e(e) { "signOut failed" }
        }
    }
}