package com.cornucopiacruise.ccl.feature.auth.presentation.welcome

import androidx.lifecycle.ViewModel
import co.touchlab.kermit.Logger
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow

class WelcomeViewModel(logger: Logger) : ViewModel() {
    private val log = logger.withTag("WelcomeViewModel")

    private val _effects = Channel<WelcomeEffect>(Channel.BUFFERED)
    val effects = _effects.receiveAsFlow()

    fun onEvent(event: WelcomeEvent) {
        log.d { "onEvent: $event" }
        when (event) {
            WelcomeEvent.SignInClick -> {
                _effects.trySend(WelcomeEffect.NavigateToSignIn)
            }
            WelcomeEvent.CreateAccountClick -> {
                _effects.trySend(WelcomeEffect.NavigateToRegister)
            }
        }
    }
}