package com.cornucopiacruise.ccl.feature.auth.data

import co.touchlab.kermit.Logger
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

    override suspend fun register(
        fullName: String,
        email: String,
        password: String
    ): RegisterResult {
        return try {
            val result = firebase.createUserWithEmailAndPassword(email, password)
            val user = result.user ?: throw Exception()

            user.updateProfile(displayName = fullName)
            user.sendEmailVerification()

            RegisterResult.VerificationRequired
        } catch (e: CancellationException) {
            throw e
        } catch (e: FirebaseAuthUserCollisionException) {
            RegisterResult.Failure(RegisterError.EMAIL_ALREADY_IN_USE)
        } catch (e: FirebaseNetworkException) {
            RegisterResult.Failure(RegisterError.NETWORK)
        } catch (e: Exception) {
            RegisterResult.Failure(RegisterError.UNKNOWN)
        }
    }

    override suspend fun signIn(
        email: String,
        password: String
    ): SignInResult {
        return try {
            val result = firebase.signInWithEmailAndPassword(email, password)
            val user = result.user ?: throw Exception()

            return if (user.isEmailVerified) {
                SignInResult.Success
            } else {
                user.sendEmailVerification()
                SignInResult.VerificationRequired
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: FirebaseAuthInvalidCredentialsException) {
            SignInResult.Failure(SignInError.INVALID_CREDENTIALS)
        } catch (e: FirebaseAuthInvalidUserException) {
            SignInResult.Failure(SignInError.INVALID_CREDENTIALS)
        } catch (e: FirebaseNetworkException) {
            SignInResult.Failure(SignInError.NETWORK)
        } catch (e: Exception) {
            SignInResult.Failure(SignInError.UNKNOWN)
        }
    }

    override suspend fun verify(): VerifyResult {
        val user = firebase.currentUser ?: throw Exception()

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
            VerifyResult.Failure(VerifyError.NETWORK)
        } catch (e: Exception) {
            VerifyResult.Failure(VerifyError.UNKNOWN)
        }
    }

    override suspend fun resendVerification(): VerifyResult {
        return try {
            val user = firebase.currentUser ?: throw Exception()
            user.sendEmailVerification()

            VerifyResult.Success
        } catch (e: CancellationException) {
            throw e
        } catch (e: FirebaseTooManyRequestsException) {
            VerifyResult.Failure(VerifyError.TOO_MANY_ATTEMPTS)
        } catch (e: FirebaseNetworkException) {
            VerifyResult.Failure(VerifyError.NETWORK)
        } catch (e: Exception) {
            VerifyResult.Failure(VerifyError.UNKNOWN)
        }
    }

    override suspend fun deleteUser() {
        firebase.currentUser?.delete()
    }
}