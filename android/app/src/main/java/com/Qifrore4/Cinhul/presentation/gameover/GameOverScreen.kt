package com.Qifrore4.Cinhul.presentation.gameover

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.Qifrore4.Cinhul.R
import com.Qifrore4.Cinhul.core.di.ServiceLocator
import com.Qifrore4.Cinhul.core.theme.Accent
import com.Qifrore4.Cinhul.core.theme.BgDeep
import com.Qifrore4.Cinhul.core.theme.Danger
import com.Qifrore4.Cinhul.core.theme.Hairline
import com.Qifrore4.Cinhul.core.theme.OnAccentDark
import com.Qifrore4.Cinhul.core.theme.Primary
import com.Qifrore4.Cinhul.core.theme.PrimaryLight
import com.Qifrore4.Cinhul.core.theme.SplashLow
import com.Qifrore4.Cinhul.core.theme.SurfaceRaised
import com.Qifrore4.Cinhul.core.theme.TextPrimary
import com.Qifrore4.Cinhul.core.theme.TextSecondary
import com.Qifrore4.Cinhul.core.ui.FurrowBackground
import com.Qifrore4.Cinhul.core.ui.GlassSurface
import com.Qifrore4.Cinhul.core.ui.PlayGlyph
import com.Qifrore4.Cinhul.core.ui.PrimaryButton
import com.Qifrore4.Cinhul.core.ui.SecondaryButton
import com.Qifrore4.Cinhul.core.ui.StarGlyph
import com.Qifrore4.Cinhul.core.ui.StatCard
import com.Qifrore4.Cinhul.domain.model.RoundOutcome
import com.Qifrore4.Cinhul.domain.model.RoundResult

@Composable
fun GameOverScreen(
    result: RoundResult,
    onPlayAgain: () -> Unit,
    onNextField: () -> Unit,
    onMenu: () -> Unit
) {
    val gameOverViewModel: GameOverViewModel = viewModel(factory = ServiceLocator.viewModelFactory)
    val state by gameOverViewModel.state.collectAsStateWithLifecycle()

    var entered by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        gameOverViewModel.refresh()
        entered = true
    }
    val cardScale by animateFloatAsState(
        targetValue = if (entered) 1f else 0.88f,
        animationSpec = spring(dampingRatio = 0.62f, stiffness = 320f),
        label = "resultCard"
    )

    val won = result.outcome == RoundOutcome.CLEARED
    val tint = if (won) PrimaryLight else Danger
    val titleRes = when (result.outcome) {
        RoundOutcome.CLEARED -> R.string.result_win
        RoundOutcome.TRIPS_SPENT -> R.string.result_trips
        RoundOutcome.OX_SPENT -> R.string.result_strain
    }
    val subtitleRes = when (result.outcome) {
        RoundOutcome.CLEARED -> R.string.sub_win
        RoundOutcome.TRIPS_SPENT -> R.string.sub_trips
        RoundOutcome.OX_SPENT -> R.string.sub_strain
    }

    Box(modifier = Modifier.fillMaxSize()) {
        FurrowBackground(
            imageAlpha = 0.40f,
            washColors = listOf(
                BgDeep.copy(alpha = 0.92f),
                SplashLow.copy(alpha = 0.88f),
                BgDeep.copy(alpha = 0.96f)
            ),
            furrowAlpha = 0.08f,
            bloom = if (won) Primary else Danger,
            bloomCenter = 0.34f,
            bloomAlpha = 0.20f
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .padding(horizontal = 22.dp, vertical = 18.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(10.dp))
            GlassSurface(
                modifier = Modifier
                    .fillMaxWidth()
                    .graphicsLayer {
                        scaleX = cardScale
                        scaleY = cardScale
                    },
                shape = RoundedCornerShape(26.dp),
                fill = SurfaceRaised.copy(alpha = 0.95f),
                border = tint.copy(alpha = 0.4f),
                elevation = 22.dp,
                glow = tint
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 18.dp, vertical = 22.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Image(
                        painter = painterResource(if (won) R.drawable.sprite_4 else R.drawable.sprite_5),
                        contentDescription = null,
                        contentScale = ContentScale.Fit,
                        modifier = Modifier.size(72.dp)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = stringResource(titleRes),
                        style = MaterialTheme.typography.displaySmall,
                        fontSize = 28.sp,
                        color = tint,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = stringResource(subtitleRes),
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        if (result.bundles > 0) {
                            StatCard(
                                label = stringResource(R.string.stat_bundles),
                                value = stringResource(R.string.plain_number, result.bundles),
                                accent = Accent,
                                modifier = Modifier.weight(1f)
                            )
                        }
                        StatCard(
                            label = stringResource(R.string.stat_trips_used),
                            value = stringResource(R.string.fraction, result.tripsUsed, result.tripBudget),
                            accent = PrimaryLight,
                            modifier = Modifier.weight(1f)
                        )
                        StatCard(
                            label = stringResource(R.string.stat_strain),
                            value = stringResource(R.string.fraction, result.strainLeft, result.strainTotal),
                            accent = if (result.strainLeft == 0) Danger else Primary,
                            modifier = Modifier.weight(1f)
                        )
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    StatCard(
                        label = stringResource(R.string.stat_score),
                        value = stringResource(R.string.plain_number, result.score),
                        accent = TextPrimary,
                        announce = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    BestRow(isNewBest = result.isNewBest, bestScore = state.bestScore)
                }
            }
            Spacer(modifier = Modifier.weight(1f))
            PrimaryButton(
                text = stringResource(R.string.play_again),
                onClick = onPlayAgain,
                modifier = Modifier.fillMaxWidth(),
                leading = { PlayGlyph(color = OnAccentDark, glyphSize = 22.dp) }
            )
            if (result.unlockedNext) {
                Spacer(modifier = Modifier.height(10.dp))
                SecondaryButton(
                    text = stringResource(R.string.next_field),
                    onClick = {
                        gameOverViewModel.chooseNextField(result.fieldIndex)
                        onNextField()
                    },
                    height = 52.dp,
                    border = PrimaryLight,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            SecondaryButton(
                text = stringResource(R.string.menu),
                onClick = onMenu,
                modifier = Modifier.fillMaxWidth(),
                leading = {
                    Image(
                        painter = painterResource(R.drawable.icon_home),
                        contentDescription = null,
                        contentScale = ContentScale.Fit,
                        modifier = Modifier.size(22.dp)
                    )
                }
            )
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
private fun BestRow(isNewBest: Boolean, bestScore: Int) {
    if (!isNewBest && bestScore <= 0) return
    GlassSurface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        fill = Accent.copy(alpha = if (isNewBest) 0.18f else 0.08f),
        border = Hairline,
        elevation = 6.dp,
        glow = Accent
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(44.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            StarGlyph(color = Accent, filled = true, glyphSize = 18.dp)
            Spacer(modifier = Modifier.width(10.dp))
            Text(
                text = if (isNewBest) {
                    stringResource(R.string.new_best)
                } else {
                    stringResource(R.string.best_line, bestScore)
                },
                style = MaterialTheme.typography.labelMedium,
                color = TextPrimary
            )
        }
    }
}
