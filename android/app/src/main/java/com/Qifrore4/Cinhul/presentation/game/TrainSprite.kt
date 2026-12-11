package com.Qifrore4.Cinhul.presentation.game

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.Dp
import com.Qifrore4.Cinhul.R
import com.Qifrore4.Cinhul.domain.model.Facing

@Composable
fun TrainSprite(
    part: TrainPart,
    facing: Facing,
    cellSize: Dp,
    popping: Boolean,
    modifier: Modifier = Modifier
) {
    val pop by animateFloatAsState(
        targetValue = if (popping) 1f else 0.92f,
        animationSpec = spring(dampingRatio = 0.5f, stiffness = 500f),
        label = "trainPop"
    )
    val painter = when (part) {
        TrainPart.HEAD -> painterResource(R.drawable.sprite_1)
        else -> painterResource(R.drawable.sprite_2)
    }
    val label = when (part) {
        TrainPart.HEAD -> stringResource(R.string.cd_ox)
        else -> stringResource(R.string.cd_sled)
    }
    val scale = when (part) {
        TrainPart.HEAD -> 0.92f
        TrainPart.SLED -> 0.9f
        else -> 0.84f
    }
    Image(
        painter = painter,
        contentDescription = label,
        contentScale = ContentScale.Fit,
        modifier = modifier
            .size(cellSize * scale)
            .graphicsLayer {
                rotationZ = facing.degrees
                scaleX = pop
                scaleY = pop
            }
    )
}
