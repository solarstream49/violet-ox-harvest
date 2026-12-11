package com.Qifrore4.Cinhul.presentation.fields

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.Qifrore4.Cinhul.R
import com.Qifrore4.Cinhul.core.di.ServiceLocator
import com.Qifrore4.Cinhul.core.theme.Accent
import com.Qifrore4.Cinhul.core.theme.BgDeep
import com.Qifrore4.Cinhul.core.theme.BgRaised
import com.Qifrore4.Cinhul.core.theme.Hairline
import com.Qifrore4.Cinhul.core.theme.Primary
import com.Qifrore4.Cinhul.core.theme.PrimaryLight
import com.Qifrore4.Cinhul.core.theme.SplashLow
import com.Qifrore4.Cinhul.core.theme.TextMuted
import com.Qifrore4.Cinhul.core.theme.TextPrimary
import com.Qifrore4.Cinhul.core.theme.TextSecondary
import com.Qifrore4.Cinhul.core.ui.FurrowBackground
import com.Qifrore4.Cinhul.core.ui.GlassSurface
import com.Qifrore4.Cinhul.core.ui.LockGlyph
import com.Qifrore4.Cinhul.core.ui.ScreenHeader
import com.Qifrore4.Cinhul.core.ui.SecondaryButton

@Composable
fun FieldSelectPanel(onMenu: () -> Unit) {
    val fieldsViewModel: FieldSelectViewModel = viewModel(factory = ServiceLocator.viewModelFactory)
    val state by fieldsViewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        fieldsViewModel.refresh()
    }

    Box(modifier = Modifier.fillMaxSize()) {
        FurrowBackground(
            imageAlpha = 0.30f,
            washColors = listOf(
                BgDeep.copy(alpha = 0.94f),
                SplashLow.copy(alpha = 0.90f),
                BgDeep.copy(alpha = 0.96f)
            ),
            furrowAlpha = 0.09f,
            bloom = PrimaryLight,
            bloomCenter = 0.3f,
            bloomAlpha = 0.12f
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
        ) {
            ScreenHeader(
                title = stringResource(R.string.fields_title),
                subtitle = stringResource(R.string.fields_subtitle)
            )
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(horizontal = 18.dp, vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                for (rowIndex in 0 until 3) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        for (columnIndex in 0 until 2) {
                            val position = rowIndex * 2 + columnIndex
                            val card = state.cards.getOrNull(position)
                            if (card != null) {
                                FieldCard(
                                    card = card,
                                    onSelect = { fieldsViewModel.select(card.spec.index) },
                                    modifier = Modifier.weight(1f)
                                )
                            } else {
                                Spacer(modifier = Modifier.weight(1f))
                            }
                        }
                    }
                }
                if (state.noticeIndex > 0) {
                    Text(
                        text = stringResource(R.string.locked_field, state.noticeIndex),
                        style = MaterialTheme.typography.bodySmall,
                        color = Accent,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
            SecondaryButton(
                text = stringResource(R.string.menu),
                onClick = onMenu,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp)
                    .padding(bottom = 18.dp)
            )
        }
    }
}

@Composable
private fun FieldCard(
    card: FieldCardState,
    onSelect: () -> Unit,
    modifier: Modifier = Modifier
) {
    val selectedText = stringResource(R.string.sd_selected)
    val lockedText = stringResource(R.string.sd_locked)
    val accent = when {
        !card.unlocked -> TextMuted
        card.selected -> PrimaryLight
        else -> Primary
    }
    GlassSurface(
        modifier = modifier
            .height(118.dp)
            .clickable { onSelect() }
            .semantics {
                stateDescription = if (!card.unlocked) lockedText else selectedText
            },
        shape = RoundedCornerShape(16.dp),
        fill = BgRaised.copy(alpha = if (card.selected) 0.96f else 0.86f),
        border = if (card.selected) accent else Hairline,
        borderWidth = if (card.selected) 2.dp else 1.dp,
        elevation = 10.dp,
        glow = accent
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 12.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(R.string.field_index, card.spec.index + 1),
                    style = MaterialTheme.typography.labelSmall,
                    color = accent
                )
                if (!card.unlocked) {
                    LockGlyph(color = TextMuted, glyphSize = 16.dp)
                }
            }
            Text(
                text = stringResource(card.spec.nameRes),
                style = MaterialTheme.typography.titleSmall,
                fontSize = 14.sp,
                color = if (card.unlocked) TextPrimary else TextMuted
            )
            Text(
                text = stringResource(
                    R.string.field_card,
                    card.spec.plots,
                    card.spec.hedges,
                    card.spec.trips
                ),
                style = MaterialTheme.typography.labelSmall,
                fontSize = 9.sp,
                color = TextSecondary
            )
            if (card.best > 0) {
                Text(
                    text = stringResource(R.string.best_line, card.best),
                    style = MaterialTheme.typography.labelSmall,
                    fontSize = 9.sp,
                    color = Accent
                )
            }
        }
    }
}
