package com.Qifrore4.Cinhul.domain.usecase

import com.Qifrore4.Cinhul.core.config.GameConfig
import com.Qifrore4.Cinhul.domain.model.CellKind
import com.Qifrore4.Cinhul.domain.model.FieldLayout
import com.Qifrore4.Cinhul.domain.model.FieldSpec
import kotlin.random.Random

class GenerateFieldUseCase(
    private val cols: Int,
    private val rows: Int,
    private val barn: Int,
    private val protectedCells: Set<Int>,
    private val fallback: (FieldSpec) -> List<CellKind>
) {

    private val verifier = VerifyFieldUseCase(
        cols = cols,
        rows = rows,
        capacity = GameConfig.CAPACITY,
        startHead = barn + 2,
        barn = barn
    )

    operator fun invoke(spec: FieldSpec): FieldLayout {
        for (attempt in 1..GameConfig.MAX_GENERATION_ATTEMPTS) {
            val seed = spec.index.toLong() * 7919L xor attempt.toLong() * 104729L
            val cells = build(spec, Random(seed))
            if (verifier.verify(cells, spec)) {
                return FieldLayout(cells, seed, true)
            }
        }
        return FieldLayout(fallback(spec), spec.index.toLong() * 7919L, false)
    }

    private fun build(spec: FieldSpec, random: Random): List<CellKind> {
        val cells = MutableList(cols * rows) { CellKind.FURROW }
        cells[barn] = CellKind.BARN
        val candidates = (0 until cols * rows)
            .filter { it != barn && it !in protectedCells }
            .shuffled(random)

        var placed = 0
        val hedges = HashSet<Int>()
        for (candidate in candidates) {
            if (placed >= spec.hedges) break
            hedges.add(candidate)
            if (connected(hedges)) {
                cells[candidate] = CellKind.HEDGE
                placed += 1
            } else {
                hedges.remove(candidate)
            }
        }

        val open = candidates.filter { cells[it] == CellKind.FURROW }.toMutableList()
        var plots = 0
        while (plots < spec.plots && open.isNotEmpty()) {
            val pick = open.removeAt(0)
            cells[pick] = CellKind.PLOT
            plots += 1
        }
        if (spec.hasFortune && open.isNotEmpty()) {
            cells[open.removeAt(open.size / 2)] = CellKind.FORTUNE
        }
        return cells
    }

    private fun connected(hedges: Set<Int>): Boolean {
        val total = cols * rows
        val free = (0 until total).filter { it !in hedges }
        if (free.isEmpty()) return false
        val seen = HashSet<Int>()
        val queue = ArrayDeque<Int>()
        queue.addLast(barn)
        seen.add(barn)
        while (queue.isNotEmpty()) {
            val current = queue.removeFirst()
            val col = current % cols
            val row = current / cols
            val neighbours = listOf(
                if (col > 0) current - 1 else -1,
                if (col < cols - 1) current + 1 else -1,
                if (row > 0) current - cols else -1,
                if (row < rows - 1) current + cols else -1
            )
            for (next in neighbours) {
                if (next < 0 || next in hedges || next in seen) continue
                seen.add(next)
                queue.addLast(next)
            }
        }
        return seen.size == free.size
    }
}
