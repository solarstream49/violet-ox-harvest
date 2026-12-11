package com.Qifrore4.Cinhul.core.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun ChevronGlyph(color: Color, pointsLeft: Boolean, glyphSize: Dp = 22.dp, modifier: Modifier = Modifier) {
    Canvas(modifier = modifier.size(glyphSize)) {
        val w = size.width
        val h = size.height
        val tipX = if (pointsLeft) w * 0.34f else w * 0.66f
        val baseX = if (pointsLeft) w * 0.66f else w * 0.34f
        drawPath(
            path = Path().apply {
                moveTo(baseX, h * 0.22f)
                lineTo(tipX, h * 0.5f)
                lineTo(baseX, h * 0.78f)
            },
            color = color,
            style = Stroke(width = w * 0.13f, cap = StrokeCap.Round)
        )
    }
}

@Composable
fun ArrowUpGlyph(color: Color, glyphSize: Dp = 22.dp, modifier: Modifier = Modifier) {
    Canvas(modifier = modifier.size(glyphSize)) {
        val w = size.width
        val h = size.height
        val thickness = w * 0.13f
        drawLine(color, Offset(w * 0.5f, h * 0.82f), Offset(w * 0.5f, h * 0.24f), thickness, StrokeCap.Round)
        drawPath(
            path = Path().apply {
                moveTo(w * 0.26f, h * 0.46f)
                lineTo(w * 0.5f, h * 0.2f)
                lineTo(w * 0.74f, h * 0.46f)
            },
            color = color,
            style = Stroke(width = thickness, cap = StrokeCap.Round)
        )
    }
}

@Composable
fun PlayGlyph(color: Color, glyphSize: Dp = 22.dp, modifier: Modifier = Modifier) {
    Canvas(modifier = modifier.size(glyphSize)) {
        val w = size.width
        val h = size.height
        drawPath(
            path = Path().apply {
                moveTo(w * 0.3f, h * 0.2f)
                lineTo(w * 0.8f, h * 0.5f)
                lineTo(w * 0.3f, h * 0.8f)
                close()
            },
            color = color
        )
    }
}

@Composable
fun StarGlyph(color: Color, filled: Boolean, glyphSize: Dp = 16.dp, modifier: Modifier = Modifier) {
    Canvas(modifier = modifier.size(glyphSize)) {
        val w = size.width
        val h = size.height
        val path = Path().apply {
            moveTo(w * 0.5f, h * 0.06f)
            lineTo(w * 0.63f, h * 0.38f)
            lineTo(w * 0.96f, h * 0.4f)
            lineTo(w * 0.7f, h * 0.62f)
            lineTo(w * 0.79f, h * 0.94f)
            lineTo(w * 0.5f, h * 0.75f)
            lineTo(w * 0.21f, h * 0.94f)
            lineTo(w * 0.3f, h * 0.62f)
            lineTo(w * 0.04f, h * 0.4f)
            lineTo(w * 0.37f, h * 0.38f)
            close()
        }
        if (filled) {
            drawPath(path = path, color = color)
        } else {
            drawPath(path = path, color = color, style = Stroke(width = w * 0.1f))
        }
    }
}

@Composable
fun LockGlyph(color: Color, glyphSize: Dp = 18.dp, modifier: Modifier = Modifier) {
    Canvas(modifier = modifier.size(glyphSize)) {
        val w = size.width
        val h = size.height
        drawPath(
            path = Path().apply {
                moveTo(w * 0.28f, h * 0.46f)
                lineTo(w * 0.28f, h * 0.3f)
                cubicTo(w * 0.28f, h * 0.06f, w * 0.72f, h * 0.06f, w * 0.72f, h * 0.3f)
                lineTo(w * 0.72f, h * 0.46f)
            },
            color = color,
            style = Stroke(width = w * 0.12f, cap = StrokeCap.Round)
        )
        drawRoundRect(
            color = color,
            topLeft = Offset(w * 0.18f, h * 0.44f),
            size = Size(w * 0.64f, h * 0.44f),
            cornerRadius = CornerRadius(w * 0.12f, w * 0.12f)
        )
    }
}

@Composable
fun CrossGlyph(color: Color, glyphSize: Dp = 16.dp, modifier: Modifier = Modifier) {
    Canvas(modifier = modifier.size(glyphSize)) {
        val w = size.width
        val h = size.height
        val thickness = w * 0.16f
        drawLine(color, Offset(w * 0.24f, h * 0.24f), Offset(w * 0.76f, h * 0.76f), thickness, StrokeCap.Round)
        drawLine(color, Offset(w * 0.76f, h * 0.24f), Offset(w * 0.24f, h * 0.76f), thickness, StrokeCap.Round)
    }
}

@Composable
fun CheckGlyph(color: Color, glyphSize: Dp = 16.dp, modifier: Modifier = Modifier) {
    Canvas(modifier = modifier.size(glyphSize)) {
        val w = size.width
        val h = size.height
        drawPath(
            path = Path().apply {
                moveTo(w * 0.2f, h * 0.54f)
                lineTo(w * 0.43f, h * 0.76f)
                lineTo(w * 0.82f, h * 0.26f)
            },
            color = color,
            style = Stroke(width = w * 0.16f, cap = StrokeCap.Round)
        )
    }
}

@Composable
fun BarnGlyph(color: Color, glyphSize: Dp = 20.dp, modifier: Modifier = Modifier) {
    Canvas(modifier = modifier.size(glyphSize)) {
        val w = size.width
        val h = size.height
        drawPath(
            path = Path().apply {
                moveTo(w * 0.12f, h * 0.46f)
                lineTo(w * 0.5f, h * 0.14f)
                lineTo(w * 0.88f, h * 0.46f)
                lineTo(w * 0.88f, h * 0.86f)
                lineTo(w * 0.12f, h * 0.86f)
                close()
            },
            color = color,
            style = Stroke(width = w * 0.11f, cap = StrokeCap.Round)
        )
        drawLine(color, Offset(w * 0.5f, h * 0.54f), Offset(w * 0.5f, h * 0.86f), w * 0.1f, StrokeCap.Butt)
    }
}
