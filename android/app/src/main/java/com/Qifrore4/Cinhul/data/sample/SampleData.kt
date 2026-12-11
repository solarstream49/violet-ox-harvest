package com.Qifrore4.Cinhul.data.sample

import com.Qifrore4.Cinhul.R
import com.Qifrore4.Cinhul.core.config.GameConfig
import com.Qifrore4.Cinhul.domain.model.CellKind
import com.Qifrore4.Cinhul.domain.model.FieldSpec

object SampleData {

    const val BARN_CELL = 56
    const val START_HEAD = 58

    val PROTECTED_CELLS = setOf(42, 49, 56, 57, 58, 59, 60)

    val FIELDS = listOf(
        FieldSpec(0, R.string.field_1, plots = 4, hasFortune = false, hedges = 5, trips = 3, capacity = GameConfig.CAPACITY),
        FieldSpec(1, R.string.field_2, plots = 5, hasFortune = true, hedges = 8, trips = 3, capacity = GameConfig.CAPACITY),
        FieldSpec(2, R.string.field_3, plots = 6, hasFortune = true, hedges = 11, trips = 3, capacity = GameConfig.CAPACITY),
        FieldSpec(3, R.string.field_4, plots = 7, hasFortune = true, hedges = 13, trips = 3, capacity = GameConfig.CAPACITY),
        FieldSpec(4, R.string.field_5, plots = 8, hasFortune = true, hedges = 15, trips = 3, capacity = GameConfig.CAPACITY),
        FieldSpec(5, R.string.field_6, plots = 10, hasFortune = true, hedges = 17, trips = 4, capacity = GameConfig.CAPACITY)
    )

    private val FALLBACK_HEDGES = listOf(9, 12, 15, 18, 24, 27, 30, 33, 36, 39, 45, 48, 51, 54)
    private val FALLBACK_PLOTS = listOf(8, 13, 22, 26, 29, 34, 43, 47, 16, 20, 37, 41)
    private const val FALLBACK_FORTUNE = 19

    fun fallbackLayout(spec: FieldSpec): List<CellKind> {
        val cells = MutableList(GameConfig.COLS * GameConfig.ROWS) { CellKind.FURROW }
        cells[BARN_CELL] = CellKind.BARN
        FALLBACK_HEDGES.take(minOf(spec.hedges, FALLBACK_HEDGES.size)).forEach { cells[it] = CellKind.HEDGE }
        FALLBACK_PLOTS.take(minOf(spec.plots, FALLBACK_PLOTS.size)).forEach { cells[it] = CellKind.PLOT }
        if (spec.hasFortune) cells[FALLBACK_FORTUNE] = CellKind.FORTUNE
        return cells
    }

    fun specFor(index: Int): FieldSpec = FIELDS[index.coerceIn(0, FIELDS.size - 1)]
}
