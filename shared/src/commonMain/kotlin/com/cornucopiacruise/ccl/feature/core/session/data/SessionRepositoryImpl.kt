package com.cornucopiacruise.ccl.feature.core.session.data

import co.touchlab.kermit.Logger
import com.cornucopiacruise.ccl.feature.core.session.domain.AuthState
import com.cornucopiacruise.ccl.feature.core.session.domain.repository.SessionRepository
import dev.gitlive.firebase.auth.FirebaseAuth
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.onStart

class SessionRepositoryImpl(
    private val firebase: FirebaseAuth,
    logger: Logger
) : SessionRepository {
    private val refreshTrigger = MutableSharedFlow<Unit>(extraBufferCapacity = 1)

    override fun observeAuthState(): Flow<AuthState> = combine(
            firebase.authStateChanged,
            refreshTrigger.onStart { emit(Unit) }
        ) { _, _, ->
            readAuthState()
        }.distinctUntilChanged()

    override suspend fun reload(): Result<Boolean> = try {
        firebase.currentUser?.reload()
        refreshTrigger.tryEmit(Unit)
        Result.success(firebase.currentUser?.isEmailVerified == true)
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        Result.failure(e)
    }

    override suspend fun logout() {
        try {
            firebase.signOut()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            // log
        }
    }

    private fun readAuthState(): AuthState {
        val user = firebase.currentUser

        return when {
            user == null -> AuthState.SignedOut
            user.isEmailVerified -> AuthState.Verified(user.uid)
            else -> AuthState.EmailNotVerified(user.email.orEmpty())
        }
    }
}