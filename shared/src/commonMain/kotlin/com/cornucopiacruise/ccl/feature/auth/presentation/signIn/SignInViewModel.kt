package com.cornucopiacruise.ccl.feature.auth.presentation.signIn

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.touchlab.kermit.Logger
import com.cornucopiacruise.ccl.feature.auth.domain.model.SignInResult
import com.cornucopiacruise.ccl.feature.auth.domain.usecase.SignInUseCase
import com.cornucopiacruise.ccl.feature.core.util.validateEmail
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class SignInViewModel(
    logger: Logger,
    private val signInUseCase: SignInUseCase
) : ViewModel() {
    private val log = logger.withTag("SignInViewModel")

    private val _state = MutableStateFlow(SignInState())
    val state: StateFlow<SignInState> = _state.asStateFlow()

    private val _effects = Channel<SignInEffect>(capacity = Channel.BUFFERED)
    val effects = _effects.receiveAsFlow()

    fun onEvent(event: SignInEvent) {
        log.d { "onEvent: ${event::class.simpleName}" }
        when (event) {
            is SignInEvent.EmailChange ->
                _state.update { it.copy(email = event.email, emailError = null) }
            is SignInEvent.EmailClear ->
                _state.update { it.copy(email = "", emailError = null) }
            is SignInEvent.PasswordChange ->
                _state.update { it.copy(password = event.password) }
            is SignInEvent.TogglePasswordVisibility ->
                _state.update { it.copy(isPasswordVisible = !it.isPasswordVisible) }
            is SignInEvent.SignInClick ->
                signIn()
            is SignInEvent.BackClick ->
                _effects.trySend(SignInEffect.Back)
        }
    }

    private fun signIn() {
        if (_state.value.isLoading) {
            log.d { "signIn ignored: already loading" }
            return
        }

        if (hasEmailError()) {
            log.d { "signIn blocked by validation: ${_state.value.emailError}" }
            return
        }

        viewModelScope.launch {
            log.d { "signIn: started" }
            _state.update { it.copy(isLoading = true) }

            val result = signInUseCase(
                email = _state.value.email,
                password = _state.value.password
            )

            when (result) {
                is SignInResult.Success -> {
                    log.i { "signIn: success" }
                }
                is SignInResult.VerificationRequired -> {
                    log.i { "signIn: success, email verification required" }
                }
                is SignInResult.Failure -> {
                    log.w { "signIn failed: ${result.error}" }
                    _effects.trySend(SignInEffect.ShowError(result.error))
                }
            }

            _state.update { it.copy(isLoading = false) }
        }
    }

    private fun hasEmailError(): Boolean {
        val trimmedEmail = _state.value.email.trim()
        val result = validateEmail(trimmedEmail)

        _state.update {
            it.copy(
                email = trimmedEmail,
                emailError = result
            )
        }

        return result != null
    }
}