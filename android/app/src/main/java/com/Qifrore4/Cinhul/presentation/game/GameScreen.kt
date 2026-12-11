package com.Qifrore4.Cinhul.presentation.game

import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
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
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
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
import com.Qifrore4.Cinhul.core.theme.OnAccentDark
import com.Qifrore4.Cinhul.core.theme.Primary
import com.Qifrore4.Cinhul.core.theme.PrimaryLight
import com.Qifrore4.Cinhul.core.theme.SplashLow
import com.Qifrore4.Cinhul.core.theme.TextMuted
import com.Qifrore4.Cinhul.core.theme.TextPrimary
import com.Qifrore4.Cinhul.core.theme.TextSecondary
import com.Qifrore4.Cinhul.core.ui.ArrowUpGlyph
import com.Qifrore4.Cinhul.core.ui.ChevronGlyph
import com.Qifrore4.Cinhul.core.ui.FurrowBackground
import com.Qifrore4.Cinhul.core.ui.GlassSurface
import com.Qifrore4.Cinhul.core.ui.PrimaryButton
import com.Qifrore4.Cinhul.core.ui.ScreenHeader
import com.Qifrore4.Cinhul.core.ui.SecondaryButton
import com.Qifrore4.Cinhul.core.ui.SwingPreviewLegend
import com.Qifrore4.Cinhul.domain.model.RoundResult
import com.Qifrore4.Cinhul.presentation.dialog.PauseDialog
import com.Qifrore4.Cinhul.presentation.dialog.QuitDialog
import kotlin.math.PI
import kotlin.math.sin

@Composable
fun GameScreen(
    roundToken: Int,
    onGameOver: (RoundResult) -> Unit,
    onMenu: () -> Unit
) {
    val gameViewModel: GameViewModel = viewModel(factory = ServiceLocator.viewModelFactory)
    val state by gameViewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(roundToken) {
        gameViewModel.enterField(roundToken)
    }
    LaunchedEffect(Unit) {
        gameViewModel.events.collect { result ->
            onGameOver(result)
        }
    }
    DisposableEffect(Unit) {
        onDispose { gameViewModel.pause() }
    }
    BackHandler(enabled = true) {
        gameViewModel.openPause()
    }

    val shake by animateFloatAsState(
        targetValue = if (state.phase == GamePhase.REFUSED) 1f else 0f,
        animationSpec = tween(260),
        label = "boardShake"
    )
    val shakeOffset = sin(shake * PI * 3).toFloat() * 14f

    Box(modifier = Modifier.fillMaxSize()) {
        FurrowBackground(
            imageAlpha = 0.55f,
            washColors = listOf(
                BgDeep.copy(alpha = 0.88f),
                SplashLow.copy(alpha = 0.80f),
                BgDeep.copy(alpha = 0.94f)
            ),
            furrowAlpha = 0.07f,
            bloom = Primary,
            bloomCenter = 0.46f,
            bloomAlpha = 0.10f
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
        ) {
            ScreenHeader(
                title = stringResource(state.fieldNameRes.takeIf { it != 0 } ?: R.string.field_1),
                subtitle = stringResource(
                    R.string.plots_counter,
                    state.plotsCleared,
                    state.plotsTotal
                ),
                leftIcon = painterResource(R.drawable.icon_home),
                leftLabel = stringResource(R.string.cd_menu),
                onLeft = { gameViewModel.openQuit() },
                rightIcon = painterResource(R.drawable.icon_pause),
                rightLabel = stringResource(R.string.cd_pause),
                onRight = { gameViewModel.openPause() }
            )
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(horizontal = 8.dp, vertical = 6.dp)
            ) {
                if (state.ready) {
                    HarvestBoard(state = state, shakeOffset = shakeOffset)
                }
            }
            StatStrip(
                state = state,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            )
            Spacer(modifier = Modifier.height(6.dp))
            SwingPreviewLegend(
                radius = state.radius,
                leftBlocked = !state.leftPreview.legal,
                rightBlocked = !state.rightPreview.legal,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = if (state.bannerRes != 0) {
                    stringResource(state.bannerRes)
                } else {
                    stringResource(R.string.hint_bank)
                },
                style = MaterialTheme.typography.bodySmall,
                fontSize = 11.sp,
                color = if (state.bannerRes != 0) Accent else TextMuted,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .semantics { liveRegion = LiveRegionMode.Polite }
            )
            Spacer(modifier = Modifier.height(8.dp))
            ControlsBlock(
                state = state,
                onLeft = { gameViewModel.onTurn(true) },
                onGo = { gameViewModel.onGo() },
                onRight = { gameViewModel.onTurn(false) }
            )
        }
        if (state.pauseOpen) {
            PauseDialog(
                onResume = { gameViewModel.closePause() },
                onMenu = onMenu
            )
        }
        if (state.quitOpen) {
            QuitDialog(
                onKeepGoing = { gameViewModel.closeQuit() },
                onMenu = onMenu
            )
        }
    }
}

