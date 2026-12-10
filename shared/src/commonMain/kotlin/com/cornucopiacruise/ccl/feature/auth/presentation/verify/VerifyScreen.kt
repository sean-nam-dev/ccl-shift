package com.cornucopiacruise.ccl.feature.auth.presentation.verify

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.cornucopiacruise.ccl.feature.auth.presentation.component.mapper.messageRes
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun VerifyScreen(
    viewModel: VerifyViewModel = koinViewModel()
) {
    val state = viewModel.state.collectAsStateWithLifecycle()
    val snackBarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        viewModel.effects.collect { effect ->
            when (effect) {
                is VerifyEffect.ShowError -> snackBarHostState.showSnackbar(effect.error.messageRes())
            }
        }
    }

    VerifyUI(
        state = state.value,
        onEvent = viewModel::onEvent,
        snackBarHostState = snackBarHostState
    )
}