package com.cornucopiacruise.ccl.feature.core.user.data.repository

import co.touchlab.kermit.Logger
import com.cornucopiacruise.ccl.feature.core.FirestoreCollections
import com.cornucopiacruise.ccl.feature.core.user.data.NewUserDocument
import com.cornucopiacruise.ccl.feature.core.user.domain.repository.UserRepository
import dev.gitlive.firebase.firestore.FirebaseFirestore
import kotlin.coroutines.cancellation.CancellationException

class UserRepositoryImpl(
    logger: Logger,
    private val firestore: FirebaseFirestore
) : UserRepository {
    private val log = logger.withTag("UserRepositoryImpl")

    override suspend fun createPendingProfile(
        uid: String,
        fullName: String,
        email: String
    ): Result<Unit> = try {
        firestore.collection(FirestoreCollections.USERS)
            .document(uid)
            .set(
                NewUserDocument.serializer(),
                NewUserDocument(
                    uid = uid,
                    fullName = fullName.trim(),
                    email = email.trim().lowercase()
                )
            ) { encodeDefaults = true }

        log.i { "pending profile created" }
        Result.success(Unit)
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        log.e(e) { "createPendingProfile failed" }
        Result.failure(e)
    }
}