package com.Qifrore4.Cinhul.presentation.game

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.unit.dp
import com.Qifrore4.Cinhul.core.theme.Danger
import com.Qifrore4.Cinhul.core.theme.PrimaryLight
import com.Qifrore4.Cinhul.core.theme.TextMuted
import com.Qifrore4.Cinhul.core.ui.StarGlyph

@Composable
fun StrainPips(
    left: Int,
    total: Int,
    description: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.semantics { stateDescription = description },
        horizontalArrangement = Arrangement.spacedBy(3.dp)
    ) {
        for (index in 0 until total) {
            val lit = index < left
            val tint = when {
                !lit -> TextMuted.copy(alpha = 0.45f)
                left == 1 -> Danger
                else -> PrimaryLight
            }
            StarGlyph(color = tint, filled = lit, glyphSize = 14.dp)
        }
    }
}
