package com.cornucopiacruise.ccl.feature.auth.presentation.verify

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import cclshift.shared.generated.resources.Res
import cclshift.shared.generated.resources.email
import cclshift.shared.generated.resources.email_was_sent
import com.cornucopiacruise.ccl.feature.auth.presentation.component.mapper.messageRes
import org.jetbrains.compose.resources.getString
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
                is VerifyEffect.ShowEmailSent -> snackBarHostState.showSnackbar(getString(Res.string.email_was_sent))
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