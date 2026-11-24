package com.cornucopiacruise.ccl.feature.core.user.data.repository

import co.touchlab.kermit.Logger
import com.cornucopiacruise.ccl.feature.core.FirestoreCollections
import com.cornucopiacruise.ccl.feature.core.user.data.UserStatusDto
import com.cornucopiacruise.ccl.feature.core.user.data.toDomain
import com.cornucopiacruise.ccl.feature.core.user.domain.repository.UserRepository
import com.cornucopiacruise.ccl.feature.core.user.domain.UserStatus
import dev.gitlive.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onCompletion

class UserRepositoryImpl(
    private val firestore: FirebaseFirestore,
    logger: Logger
) : UserRepository {
    private val log = logger.withTag("UserRepositoryImpl")

    override suspend fun createPendingProfile(
        uid: String,
        fullName: String,
        email: String
    ): Result<Unit> {
        return Result.success(Unit)
    }

    override fun observeStatus(uid: String): Flow<UserStatus?> =
        firestore.collection(FirestoreCollections.USERS)
            .document(uid)
            .snapshots
            .map { snapshot ->
                log.d { "Document exists: ${snapshot.exists}" }
                log.d { "Requested UID: $uid" }
                log.d { "Status: ${snapshot.get<String>("status")}" }
                log.d { "Document data: ${snapshot.data<Map<String, Any?>>()}" }

                if (!snapshot.exists) {
                    null
                } else {
                    snapshot.get<String>("status").let { UserStatusDto("xwuFaDvdujYsl5a6wSbsIbKXScF2").toDomain() }
                }
            }
}