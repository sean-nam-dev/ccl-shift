package com.cornucopiacruise.ccl.feature.auth.presentation.verification

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import cclshift.shared.generated.resources.Res
import cclshift.shared.generated.resources.i_verified_my_email
import cclshift.shared.generated.resources.ic_round_arrow_back_24
import cclshift.shared.generated.resources.resend_verification_to
import com.cornucopiacruise.ccl.ui.theme.dimens
import com.cornucopiacruise.ccl.feature.auth.presentation.component.AppOutlinedButton
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

@Composable
fun VerificationUI(
    state: VerificationState,
    snackBarHostState: SnackbarHostState,
    onEvent: (VerificationEvent) -> Unit
) {
    Scaffold(
        snackbarHost = {
            SnackbarHost(
                hostState = snackBarHostState,
                modifier = Modifier.imePadding()
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier.padding(paddingValues)
                .fillMaxSize()
                .imePadding()
                .padding(MaterialTheme.dimens.screenPadding)
        ) {
            IconButton(onClick = { onEvent(VerificationEvent.Back) }) {
                Icon(
                    painter = painterResource(Res.drawable.ic_round_arrow_back_24),
                    contentDescription = null
                )
            }

            if (state.isLoading) {
                CircularProgressIndicator()
            } else {
                TextButton(
                    onClick = {}
                ) {
                    Text(
                        text = stringResource(Res.string.i_verified_my_email)
                    )
                }
            }

            if (state.isLoading) {
                CircularProgressIndicator()
            } else {
                AppOutlinedButton(
                    modifier = Modifier.fillMaxWidth(),
                    contentText = stringResource(Res.string.resend_verification_to),
                    onClick = { onEvent(VerificationEvent.VerifyClick) }
                )
            }
        }
    }
}