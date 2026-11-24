package com.cornucopiacruise.ccl.feature.auth.presentation.verification

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.touchlab.kermit.Logger
import com.cornucopiacruise.ccl.feature.auth.domain.model.AuthResult
import com.cornucopiacruise.ccl.feature.auth.domain.usecase.ResendVerificationUseCase
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class VerificationViewModel(
    logger: Logger,
    private val resendVerificationUseCase: ResendVerificationUseCase
) : ViewModel() {
    private val log = logger.withTag("VerificationViewModel")

    private val _state = MutableStateFlow(VerificationState())
    val state = _state.asStateFlow()

    private val _effects = Channel<VerificationEffect>(Channel.BUFFERED)
    val effects = _effects.receiveAsFlow()

    fun onEvent(event: VerificationEvent) {
        when (event) {
            VerificationEvent.Back ->
                _effects.trySend(VerificationEffect.NavigateToRegister)
            VerificationEvent.VerifyClick ->
                verify()
        }
    }

    private fun verify() {
        log.d { "Verify action received" }

        log.i { "Loading started" }
        _state.update { it.copy(isLoading = true) }

        viewModelScope.launch {
            val result = resendVerificationUseCase()

            log.i { "Loading finished" }
            _state.update { it.copy(isLoading = false) }

            when (result) {
                is AuthResult.Success -> {
                    log.i { "Success" }
                    _effects.trySend(VerificationEffect.NavigateToHome)
                }
                is AuthResult.Failure -> {
                    log.w { "Failed with ${result.reason}" }
                    _effects.trySend(VerificationEffect.ShowVerificationError(result.reason))
                }
                is AuthResult.VerificationRequired -> {
                    log.a { "Unexpected behavior" }
                }
            }
        }
    }
}