package com.Qifrore4.Cinhul.domain.usecase

import com.Qifrore4.Cinhul.core.config.GameConfig
import com.Qifrore4.Cinhul.domain.model.Difficulty
import kotlin.math.roundToInt

class ScoreRoundUseCase {
    operator fun invoke(
        bundles: Int,
        fortuneBanked: Boolean,
        tripsLeft: Int,
        strainLeft: Int,
        difficulty: Difficulty
    ): Int {
        val fortune = if (fortuneBanked) GameConfig.FORTUNE_BONUS else 0
        val raw = bundles * GameConfig.BUNDLE_POINTS +
            fortune +
            tripsLeft * GameConfig.TRIP_POINTS +
            strainLeft * GameConfig.STRAIN_POINTS
        return (raw * difficulty.multiplier).roundToInt()
    }
}
