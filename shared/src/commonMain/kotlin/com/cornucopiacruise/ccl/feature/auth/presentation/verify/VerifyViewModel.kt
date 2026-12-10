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
        when (event) {
            VerifyEvent.VerifyClick ->
                verify()
            VerifyEvent.ResendVerificationClick ->
                viewModelScope.launch { resendVerificationUseCase() }
            VerifyEvent.Back ->
                viewModelScope.launch { deleteUserUseCase() }

        }
    }

    private fun verify() {
        if (_state.value.isLoading) return

        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }

            when (val result = verifyUseCase()) {
                is VerifyResult.Success ->
                    Unit
                is VerifyResult.Failure ->
                    _effects.trySend(VerifyEffect.ShowError(result.error))
            }

            _state.update { it.copy(isLoading = false) }
        }
    }
}