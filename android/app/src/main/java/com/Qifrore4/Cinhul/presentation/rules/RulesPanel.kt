package com.Qifrore4.Cinhul.presentation.rules

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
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
import com.Qifrore4.Cinhul.core.theme.Danger
import com.Qifrore4.Cinhul.core.theme.Hairline
import com.Qifrore4.Cinhul.core.theme.Primary
import com.Qifrore4.Cinhul.core.theme.PrimaryLight
import com.Qifrore4.Cinhul.core.theme.SplashLow
import com.Qifrore4.Cinhul.core.theme.SurfaceAlt
import com.Qifrore4.Cinhul.core.theme.TextPrimary
import com.Qifrore4.Cinhul.core.theme.TextSecondary
import com.Qifrore4.Cinhul.core.ui.FurrowBackground
import com.Qifrore4.Cinhul.core.ui.GlassSurface
import com.Qifrore4.Cinhul.core.ui.ScreenHeader
import com.Qifrore4.Cinhul.core.ui.SecondaryButton
import com.Qifrore4.Cinhul.domain.model.Difficulty

@Composable
fun RulesPanel(onMenu: () -> Unit) {
    val rulesViewModel: RulesViewModel = viewModel(factory = ServiceLocator.viewModelFactory)
    val state by rulesViewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        rulesViewModel.refresh()
    }

    Box(modifier = Modifier.fillMaxSize()) {
        FurrowBackground(
            imageAlpha = 0.28f,
            washColors = listOf(
                BgDeep.copy(alpha = 0.95f),
                SplashLow.copy(alpha = 0.90f),
                BgDeep.copy(alpha = 0.97f)
            ),
            furrowAlpha = 0.09f,
            bloom = Primary,
            bloomCenter = 0.3f,
            bloomAlpha = 0.12f
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
        ) {
            ScreenHeader(
                title = stringResource(R.string.rules_title),
                subtitle = stringResource(R.string.rules_subtitle)
            )
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(horizontal = 18.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                RuleCard(
                    titleRes = R.string.rule_1_title,
                    bodyRes = R.string.rule_1_body,
                    radius = 1,
                    spriteRes = R.drawable.sprite_1,
                    accent = PrimaryLight
                )
                RuleCard(
                    titleRes = R.string.rule_2_title,
                    bodyRes = R.string.rule_2_body,
                    radius = 2,
                    spriteRes = R.drawable.sprite_2,
                    accent = Accent
                )
                RuleCard(
                    titleRes = R.string.rule_3_title,
                    bodyRes = R.string.rule_3_body,
                    radius = 3,
                    spriteRes = R.drawable.sprite_5,
                    accent = Danger
                )
                RuleCard(
                    titleRes = R.string.rule_4_title,
                    bodyRes = R.string.rule_4_body,
                    radius = 1,
                    spriteRes = R.drawable.sprite_3,
                    accent = Primary
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = stringResource(R.string.difficulty_title),
                    style = MaterialTheme.typography.labelSmall,
                    color = TextSecondary,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    DifficultyChip(
                        labelRes = R.string.difficulty_steady,
                        active = state.difficulty == Difficulty.STEADY,
                        onPick = { rulesViewModel.choose(Difficulty.STEADY) },
                        modifier = Modifier.weight(1f)
                    )
                    DifficultyChip(
                        labelRes = R.string.difficulty_driven,
                        active = state.difficulty == Difficulty.DRIVEN,
                        onPick = { rulesViewModel.choose(Difficulty.DRIVEN) },
                        modifier = Modifier.weight(1f)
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
private fun RuleCard(
    titleRes: Int,
    bodyRes: Int,
    radius: Int,
    spriteRes: Int,
    accent: Color
) {
    GlassSurface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        fill = BgRaised.copy(alpha = 0.9f),
        border = Hairline,
        elevation = 8.dp,
        glow = accent
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(contentAlignment = Alignment.Center) {
                SwingDiagram(radius = radius, accent = accent)
                Image(
                    painter = painterResource(spriteRes),
                    contentDescription = null,
                    contentScale = ContentScale.Fit,
                    modifier = Modifier.size(22.dp)
                )
            }
            Spacer(modifier = Modifier.size(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = stringResource(titleRes),
                    style = MaterialTheme.typography.labelMedium,
                    color = accent
                )
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                    text = stringResource(bodyRes),
                    style = MaterialTheme.typography.bodySmall,
                    fontSize = 10.sp,
                    color = TextSecondary
                )
            }
        }
    }
}

@Composable
private fun SwingDiagram(radius: Int, accent: Color) {
    Canvas(modifier = Modifier.size(46.dp)) {
        val cell = size.width / 3f
        for (row in 0 until 3) {
            for (col in 0 until 3) {
                val inside = row < radius && col < radius
                drawRect(
                    color = if (inside) accent.copy(alpha = 0.3f) else SurfaceAlt.copy(alpha = 0.5f),
                    topLeft = Offset(col * cell + 1.5f, row * cell + 1.5f),
                    size = Size(cell - 3f, cell - 3f)
                )
            }
        }
    }
}

@Composable
private fun DifficultyChip(
    labelRes: Int,
    active: Boolean,
    onPick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val selectedText = stringResource(R.string.sd_selected)
    GlassSurface(
        modifier = modifier
            .height(48.dp)
            .clickable { onPick() }
            .semantics { stateDescription = selectedText },
        shape = RoundedCornerShape(14.dp),
        fill = if (active) PrimaryLight.copy(alpha = 0.18f) else BgRaised.copy(alpha = 0.8f),
        border = if (active) PrimaryLight else Hairline,
        borderWidth = if (active) 2.dp else 1.dp,
        elevation = 6.dp,
        glow = PrimaryLight
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = stringResource(labelRes),
                style = MaterialTheme.typography.labelSmall,
                fontSize = 9.sp,
                color = if (active) TextPrimary else TextSecondary,
                textAlign = TextAlign.Center
            )
        }
    }
}
