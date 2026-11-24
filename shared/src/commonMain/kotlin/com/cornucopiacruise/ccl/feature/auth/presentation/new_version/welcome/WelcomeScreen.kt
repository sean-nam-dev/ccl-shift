package com.cornucopiacruise.ccl.feature.auth.presentation.new_version.welcome

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun WelcomeScreen(
    viewModel: WelcomeViewModel = koinViewModel(),
    onNavigateToSignIn: () -> Unit,
    onNavigateToRegister: () -> Unit
) {
    LaunchedEffect(Unit) {
        viewModel.effects.collect { effect ->
            when (effect) {
                WelcomeEffect.NavigateToSignIn -> onNavigateToSignIn()
                WelcomeEffect.NavigateToRegister -> onNavigateToRegister()
            }
        }
    }

    WelcomeUI(onEvent = viewModel::onEvent)
}