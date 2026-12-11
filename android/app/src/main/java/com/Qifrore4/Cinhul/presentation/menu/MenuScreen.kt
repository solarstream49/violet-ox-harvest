package com.Qifrore4.Cinhul.presentation.menu

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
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
import com.Qifrore4.Cinhul.core.theme.BgRaised
import com.Qifrore4.Cinhul.core.theme.Hairline
import com.Qifrore4.Cinhul.core.theme.OnAccentDark
import com.Qifrore4.Cinhul.core.theme.Primary
import com.Qifrore4.Cinhul.core.theme.PrimaryLight
import com.Qifrore4.Cinhul.core.theme.TextMuted
import com.Qifrore4.Cinhul.core.theme.TextPrimary
import com.Qifrore4.Cinhul.core.theme.TextSecondary
import com.Qifrore4.Cinhul.core.ui.FurrowBackground
import com.Qifrore4.Cinhul.core.ui.GlassSurface
import com.Qifrore4.Cinhul.core.ui.PlayGlyph
import com.Qifrore4.Cinhul.core.ui.PrimaryButton
import com.Qifrore4.Cinhul.core.ui.SecondaryButton
import com.Qifrore4.Cinhul.core.ui.StatCard

@Composable
fun MenuScreen(
    onPlay: () -> Unit,
    onFields: () -> Unit,
    onRules: () -> Unit
) {
    val menuViewModel: MenuViewModel = viewModel(factory = ServiceLocator.viewModelFactory)
    val state by menuViewModel.state.collectAsStateWithLifecycle()

    var entered by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        menuViewModel.refresh()
        entered = true
    }
    val sheetLift by animateFloatAsState(
        targetValue = if (entered) 0f else 28f,
        animationSpec = tween(360),
        label = "sheetLift"
    )
    val heroDrift by animateFloatAsState(
        targetValue = if (entered) 6f else -6f,
        animationSpec = tween(1400),
        label = "heroDrift"
    )

    Box(modifier = Modifier.fillMaxSize()) {
        FurrowBackground(
            imageAlpha = 0.85f,
            washColors = listOf(
                BgDeep.copy(alpha = 0.10f),
                BgDeep.copy(alpha = 0.55f),
                BgDeep.copy(alpha = 0.97f)
            ),
            furrowAlpha = 0.06f,
            bloom = PrimaryLight,
            bloomCenter = 0.22f,
            bloomAlpha = 0.14f
        )
        Column(modifier = Modifier.fillMaxSize()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(0.56f),
                contentAlignment = Alignment.BottomCenter
            ) {
                Row(
                    verticalAlignment = Alignment.Bottom,
                    modifier = Modifier.padding(bottom = 10.dp)
                ) {
                    Image(
                        painter = painterResource(R.drawable.sprite_1),
                        contentDescription = stringResource(R.string.cd_ox),
                        contentScale = ContentScale.Fit,
                        modifier = Modifier
                            .size(96.dp)
                            .offset(x = heroDrift.dp)
                    )
                    Image(
                        painter = painterResource(R.drawable.sprite_2),
                        contentDescription = stringResource(R.string.cd_sled),
                        contentScale = ContentScale.Fit,
                        modifier = Modifier
                            .size(118.dp)
                            .offset(x = (-14).dp)
                    )
                }
            }
            MenuSheet(
                state = state,
                lift = sheetLift,
                onPlay = onPlay,
                onFields = onFields,
                onRules = onRules,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(0.44f)
            )
        }
    }
}

@Composable
private fun MenuSheet(
    state: MenuUiState,
    lift: Float,
    onPlay: () -> Unit,
    onFields: () -> Unit,
    onRules: () -> Unit,
    modifier: Modifier = Modifier
) {
    GlassSurface(
        modifier = modifier.offset(y = lift.dp),
        shape = RoundedCornerShape(topStart = 30.dp, topEnd = 30.dp),
        fill = BgRaised.copy(alpha = 0.95f),
        border = Hairline,
        elevation = 24.dp,
        glow = Primary
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .padding(horizontal = 24.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .width(44.dp)
                    .height(4.dp)
                    .background(Primary.copy(alpha = 0.5f), RoundedCornerShape(2.dp))
            )
            Spacer(modifier = Modifier.height(12.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Image(
                    painter = painterResource(R.drawable.logo),
                    contentDescription = null,
                    contentScale = ContentScale.Fit,
                    modifier = Modifier.size(42.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = stringResource(R.string.app_title),
                    style = MaterialTheme.typography.headlineMedium,
                    color = TextPrimary
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = stringResource(R.string.tagline),
                style = MaterialTheme.typography.labelMedium,
                color = TextSecondary,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(14.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                StatCard(
                    label = stringResource(R.string.stat_field),
                    value = stringResource(R.string.fraction, state.unlockedFields, state.totalFields),
                    accent = PrimaryLight,
                    modifier = Modifier.weight(1f)
                )
                StatCard(
                    label = stringResource(R.string.stat_trips),
                    value = stringResource(R.string.plain_number, state.tripBudget),
                    accent = Primary,
                    modifier = Modifier.weight(1f)
                )
                if (state.bestScore > 0) {
                    StatCard(
                        label = stringResource(R.string.stat_best),
                        value = stringResource(R.string.plain_number, state.bestScore),
                        accent = Accent,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
            if (!state.hasProgress) {
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = stringResource(R.string.empty_progress),
                    style = MaterialTheme.typography.bodySmall,
                    color = TextMuted,
                    textAlign = TextAlign.Center
                )
            }
            Spacer(modifier = Modifier.weight(1f))
            Text(
                text = stringResource(R.string.hint_controls),
                style = MaterialTheme.typography.bodySmall,
                fontSize = 12.sp,
                color = TextMuted,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(10.dp))
            PrimaryButton(
                text = stringResource(R.string.play),
                onClick = onPlay,
                modifier = Modifier.fillMaxWidth(),
                leading = { PlayGlyph(color = OnAccentDark, glyphSize = 22.dp) }
            )
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                SecondaryButton(
                    text = stringResource(R.string.levels),
                    onClick = onFields,
                    modifier = Modifier.weight(1f)
                )
                SecondaryButton(
                    text = stringResource(R.string.rules),
                    onClick = onRules,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}
