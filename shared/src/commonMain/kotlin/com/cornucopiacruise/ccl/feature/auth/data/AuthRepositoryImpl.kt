package com.cornucopiacruise.ccl.feature.auth.data

import co.touchlab.kermit.Logger
import com.cornucopiacruise.ccl.feature.auth.domain.exception.AuthException
import com.cornucopiacruise.ccl.feature.auth.domain.model.AuthError
import com.cornucopiacruise.ccl.feature.auth.domain.model.AuthResult
import com.cornucopiacruise.ccl.feature.auth.domain.repository.AuthRepository
import dev.gitlive.firebase.FirebaseNetworkException
import dev.gitlive.firebase.auth.FirebaseAuth
import dev.gitlive.firebase.auth.FirebaseAuthInvalidCredentialsException
import dev.gitlive.firebase.auth.FirebaseAuthInvalidUserException
import dev.gitlive.firebase.auth.FirebaseAuthUserCollisionException
import kotlinx.coroutines.CancellationException

class AuthRepositoryImpl(
    private val firebase: FirebaseAuth,
    logger: Logger
) : AuthRepository {
    private val log = logger.withTag("AuthRepositoryImpl")

    override suspend fun register(
        fullName: String,
        email: String,
        password: String
    ): AuthResult {
        runCatching {

        }
        log.d { "Register action requested" }
        return try {
            log.d { "User creation started" }

            val result = firebase.createUserWithEmailAndPassword(email, password)
            val user = result.user ?: throw AuthException.UserDoesNotExist()

            user.updateProfile(displayName = fullName)
            user.sendEmailVerification()

            log.i { "Success" }

            AuthResult.VerificationRequired
        } catch (e: CancellationException) {
            throw e
        }  catch (e: AuthException.UserDoesNotExist) {
            log.w(e) { e.message }
            AuthResult.Failure(AuthError.USER_DOES_NOT_EXIST)
        } catch (e: FirebaseAuthUserCollisionException) {
            log.w(e) { "Failed with email already in use" }
            AuthResult.Failure(AuthError.EMAIL_ALREADY_IN_USE)
        } catch (e: FirebaseNetworkException) {
            log.w(e) { "Failed with network" }
            AuthResult.Failure(AuthError.NETWORK)
        } catch (e: Exception) {
            log.e(e) { "Failed with unknown" }
            AuthResult.Failure(AuthError.UNKNOWN)
        }
    }

    override suspend fun login(
        email: String,
        password: String
    ): AuthResult {
        log.d { "Login action requested" }
        return try {

            log.d { "Sign in started" }
            val result = firebase.signInWithEmailAndPassword(email, password)

            log.d { "User check started" }
            val user = result.user ?: throw AuthException.UserDoesNotExist()
            log.i { "Success" }

            if (user.isEmailVerified) {
                log.i { "Success" }
                AuthResult.Success
            } else {
                throw AuthException.EmailIsNotVerified()
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: AuthException.UserDoesNotExist) {
            log.w(e) { e.message }
            AuthResult.Failure(AuthError.USER_DOES_NOT_EXIST)
        } catch (e: AuthException.EmailIsNotVerified) {
            log.w(e) { e.message }
            AuthResult.Failure(AuthError.EMAIL_IS_NOT_VERIFIED)
        } catch (e: FirebaseAuthInvalidCredentialsException) {
            log.w(e) { "Failed with invalid credentials" }
            AuthResult.Failure(AuthError.INVALID_CREDENTIALS)
        } catch (e: FirebaseAuthInvalidUserException) {
            log.w(e) { "Failed with invalid user" }
            AuthResult.Failure(AuthError.INVALID_CREDENTIALS)
        } catch (e: FirebaseNetworkException) {
            log.w(e) { "Failed with network" }
            AuthResult.Failure(AuthError.NETWORK)
        } catch (e: Exception) {
            log.e(e) { "Failed with unknown" }
            AuthResult.Failure(AuthError.UNKNOWN)
        }
    }

    override suspend fun resendVerification(): AuthResult {
        log.d { "Resend action requested" }
        return try {
            log.d { "User check started" }
            val user = firebase.currentUser ?: throw AuthException.UserDoesNotExist()
            log.i { "Success" }

            log.d { "Sending email verification" }
            user.sendEmailVerification()
            log.i { "Success" }

            AuthResult.VerificationRequired
        } catch (e: CancellationException) {
            throw e
        } catch (e: AuthException.UserDoesNotExist) {
            log.w(e) { e.message }
            AuthResult.Failure(AuthError.USER_DOES_NOT_EXIST)
        } catch (e: FirebaseNetworkException) {
            log.w(e) { "Failed with network" }
            AuthResult.Failure(AuthError.NETWORK)
        } catch (e: Exception) {
            log.e(e) { "Failed with unknown" }
            AuthResult.Failure(AuthError.UNKNOWN)
        }
    }
}