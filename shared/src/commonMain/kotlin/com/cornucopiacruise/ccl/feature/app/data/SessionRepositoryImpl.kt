package com.cornucopiacruise.ccl.feature.app.data

import co.touchlab.kermit.Logger
import com.cornucopiacruise.ccl.feature.app.domain.AppState
import com.cornucopiacruise.ccl.feature.app.domain.repository.SessionRepository
import com.cornucopiacruise.ccl.feature.core.FirestoreCollections
import com.cornucopiacruise.ccl.feature.core.user.data.UserStatusDto
import com.cornucopiacruise.ccl.feature.core.user.data.toDomain
import com.cornucopiacruise.ccl.feature.core.user.domain.UserStatus
import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.app
import dev.gitlive.firebase.auth.FirebaseAuth
import dev.gitlive.firebase.firestore.FirebaseFirestore
import dev.gitlive.firebase.firestore.Source
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
internal data class UserStatusDocument(
    @SerialName("status") val status: UserStatusDto
)

class SessionRepositoryImpl(
    logger: Logger,
    private val firebaseAuth: FirebaseAuth,
    private val firestore: FirebaseFirestore
) : SessionRepository {
    private val log = logger.withTag("SessionRepositoryImpl")

    @OptIn(ExperimentalCoroutinesApi::class)
    override fun observeAppState(): Flow<AppState> =
        authState().flatMapLatest { auth ->
            when (auth) {
                AppState.Auth.Verified -> {
                    val uid = firebaseAuth.currentUser?.uid
                    if (uid == null) flowOf(AppState.Auth.SignedOut)
                    else mainState(uid).onStart<AppState> { emit(AppState.Loading) }
                }
                else -> flowOf(auth)
            }
        }.distinctUntilChanged()


    private fun authState(): Flow<AppState.Auth> =
        firebaseAuth.idTokenChanged.map {
            val user = firebaseAuth.currentUser
            when {
                user == null -> AppState.Auth.SignedOut
                user.isEmailVerified -> AppState.Auth.Verified
                else -> AppState.Auth.Unverified
            }
        }.distinctUntilChanged().onEach { state -> log.d { "auth state: $state" } }


    private fun mainState(uid: String): Flow<AppState.Main> =
        firestore.collection(FirestoreCollections.USERS)
            .document(uid)
            .snapshots
            .map { snapShot ->
                if (!snapShot.exists) {
                    AppState.Main.ProfileUnavailable
                } else {
                    when (snapShot.data<UserStatusDocument>().status.toDomain()) {
                        UserStatus.PENDING -> AppState.Main.Pending
                        UserStatus.ACTIVE -> AppState.Main.Active
                        UserStatus.DISABLED -> AppState.Main.Disabled
                    }
                }
            }
            .catch { e ->
                log.e(e) { "mainState failed" }
                emit(AppState.Main.ProfileUnavailable)
            }
}