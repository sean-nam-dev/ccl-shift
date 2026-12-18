package com.cornucopiacruise.ccl.feature.main.presentation.component

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cclshift.shared.generated.resources.Res
import cclshift.shared.generated.resources.account_pending_approval
import cclshift.shared.generated.resources.we_ll_notify_you
import cclshift.shared.generated.resources.your_account_is_waiting_for_approval
import cclshift.shared.generated.resources.your_registration_was_successful
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

@Composable
fun AccountStatusContent(
    modifier: Modifier,
    iconRes: DrawableResource,
    titleRes: StringResource,
    shortDescriptionRes: StringResource,
    descriptionRes: StringResource,
    statusRes: StringResource,
    warningColor: Color
) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(
                modifier = Modifier.size(40.dp),
                painter = painterResource(iconRes),
                contentDescription = null,
                tint = warningColor
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = stringResource(titleRes),
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = stringResource(shortDescriptionRes),
                fontSize = 18.sp,
                fontWeight = FontWeight.Normal
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = stringResource(descriptionRes),
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = stringResource(statusRes),
                fontSize = 16.sp,
                fontWeight = FontWeight.Normal,
                textAlign = TextAlign.Center,
                color = warningColor
            )
        }
    }
}