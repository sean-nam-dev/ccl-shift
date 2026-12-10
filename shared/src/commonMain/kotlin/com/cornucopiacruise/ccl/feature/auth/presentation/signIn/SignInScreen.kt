package com.cornucopiacruise.ccl.feature.auth.presentation.signIn

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.cornucopiacruise.ccl.feature.auth.presentation.component.mapper.messageRes
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun SignInScreen(
    viewModel: SignInViewModel = koinViewModel(),
    onNavigateBack: () -> Unit
) {
    val state = viewModel.state.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        viewModel.effects.collect { effect ->
            when (effect) {
                is SignInEffect.Back -> onNavigateBack()
                is SignInEffect.ShowError -> snackbarHostState.showSnackbar(effect.error.messageRes())
            }
        }
    }

    SignInUI(
        state = state.value,
        onEvent = viewModel::onEvent,
        snackbarHostState = snackbarHostState
    )
}