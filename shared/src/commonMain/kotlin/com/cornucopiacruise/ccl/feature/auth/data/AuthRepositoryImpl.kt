package com.cornucopiacruise.ccl.feature.auth.data

import co.touchlab.kermit.Logger
import com.cornucopiacruise.ccl.feature.auth.domain.model.DeleteUserError
import com.cornucopiacruise.ccl.feature.auth.domain.model.DeleteUserResult
import com.cornucopiacruise.ccl.feature.auth.domain.model.RegisterError
import com.cornucopiacruise.ccl.feature.auth.domain.model.RegisterResult
import com.cornucopiacruise.ccl.feature.auth.domain.model.SignInError
import com.cornucopiacruise.ccl.feature.auth.domain.model.SignInResult
import com.cornucopiacruise.ccl.feature.auth.domain.model.VerifyError
import com.cornucopiacruise.ccl.feature.auth.domain.model.VerifyResult
import com.cornucopiacruise.ccl.feature.auth.domain.repository.AuthRepository
import dev.gitlive.firebase.FirebaseNetworkException
import dev.gitlive.firebase.FirebaseTooManyRequestsException
import dev.gitlive.firebase.auth.FirebaseAuth
import dev.gitlive.firebase.auth.FirebaseAuthInvalidCredentialsException
import dev.gitlive.firebase.auth.FirebaseAuthInvalidUserException
import dev.gitlive.firebase.auth.FirebaseAuthUserCollisionException
import kotlinx.coroutines.CancellationException

class AuthRepositoryImpl(
    logger: Logger,
    private val firebase: FirebaseAuth
) : AuthRepository {
    private val log = logger.withTag("AuthRepositoryImpl")

    override val currentUserId: String?
        get() = firebase.currentUser?.uid

    override suspend fun register(
        fullName: String,
        email: String,
        password: String
    ): RegisterResult {
        return try {
            val user = firebase.createUserWithEmailAndPassword(email, password).user
                ?: return RegisterResult.Failure(RegisterError.UNKNOWN)

            runSafely("updateProfile") { user.updateProfile(displayName = fullName) }
            runSafely("sendEmailVerification") { user.sendEmailVerification() }

            RegisterResult.VerificationRequired
        } catch (e: CancellationException) {
            throw e
        } catch (e: FirebaseAuthUserCollisionException) {
            log.w(e) { "register: email already in use" }
            RegisterResult.Failure(RegisterError.EMAIL_ALREADY_IN_USE)
        } catch (e: FirebaseNetworkException) {
            log.w(e) { "register: network error" }
            RegisterResult.Failure(RegisterError.NETWORK)
        } catch (e: Exception) {
            log.e(e) { "register: unexpected error" }
            RegisterResult.Failure(RegisterError.UNKNOWN)
        }
    }

    override suspend fun signIn(
        email: String,
        password: String
    ): SignInResult {
        return try {
            val user = firebase.signInWithEmailAndPassword(email, password).user
                ?: return SignInResult.Failure(SignInError.UNKNOWN)

            if (user.isEmailVerified) SignInResult.Success
            else SignInResult.VerificationRequired
        } catch (e: CancellationException) {
            throw e
        } catch (e: FirebaseAuthInvalidCredentialsException) {
            log.w { "signIn: invalid credentials" }
            SignInResult.Failure(SignInError.INVALID_CREDENTIALS)
        } catch (e: FirebaseAuthInvalidUserException) {
            log.w { "signIn: user not found or disabled" }
            SignInResult.Failure(SignInError.INVALID_CREDENTIALS)
        } catch (e: FirebaseNetworkException) {
            log.w(e) { "signIn: network error" }
            SignInResult.Failure(SignInError.NETWORK)
        } catch (e: Exception) {
            log.e(e) { "signIn: unexpected error" }
            SignInResult.Failure(SignInError.UNKNOWN)
        }
    }

    override suspend fun verify(): VerifyResult {
        val user = firebase.currentUser
            ?: return VerifyResult.Failure(VerifyError.UNKNOWN).also {
                log.w { "verify: no current user" }
            }

        if (user.isEmailVerified) return VerifyResult.Success

        return try {
            user.reload()
            val fresh = firebase.currentUser

            if (fresh?.isEmailVerified == true) {
                fresh.getIdToken(true)
                VerifyResult.Success
            } else {
                VerifyResult.Failure(VerifyError.EMAIL_NOT_VERIFIED)
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: FirebaseNetworkException) {
            log.w(e) { "verify: network error" }
            VerifyResult.Failure(VerifyError.NETWORK)
        } catch (e: Exception) {
            log.e(e) { "verify: unexpected error" }
            VerifyResult.Failure(VerifyError.UNKNOWN)
        }
    }

    override suspend fun resendVerification(): VerifyResult {
        return try {
            val user = firebase.currentUser
                ?: return VerifyResult.Failure(VerifyError.UNKNOWN)

            user.sendEmailVerification()
            VerifyResult.Success
        } catch (e: CancellationException) {
            throw e
        } catch (e: FirebaseTooManyRequestsException) {
            log.w { "resendVerification: too many requests" }
            VerifyResult.Failure(VerifyError.TOO_MANY_ATTEMPTS)
        } catch (e: FirebaseNetworkException) {
            log.w(e) { "resendVerification: network error" }
            VerifyResult.Failure(VerifyError.NETWORK)
        } catch (e: Exception) {
            log.e(e) { "resendVerification: unexpected error" }
            VerifyResult.Failure(VerifyError.UNKNOWN)
        }
    }

    override suspend fun deleteUser(): DeleteUserResult {
        return try {
            firebase.currentUser?.delete()
            DeleteUserResult.Success
        } catch (e: FirebaseNetworkException) {
            log.w(e) { "resendVerification: network error" }
            DeleteUserResult.Failure(DeleteUserError.NETWORK)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            log.w(e) { "deleteUser failed, signing out instead" }
            runSafely("signOut") { firebase.signOut() }
            DeleteUserResult.Failure(DeleteUserError.UNKNOWN)
        }
    }

    private suspend fun runSafely(
        action: String,
        block: suspend () -> Unit
    ) {
        try {
            block()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            log.w(e) { "$action failed" }
        }
    }
}