@Composable
private fun StatStrip(state: GameUiState, modifier: Modifier = Modifier) {
    GlassSurface(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        fill = BgRaised.copy(alpha = 0.9f),
        border = Hairline,
        elevation = 10.dp,
        glow = Primary
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(58.dp)
                .padding(horizontal = 10.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                StripLabel(stringResource(R.string.stat_load))
                Spacer(modifier = Modifier.height(5.dp))
                LoadMeter(
                    load = state.load,
                    capacity = state.capacity,
                    description = stringResource(R.string.fraction, state.load, state.capacity)
                )
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                StripLabel(stringResource(R.string.stat_trips))
                Spacer(modifier = Modifier.height(3.dp))
                StripValue(
                    text = stringResource(R.string.fraction, state.tripsUsed, state.tripBudget),
                    tint = PrimaryLight
                )
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                StripLabel(stringResource(R.string.stat_strain))
                Spacer(modifier = Modifier.height(5.dp))
                StrainPips(
                    left = state.strainLeft,
                    total = state.strainTotal,
                    description = stringResource(R.string.fraction, state.strainLeft, state.strainTotal)
                )
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                StripLabel(stringResource(R.string.stat_score))
                Spacer(modifier = Modifier.height(3.dp))
                StripValue(
                    text = stringResource(R.string.plain_number, state.score),
                    tint = TextPrimary,
                    announce = true
                )
            }
        }
    }
}

@Composable
private fun StripLabel(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.labelSmall,
        fontSize = 9.sp,
        color = TextSecondary
    )
}

@Composable
private fun StripValue(text: String, tint: androidx.compose.ui.graphics.Color, announce: Boolean = false) {
    Text(
        text = text,
        style = MaterialTheme.typography.titleMedium,
        fontSize = 16.sp,
        color = tint,
        modifier = if (announce) {
            Modifier.semantics { liveRegion = LiveRegionMode.Polite }
        } else {
            Modifier
        }
    )
}

@Composable
private fun ControlsBlock(
    state: GameUiState,
    onLeft: () -> Unit,
    onGo: () -> Unit,
    onRight: () -> Unit
) {
    val leftBlocked = !state.leftPreview.legal
    val rightBlocked = !state.rightPreview.legal
    val blockedText = stringResource(R.string.sd_blocked)
    val clearText = stringResource(R.string.sd_clear)
    GlassSurface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp)
            .padding(bottom = 18.dp),
        shape = RoundedCornerShape(24.dp),
        fill = BgRaised.copy(alpha = 0.96f),
        border = Hairline,
        elevation = 20.dp,
        glow = Primary
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                SecondaryButton(
                    text = stringResource(R.string.left),
                    onClick = onLeft,
                    enabled = !state.busy,
                    height = 64.dp,
                    border = if (leftBlocked) Danger else PrimaryLight,
                    contentColor = if (leftBlocked) Danger else TextPrimary,
                    leading = {
                        ChevronGlyph(
                            color = if (leftBlocked) Danger else PrimaryLight,
                            pointsLeft = true,
                            glyphSize = 22.dp
                        )
                    },
                    modifier = Modifier
                        .weight(1f)
                        .semantics { stateDescription = if (leftBlocked) blockedText else clearText }
                )
                PrimaryButton(
                    text = stringResource(R.string.go),
                    onClick = onGo,
                    enabled = !state.busy,
                    height = 64.dp,
                    modifier = Modifier.weight(1.3f),
                    leading = { ArrowUpGlyph(color = OnAccentDark, glyphSize = 22.dp) }
                )
                SecondaryButton(
                    text = stringResource(R.string.right),
                    onClick = onRight,
                    enabled = !state.busy,
                    height = 64.dp,
                    border = if (rightBlocked) Danger else Accent,
                    contentColor = if (rightBlocked) Danger else TextPrimary,
                    leading = {
                        ChevronGlyph(
                            color = if (rightBlocked) Danger else Accent,
                            pointsLeft = false,
                            glyphSize = 22.dp
                        )
                    },
                    modifier = Modifier
                        .weight(1f)
                        .semantics { stateDescription = if (rightBlocked) blockedText else clearText }
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = stringResource(R.string.hint_controls),
                style = MaterialTheme.typography.bodySmall,
                fontSize = 11.sp,
                color = TextMuted,
                textAlign = TextAlign.Center
            )
        }
    }
}
