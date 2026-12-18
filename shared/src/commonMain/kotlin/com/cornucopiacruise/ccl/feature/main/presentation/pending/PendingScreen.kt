package com.cornucopiacruise.ccl.feature.main.presentation.pending

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cclshift.shared.generated.resources.Res
import cclshift.shared.generated.resources.account_pending_approval
import cclshift.shared.generated.resources.email
import cclshift.shared.generated.resources.ic_round_access_time_24
import cclshift.shared.generated.resources.we_ll_notify_you
import cclshift.shared.generated.resources.your_account_is_waiting_for_approval
import cclshift.shared.generated.resources.your_registration_was_successful
import com.cornucopiacruise.ccl.feature.core.presentation.PreviewScaffold
import com.cornucopiacruise.ccl.feature.core.presentation.setup
import com.cornucopiacruise.ccl.feature.main.presentation.component.AccountStatusContent
import com.cornucopiacruise.ccl.ui.theme.Dimens
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

@Composable
fun PendingScreen() {
    Scaffold { paddingValues ->
        AccountStatusContent(
            modifier = Modifier.setup(paddingValues),
            iconRes = Res.drawable.ic_round_access_time_24,
            titleRes = Res.string.account_pending_approval,
            shortDescriptionRes = Res.string.your_registration_was_successful,
            descriptionRes = Res.string.your_account_is_waiting_for_approval,
            statusRes = Res.string.we_ll_notify_you,
            warningColor = Color.Black
        )
    }
}

@Preview
@Composable
private fun PendingScreenPreview() {
    MaterialTheme {
        PendingScreen()
    }
}