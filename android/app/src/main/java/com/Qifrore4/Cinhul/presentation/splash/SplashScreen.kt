package com.Qifrore4.Cinhul.presentation.splash

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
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
import com.Qifrore4.Cinhul.core.theme.Primary
import com.Qifrore4.Cinhul.core.theme.PrimaryLight
import com.Qifrore4.Cinhul.core.theme.SplashLow
import com.Qifrore4.Cinhul.core.theme.SplashMid
import com.Qifrore4.Cinhul.core.theme.SplashTop
import com.Qifrore4.Cinhul.core.theme.SurfaceAlt
import com.Qifrore4.Cinhul.core.theme.SurfaceRaised
import com.Qifrore4.Cinhul.core.theme.TextMuted
import com.Qifrore4.Cinhul.core.theme.TextPrimary
import com.Qifrore4.Cinhul.core.theme.TextSecondary
import com.Qifrore4.Cinhul.core.ui.FurrowBackground
import com.Qifrore4.Cinhul.core.ui.GlassSurface

@Composable
fun SplashScreen(onFinished: () -> Unit) {
    val splashViewModel: SplashViewModel = viewModel(factory = ServiceLocator.viewModelFactory)
    val finished by splashViewModel.finished.collectAsStateWithLifecycle()

    LaunchedEffect(finished) {
        if (finished) onFinished()
    }

    val motion = rememberInfiniteTransition(label = "splashMotion")
    val furrowShift by motion.animateFloat(
        initialValue = 0f,
        targetValue = 18f,
        animationSpec = infiniteRepeatable(tween(5200), RepeatMode.Reverse),
        label = "furrowShift"
    )
    val dust by motion.animateFloat(
        initialValue = 0.94f,
        targetValue = 1.06f,
        animationSpec = infiniteRepeatable(tween(3800), RepeatMode.Reverse),
        label = "dust"
    )

    Box(modifier = Modifier.fillMaxSize()) {
        FurrowBackground(
            imageAlpha = 0.32f,
            washColors = listOf(
                SplashTop.copy(alpha = 0.95f),
                SplashMid.copy(alpha = 0.93f),
                SplashLow.copy(alpha = 0.95f)
            ),
            furrowAlpha = 0.14f,
            furrowShift = furrowShift,
            bloom = Primary,
            bloomCenter = 0.38f,
            bloomAlpha = 0.22f
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .padding(horizontal = 32.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            GlassSurface(
                modifier = Modifier
                    .size(148.dp)
                    .graphicsLayer {
                        scaleX = dust
                        scaleY = dust
                    },
                shape = RoundedCornerShape(28.dp),
                fill = SurfaceRaised.copy(alpha = 0.82f),
                border = Primary.copy(alpha = 0.35f),
                elevation = 18.dp,
                glow = Primary
            ) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Image(
                        painter = painterResource(R.drawable.logo),
                        contentDescription = stringResource(R.string.cd_logo),
                        contentScale = ContentScale.Fit,
                        modifier = Modifier.size(104.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(30.dp))
            Text(
                text = stringResource(R.string.app_title),
                style = MaterialTheme.typography.displaySmall,
                color = TextPrimary,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = stringResource(R.string.splash_subtitle),
                style = MaterialTheme.typography.labelLarge,
                color = TextSecondary,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(28.dp))
            LinearProgressIndicator(
                color = PrimaryLight,
                trackColor = SurfaceAlt,
                modifier = Modifier
                    .width(168.dp)
                    .height(4.dp)
                    .clip(RoundedCornerShape(2.dp))
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = stringResource(R.string.splash_loading),
                style = MaterialTheme.typography.labelSmall,
                fontSize = 10.sp,
                color = TextMuted,
                textAlign = TextAlign.Center
            )
        }
    }
}
