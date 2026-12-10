package com.cornucopiacruise.ccl.feature.auth.presentation.register

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.touchlab.kermit.Logger
import com.cornucopiacruise.ccl.feature.auth.domain.model.RegisterResult
import com.cornucopiacruise.ccl.feature.auth.domain.usecase.RegisterUseCase
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class RegisterViewModel(
    logger: Logger,
    private val registerUseCase: RegisterUseCase
) : ViewModel() {
    private val log = logger.withTag("RegisterViewModel")

    private val _state = MutableStateFlow(RegisterState())
    val state: StateFlow<RegisterState> = _state.asStateFlow()

    private val _effects = Channel<RegisterEffect>(Channel.BUFFERED)
    val effects = _effects.receiveAsFlow()

    fun onEvent(event: RegisterEvent) {
        when (event) {
            is RegisterEvent.FullName ->
                _state.update { it.copy(fullName = event.newName, fullNameError = null) }
            is RegisterEvent.ClearFullName ->
                _state.update { it.copy(fullName = "", fullNameError = null) }
            is RegisterEvent.EmailChange ->
                _state.update { it.copy(email = event.newEmail, emailError = null) }
            is RegisterEvent.ClearEmail ->
                _state.update { it.copy(email = "", emailError = null) }
            is RegisterEvent.PasswordChange ->
                _state.update { it.copy(password = event.newPassword, passwordError = null) }
            is RegisterEvent.TogglePasswordVisibility ->
                _state.update { it.copy(isPasswordVisible = !it.isPasswordVisible) }
            is RegisterEvent.RegisterClick ->
                register()
            is RegisterEvent.BackClick ->
                _effects.trySend(RegisterEffect.Back)
        }
    }

    private fun register() {
        if (_state.value.isLoading || _state.value.hasErrors()) return

        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }

            _state.update { it.validate() }

            val result = registerUseCase(
                fullName = _state.value.fullName,
                email = _state.value.email,
                password = _state.value.password
            )

            when (result) {
                is RegisterResult.Failure ->
                    _effects.trySend(RegisterEffect.ShowError(result.error))
                is RegisterResult.VerificationRequired ->
                    Unit
            }

            _state.update { it.copy(isLoading = false) }
        }
    }
}