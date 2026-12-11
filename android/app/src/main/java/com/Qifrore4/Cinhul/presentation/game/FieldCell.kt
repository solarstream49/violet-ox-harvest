package com.Qifrore4.Cinhul.presentation.game

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.Qifrore4.Cinhul.R
import com.Qifrore4.Cinhul.core.theme.Accent
import com.Qifrore4.Cinhul.core.theme.Danger
import com.Qifrore4.Cinhul.core.theme.Primary
import com.Qifrore4.Cinhul.core.theme.PrimaryLight
import com.Qifrore4.Cinhul.core.theme.SplashTop
import com.Qifrore4.Cinhul.core.theme.Success
import com.Qifrore4.Cinhul.core.theme.SurfaceAlt
import com.Qifrore4.Cinhul.core.theme.SurfaceRaised
import com.Qifrore4.Cinhul.core.ui.BarnGlyph
import com.Qifrore4.Cinhul.core.ui.CrossGlyph
import com.Qifrore4.Cinhul.domain.model.CellKind
import com.Qifrore4.Cinhul.domain.model.Facing

enum class CellHighlight {
    NONE,
    LEFT_SWING,
    RIGHT_SWING,
    BLOCKED,
    FORWARD
}

enum class TrainPart {
    NONE,
    HEAD,
    SLED,
    TAIL
}

@Composable
fun FieldCell(
    kind: CellKind,
    highlight: CellHighlight,
    flashing: Boolean,
    part: TrainPart,
    facing: Facing,
    cellSize: Dp,
    popping: Boolean,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(6.dp)
    val fill = when (kind) {
        CellKind.FURROW -> SurfaceAlt.copy(alpha = 0.55f)
        CellKind.STUBBLE -> SurfaceRaised.copy(alpha = 0.75f)
        CellKind.PLOT -> Accent.copy(alpha = 0.14f)
        CellKind.FORTUNE -> PrimaryLight.copy(alpha = 0.18f)
        CellKind.HEDGE -> SplashTop
        CellKind.BARN -> Primary.copy(alpha = 0.22f)
    }
    Box(
        modifier = modifier
            .size(cellSize)
            .padding(1.dp)
            .background(fill, shape),
        contentAlignment = Alignment.Center
    ) {
        when (kind) {
            CellKind.STUBBLE -> StubbleMarks()
            CellKind.PLOT -> Image(
                painter = painterResource(R.drawable.sprite_3),
                contentDescription = stringResource(R.string.cd_plot),
                contentScale = ContentScale.Fit,
                modifier = Modifier.size(cellSize * 0.72f)
            )
            CellKind.FORTUNE -> Image(
                painter = painterResource(R.drawable.sprite_4),
                contentDescription = stringResource(R.string.cd_fortune),
                contentScale = ContentScale.Fit,
                modifier = Modifier.size(cellSize * 0.76f)
            )
            CellKind.HEDGE -> Image(
                painter = painterResource(R.drawable.sprite_5),
                contentDescription = stringResource(R.string.cd_hedge),
                contentScale = ContentScale.Fit,
                modifier = Modifier.size(cellSize * 0.84f)
            )
            CellKind.BARN -> BarnGlyph(color = PrimaryLight, glyphSize = cellSize * 0.44f)
            CellKind.FURROW -> Unit
        }
        if (highlight != CellHighlight.NONE) {
            val tint = when (highlight) {
                CellHighlight.LEFT_SWING -> PrimaryLight
                CellHighlight.RIGHT_SWING -> Accent
                CellHighlight.BLOCKED -> Danger
                else -> Success
            }
            val cover = if (highlight == CellHighlight.FORWARD) 0f else 0.22f
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(tint.copy(alpha = cover), shape)
                    .border(if (highlight == CellHighlight.BLOCKED) 1.5.dp else 1.dp, tint.copy(alpha = 0.7f), shape)
            )
            if (highlight == CellHighlight.BLOCKED) {
                CrossGlyph(color = Danger, glyphSize = cellSize * 0.4f)
            }
        }
        if (flashing) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Danger.copy(alpha = 0.45f), shape)
            )
        }
        if (part != TrainPart.NONE) {
            TrainSprite(
                part = part,
                facing = facing,
                cellSize = cellSize,
                popping = popping
            )
        }
    }
}

@Composable
private fun StubbleMarks() {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val gap = size.height / 4f
        var index = 1
        while (index <= 3) {
            val y = gap * index
            drawLine(
                color = Accent.copy(alpha = 0.25f),
                start = Offset(size.width * 0.22f, y),
                end = Offset(size.width * 0.78f, y),
                strokeWidth = 2f
            )
            index += 1
        }
    }
}
