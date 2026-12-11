package com.Qifrore4.Cinhul.presentation.game

import com.Qifrore4.Cinhul.core.config.GameConfig
import com.Qifrore4.Cinhul.domain.model.CellKind
import com.Qifrore4.Cinhul.domain.model.Difficulty
import com.Qifrore4.Cinhul.domain.model.Facing
import com.Qifrore4.Cinhul.domain.model.Train
import com.Qifrore4.Cinhul.domain.model.TurnPreview

enum class GamePhase {
    IDLE,
    MOVING,
    REFUSED,
    BANKING,
    FINISHED
}

data class GameUiState(
    val ready: Boolean = false,
    val fieldIndex: Int = 0,
    val fieldNameRes: Int = 0,
    val cells: List<CellKind> = emptyList(),
    val train: Train = Train(listOf(58, 57, 56), Facing.EAST),
    val load: Int = 0,
    val capacity: Int = GameConfig.CAPACITY,
    val plotsTotal: Int = 0,
    val plotsCleared: Int = 0,
    val bundles: Int = 0,
    val tripsUsed: Int = 0,
    val tripBudget: Int = 3,
    val strainLeft: Int = GameConfig.STRAIN_STEADY,
    val strainTotal: Int = GameConfig.STRAIN_STEADY,
    val score: Int = 0,
    val radius: Int = 1,
    val leftPreview: TurnPreview = TurnPreview(emptySet(), emptySet(), true),
    val rightPreview: TurnPreview = TurnPreview(emptySet(), emptySet(), true),
    val forwardLegal: Boolean = true,
    val forwardCell: Int = -1,
    val flashCells: Set<Int> = emptySet(),
    val shakeTick: Int = 0,
    val popCell: Int = -1,
    val bannerRes: Int = 0,
    val phase: GamePhase = GamePhase.IDLE,
    val pauseOpen: Boolean = false,
    val quitOpen: Boolean = false,
    val seed: Long = 0L,
    val generated: Boolean = true,
    val difficulty: Difficulty = Difficulty.STEADY
) {
    val busy: Boolean get() = phase != GamePhase.IDLE
}
