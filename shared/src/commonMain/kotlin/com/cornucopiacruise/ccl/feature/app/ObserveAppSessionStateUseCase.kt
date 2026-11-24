package com.cornucopiacruise.ccl.feature.app

import com.cornucopiacruise.ccl.feature.core.session.domain.AppSessionState
import com.cornucopiacruise.ccl.feature.core.session.domain.AuthState
import com.cornucopiacruise.ccl.feature.core.session.domain.repository.SessionRepository
import com.cornucopiacruise.ccl.feature.core.user.domain.repository.UserRepository
import com.cornucopiacruise.ccl.feature.core.user.domain.UserStatus
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map

class ObserveAppSessionStateUseCase(
    private val sessionRepository: SessionRepository,
    private val userRepository: UserRepository
) {
    @OptIn(ExperimentalCoroutinesApi::class)
    operator fun invoke(): Flow<AppSessionState> =
        sessionRepository.observeAuthState().flatMapLatest { auth ->
            when (auth) {
                is AuthState.SignedOut ->
                    flowOf(AppSessionState.SignedOut)
                is AuthState.EmailNotVerified ->
                    flowOf(AppSessionState.EmailNotVerified(auth.email))
                is AuthState.Verified -> observeProfile(auth.uid)
            }
        }

    private fun observeProfile(uid: String): Flow<AppSessionState> =
        userRepository.observeStatus(uid)
            .map { status ->
                when (status) {
                    null -> AppSessionState.Loading
                    UserStatus.PENDING -> AppSessionState.Pending
                    UserStatus.ACTIVE -> AppSessionState.Active
                    UserStatus.DISABLED -> AppSessionState.Disabled
                }
            }
            .catch { emit(AppSessionState.ProfileUnavailable) }
}