package com.Qifrore4.Cinhul.presentation.game

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import com.Qifrore4.Cinhul.core.config.GameConfig
import com.Qifrore4.Cinhul.core.theme.Primary
import com.Qifrore4.Cinhul.core.theme.SurfaceRaised
import com.Qifrore4.Cinhul.domain.model.Facing
import kotlin.math.floor

@Composable
fun HarvestBoard(
    state: GameUiState,
    shakeOffset: Float,
    modifier: Modifier = Modifier
) {
    BoxWithConstraints(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        val frame = GameConfig.BOARD_FRAME_DP.toFloat()
        val widthLimit = minOf(maxWidth.value - 16f, GameConfig.BOARD_MAX_W_DP.toFloat())
        val byWidth = (widthLimit - frame * 2f) / GameConfig.COLS
        val byHeight = (maxHeight.value - frame * 2f) / GameConfig.ROWS
        val cellValue = floor(minOf(byWidth, byHeight)).coerceAtLeast(8f)
        val cell = cellValue.dp
        val boardWidth = (cellValue * GameConfig.COLS + frame * 2f).dp
        val boardHeight = (cellValue * GameConfig.ROWS + frame * 2f).dp
        val shape = RoundedCornerShape(20.dp)

        Surface(
            modifier = Modifier
                .size(boardWidth, boardHeight)
                .graphicsLayer { translationX = shakeOffset }
                .shadow(
                    elevation = 16.dp,
                    shape = shape,
                    clip = false,
                    ambientColor = Primary,
                    spotColor = Primary
                ),
            shape = shape,
            color = SurfaceRaised.copy(alpha = 0.92f)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .border(2.dp, Primary.copy(alpha = 0.28f), shape)
                    .padding(frame.dp)
            ) {
                Column {
                    for (row in 0 until GameConfig.ROWS) {
                        Row {
                            for (col in 0 until GameConfig.COLS) {
                                val index = row * GameConfig.COLS + col
                                FieldCell(
                                    kind = state.cells[index],
                                    highlight = highlightFor(state, index),
                                    flashing = state.flashCells.contains(index),
                                    part = partFor(state, index),
                                    facing = facingFor(state, index),
                                    cellSize = cell,
                                    popping = state.popCell == index
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

private fun highlightFor(state: GameUiState, index: Int): CellHighlight {
    val leftBlocked = !state.leftPreview.legal
    val rightBlocked = !state.rightPreview.legal
    if (state.leftPreview.cells.contains(index) && leftBlocked) return CellHighlight.BLOCKED
    if (state.rightPreview.cells.contains(index) && rightBlocked) return CellHighlight.BLOCKED
    if (state.leftPreview.cells.contains(index)) return CellHighlight.LEFT_SWING
    if (state.rightPreview.cells.contains(index)) return CellHighlight.RIGHT_SWING
    if (state.forwardLegal && state.forwardCell == index) return CellHighlight.FORWARD
    return CellHighlight.NONE
}

private fun partFor(state: GameUiState, index: Int): TrainPart {
    val position = state.train.cells.indexOf(index)
    return when (position) {
        0 -> TrainPart.HEAD
        1 -> TrainPart.SLED
        2 -> TrainPart.TAIL
        else -> TrainPart.NONE
    }
}

private fun facingFor(state: GameUiState, index: Int): Facing {
    val position = state.train.cells.indexOf(index)
    if (position <= 0) return state.train.facing
    val previous = state.train.cells[position - 1]
    val deltaCol = previous % GameConfig.COLS - index % GameConfig.COLS
    val deltaRow = previous / GameConfig.COLS - index / GameConfig.COLS
    return Facing.entries.firstOrNull { it.dCol == deltaCol && it.dRow == deltaRow } ?: state.train.facing
}
