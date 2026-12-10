package com.cornucopiacruise.ccl.feature.auth.presentation.verify

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import cclshift.shared.generated.resources.Res
import cclshift.shared.generated.resources.back
import cclshift.shared.generated.resources.done
import cclshift.shared.generated.resources.resend_verification
import cclshift.shared.generated.resources.you_have_to
import com.cornucopiacruise.ccl.feature.auth.presentation.component.AuthNavigation
import com.cornucopiacruise.ccl.feature.auth.presentation.component.AuthNavigationItem
import com.cornucopiacruise.ccl.feature.core.presentation.setup
import com.cornucopiacruise.ccl.feature.core.presentation.PreviewScaffold
import com.cornucopiacruise.ccl.ui.theme.dimens
import org.jetbrains.compose.resources.stringResource

@Composable
fun VerifyUI(
    state: VerifyState,
    onEvent: (VerifyEvent) -> Unit,
    snackBarHostState: SnackbarHostState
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
            modifier = Modifier.setup(paddingValues),
            verticalArrangement = Arrangement.SpaceAround
        ) {
            Spacer(modifier = Modifier.size(1.dp))

            Column(
                verticalArrangement = Arrangement.spacedBy(MaterialTheme.dimens.spaceXL)
            ) {
                if (state.isLoading) {
                    CircularProgressIndicator()
                } else {
                    Text(
                        text = stringResource(Res.string.you_have_to)
                    )

                    TextButton(
                        onClick = { onEvent(VerifyEvent.ResendVerificationClick) }
                    ) {
                        Text(
                            text = stringResource(Res.string.resend_verification)
                        )
                    }
                }
            }

            AuthNavigation(
                next = AuthNavigationItem(
                    text = stringResource(Res.string.done),
                    action = { onEvent(VerifyEvent.VerifyClick) }
                ),
                back = AuthNavigationItem(
                    text = stringResource(Res.string.back),
                    action = { onEvent(VerifyEvent.Back) }
                )
            )
        }
    }
}

@Preview
@Composable
private fun VerifyUIPreview() {
    PreviewScaffold {
        VerifyUI(
            state = VerifyState(),
            onEvent = {},
            snackBarHostState = SnackbarHostState()
        )
    }
}