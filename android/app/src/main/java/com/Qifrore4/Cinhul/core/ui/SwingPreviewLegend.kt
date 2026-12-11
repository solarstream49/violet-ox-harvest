package com.Qifrore4.Cinhul.core.ui

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import com.Qifrore4.Cinhul.R
import com.Qifrore4.Cinhul.core.theme.Accent
import com.Qifrore4.Cinhul.core.theme.Danger
import com.Qifrore4.Cinhul.core.theme.Success

@Composable
fun SwingPreviewLegend(
    radius: Int,
    leftBlocked: Boolean,
    rightBlocked: Boolean,
    modifier: Modifier = Modifier
) {
    val textRes = when {
        leftBlocked && rightBlocked -> R.string.clearance_both
        leftBlocked -> R.string.clearance_left
        rightBlocked -> R.string.clearance_right
        else -> R.string.clearance_clear
    }
    val tint = when {
        leftBlocked && rightBlocked -> Danger
        leftBlocked || rightBlocked -> Accent
        else -> Success
    }
    Text(
        text = stringResource(textRes, radius),
        style = MaterialTheme.typography.labelMedium,
        fontSize = 12.sp,
        color = tint,
        textAlign = TextAlign.Center,
        modifier = modifier
            .fillMaxWidth()
            .semantics { liveRegion = LiveRegionMode.Polite }
    )
}
