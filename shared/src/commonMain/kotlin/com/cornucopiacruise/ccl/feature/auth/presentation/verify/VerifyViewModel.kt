package com.cornucopiacruise.ccl.feature.auth.presentation.verify

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.touchlab.kermit.Logger
import com.cornucopiacruise.ccl.feature.auth.domain.model.VerifyResult
import com.cornucopiacruise.ccl.feature.auth.domain.usecase.DeleteUserUseCase
import com.cornucopiacruise.ccl.feature.auth.domain.usecase.ResendVerificationUseCase
import com.cornucopiacruise.ccl.feature.auth.domain.usecase.VerifyUseCase
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class VerifyViewModel(
    logger: Logger,
    private val verifyUseCase: VerifyUseCase,
    private val resendVerificationUseCase: ResendVerificationUseCase,
    private val deleteUserUseCase: DeleteUserUseCase
) : ViewModel() {
    private val log = logger.withTag("VerifyViewModel")

    private val _state = MutableStateFlow(VerifyState())
    val state: StateFlow<VerifyState> = _state.asStateFlow()

    private val _effects = Channel<VerifyEffect>(Channel.BUFFERED)
    val effects = _effects.receiveAsFlow()

    fun onEvent(event: VerifyEvent) {
        log.d { "onEvent: ${event::class.simpleName}" }
        when (event) {
            VerifyEvent.VerifyClick -> verify()
            VerifyEvent.ResendVerificationClick -> resend()
            VerifyEvent.Back -> cancelRegistration()
        }
    }

    private fun verify() {
        if (_state.value.isLoading) {
            log.d { "verify ignored: loading" }
            return
        }

        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }

            when (val result = verifyUseCase()) {
                is VerifyResult.Success -> {
                    log.i { "email verified" }
                }
                is VerifyResult.Failure -> {
                    log.d { "verify failed: ${result.error}" }
                    _effects.trySend(VerifyEffect.ShowError(result.error))
                }
            }

            _state.update { it.copy(isLoading = false) }
        }
    }

    private fun resend() {
        if (_state.value.isResending) {
            log.d { "resend ignored: already sending" }
            return
        }

        viewModelScope.launch {
            _state.update { it.copy(isResending = true) }

            when (val result = resendVerificationUseCase()) {
                is VerifyResult.Success -> {
                    log.i { "verification email resent" }
                    _effects.trySend(VerifyEffect.ShowEmailSent)
                }
                is VerifyResult.Failure -> {
                    log.w { "resend failed: ${result.error}" }
                    _effects.trySend(VerifyEffect.ShowError(result.error))
                }
            }

            _state.update { it.copy(isResending = false) }
        }
    }

    private fun cancelRegistration() {
        viewModelScope.launch {
            log.i { "registration cancelled by user" }
            deleteUserUseCase()                         
        }
    }
}