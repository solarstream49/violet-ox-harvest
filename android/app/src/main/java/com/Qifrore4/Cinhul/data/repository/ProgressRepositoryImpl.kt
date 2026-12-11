package com.Qifrore4.Cinhul.data.repository

import com.Qifrore4.Cinhul.core.config.GameConfig
import com.Qifrore4.Cinhul.data.local.ProgressPreferences
import com.Qifrore4.Cinhul.domain.model.Difficulty
import com.Qifrore4.Cinhul.domain.model.RoundOutcome
import com.Qifrore4.Cinhul.domain.model.RoundResult
import com.Qifrore4.Cinhul.domain.repository.ProgressRepository

class ProgressRepositoryImpl(private val prefs: ProgressPreferences) : ProgressRepository {

    override fun unlockedField(): Int =
        prefs.int(ProgressPreferences.KEY_UNLOCKED, 1).coerceIn(1, GameConfig.FIELD_COUNT)

    override fun selectedField(): Int =
        prefs.int(ProgressPreferences.KEY_SELECTED, 0).coerceIn(0, unlockedField() - 1)

    override fun selectField(index: Int) {
        prefs.putInt(ProgressPreferences.KEY_SELECTED, index.coerceIn(0, GameConfig.FIELD_COUNT - 1))
    }

    override fun bestScore(): Int = prefs.int(ProgressPreferences.KEY_BEST_OVERALL, 0)

    override fun bestScoreForField(index: Int): Int =
        prefs.int(ProgressPreferences.KEY_BEST_FIELD + index, 0)

    override fun totalBundles(): Int = prefs.int(ProgressPreferences.KEY_TOTAL_BUNDLES, 0)

    override fun difficulty(): Difficulty =
        Difficulty.fromKey(prefs.string(ProgressPreferences.KEY_DIFFICULTY, Difficulty.STEADY.key))

    override fun setDifficulty(value: Difficulty) {
        prefs.putString(ProgressPreferences.KEY_DIFFICULTY, value.key)
    }

    override fun record(result: RoundResult) {
        if (result.score > bestScore()) {
            prefs.putInt(ProgressPreferences.KEY_BEST_OVERALL, result.score)
        }
        if (result.score > bestScoreForField(result.fieldIndex)) {
            prefs.putInt(ProgressPreferences.KEY_BEST_FIELD + result.fieldIndex, result.score)
        }
        prefs.putInt(ProgressPreferences.KEY_TOTAL_BUNDLES, totalBundles() + result.bundles)
        if (result.outcome == RoundOutcome.CLEARED) {
            val next = result.fieldIndex + 2
            if (next > unlockedField() && next <= GameConfig.FIELD_COUNT) {
                prefs.putInt(ProgressPreferences.KEY_UNLOCKED, next)
            }
        }
    }
}
