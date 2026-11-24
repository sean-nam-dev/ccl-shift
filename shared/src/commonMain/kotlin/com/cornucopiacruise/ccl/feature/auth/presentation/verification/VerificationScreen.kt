package com.cornucopiacruise.ccl.feature.auth.presentation.verification

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.cornucopiacruise.ccl.feature.auth.presentation.component.messageRes
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.getString
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun VerificationScreen(
    viewModel: VerificationViewModel = koinViewModel(),
    email: String,
    onNavigateToRegister: () -> Unit = {},
    onNavigateToHome: () -> Unit = {}
) {
    val state = viewModel.state.collectAsStateWithLifecycle()
    val snackBarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        viewModel.effects.collect { effect ->
            when (effect) {
                is VerificationEffect.NavigateToRegister -> onNavigateToRegister()
                is VerificationEffect.NavigateToHome -> onNavigateToHome()
                is VerificationEffect.ShowVerificationError -> {
                    val message = getString(effect.error.messageRes())
                    snackBarHostState.showSnackbar(message)
                }
            }
        }
    }

    VerificationUI(
        state = state.value,
        snackBarHostState = snackBarHostState,
        onEvent = viewModel::onEvent
    )
}