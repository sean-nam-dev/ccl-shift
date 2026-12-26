package com.cornucopiacruise.ccl.feature.app.data

import co.touchlab.kermit.Logger
import com.cornucopiacruise.ccl.feature.app.domain.AppState
import com.cornucopiacruise.ccl.feature.app.domain.repository.SessionRepository
import com.cornucopiacruise.ccl.feature.core.user.UserFields
import com.cornucopiacruise.ccl.feature.core.FirestoreCollections
import com.cornucopiacruise.ccl.feature.core.user.data.UserAccessDocument
import com.cornucopiacruise.ccl.feature.core.user.data.dto.UserStatusDto
import com.cornucopiacruise.ccl.feature.core.user.data.toAccess
import com.cornucopiacruise.ccl.feature.core.user.data.toDomain
import com.cornucopiacruise.ccl.feature.core.user.domain.Status
import dev.gitlive.firebase.auth.FirebaseAuth
import dev.gitlive.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

class SessionRepositoryImpl(
    logger: Logger,
    private val firebaseAuth: FirebaseAuth,
    private val firestore: FirebaseFirestore,
    private val appScope: CoroutineScope,
) : SessionRepository {
    private val log = logger.withTag("SessionRepositoryImpl")

    @OptIn(ExperimentalCoroutinesApi::class)
    override fun observeAppState(): Flow<AppState> = authState()
        .flatMapLatest { auth ->
            when (auth) {
                AppState.Auth.Verified -> {
                    val uid = firebaseAuth.currentUser?.uid
                    if (uid == null) flowOf(AppState.Auth.SignedOut)
                    else mainState(uid).onStart<AppState> { emit(AppState.Loading) }
                }
                else -> flowOf(auth)
            }
        }
        .distinctUntilChanged()
        .onEach { state -> log.d { "app state: $state" } }
        .stateIn(appScope, SharingStarted.WhileSubscribed(5_000), AppState.Loading)


    private fun authState(): Flow<AppState.Auth> =
        firebaseAuth.idTokenChanged.map {
            val user = firebaseAuth.currentUser
            when {
                user == null -> AppState.Auth.SignedOut
                user.isEmailVerified -> AppState.Auth.Verified
                else -> AppState.Auth.Unverified
            }
        }.distinctUntilChanged()


    private fun mainState(uid: String): Flow<AppState.Main> =
        firestore.collection(FirestoreCollections.USERS)
            .document(uid)
            .snapshots
            .map { snapShot ->
                if (!snapShot.exists) {
                    AppState.Main.ProfileUnavailable
                } else {
                    val doc = snapShot.data<UserAccessDocument>()
                    when (doc.status.toDomain()) {
                        Status.PENDING -> AppState.Main.Pending
                        Status.ACTIVE -> AppState.Main.Active(doc.toAccess())
                        Status.DISABLED -> AppState.Main.Disabled
                    }
                }
            }
            .catch { e ->
                log.e(e) { "mainState failed" }
                emit(AppState.Main.ProfileUnavailable)
            }
}