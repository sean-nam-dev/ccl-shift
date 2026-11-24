package com.cornucopiacruise.ccl.feature.core.presentation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.cornucopiacruise.ccl.ui.theme.dimens

@Composable
fun Modifier.setup(paddingValues: PaddingValues): Modifier = this.padding(paddingValues)
    .fillMaxSize()
    .imePadding()
    .padding(MaterialTheme.dimens.screenPadding)
