package com.Qifrore4.Cinhul.core.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.Qifrore4.Cinhul.R
import com.Qifrore4.Cinhul.core.theme.SurfaceAlt

@Composable
fun FurrowBackground(
    imageAlpha: Float,
    washColors: List<Color>,
    modifier: Modifier = Modifier,
    furrowAlpha: Float = 0.1f,
    furrowShift: Float = 0f,
    bloom: Color? = null,
    bloomCenter: Float = 0.38f,
    bloomAlpha: Float = 0.22f
) {
    Box(modifier = modifier.fillMaxSize()) {
        Image(
            painter = painterResource(R.drawable.bg_game),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            alpha = imageAlpha,
            modifier = Modifier.fillMaxSize()
        )
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawRect(brush = Brush.verticalGradient(washColors))
            if (bloom != null) {
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(bloom.copy(alpha = bloomAlpha), Color.Transparent),
                        center = Offset(size.width * 0.5f, size.height * bloomCenter),
                        radius = size.minDimension * 0.78f
                    ),
                    radius = size.minDimension * 0.78f,
                    center = Offset(size.width * 0.5f, size.height * bloomCenter)
                )
            }
            val step = size.height / 16f
            var index = 0
            while (index <= 16) {
                val y = index * step + furrowShift
                drawLine(
                    color = SurfaceAlt.copy(alpha = furrowAlpha),
                    start = Offset(0f, y),
                    end = Offset(size.width, y),
                    strokeWidth = 2f
                )
                index += 1
            }
        }
    }
}
