package com.Qifrore4.Cinhul.domain.usecase

import com.Qifrore4.Cinhul.domain.model.CellKind
import com.Qifrore4.Cinhul.domain.model.Facing
import com.Qifrore4.Cinhul.domain.model.FieldSpec
import com.Qifrore4.Cinhul.domain.model.Train

class VerifyFieldUseCase(
    private val cols: Int,
    private val rows: Int,
    private val capacity: Int,
    private val startHead: Int,
    private val barn: Int
) {

    private val turns = EvaluateTurnUseCase(cols, rows)
    private val loadStates = capacity + 1
    private val nodeCount = cols * rows * 4 * loadStates

    fun verify(cells: List<CellKind>, spec: FieldSpec): Boolean {
        if (spec.plots > spec.trips * capacity) return false
        if (cells[barn] != CellKind.BARN) return false
        if (cells[startHead] == CellKind.HEDGE) return false

        val forward = Array(nodeCount) { IntArray(0) }
        for (node in 0 until nodeCount) {
            forward[node] = successors(cells, node)
        }
        val reachable = BooleanArray(nodeCount)
        val startNode = node(startHead, Facing.EAST, 0)
        bfs(startNode, forward, reachable)

        val backward = Array(nodeCount) { ArrayList<Int>() }
        for (node in 0 until nodeCount) {
            for (next in forward[node]) backward[next].add(node)
        }
        val canBank = BooleanArray(nodeCount)
        val queue = ArrayDeque<Int>()
        for (facing in Facing.entries) {
            for (load in 0 until loadStates) {
                val n = node(barn, facing, load)
                if (!canBank[n]) {
                    canBank[n] = true
                    queue.addLast(n)
                }
            }
        }
        while (queue.isNotEmpty()) {
            val current = queue.removeFirst()
            for (previous in backward[current]) {
                if (!canBank[previous]) {
                    canBank[previous] = true
                    queue.addLast(previous)
                }
            }
        }

        for (index in cells.indices) {
            if (cells[index] != CellKind.PLOT && cells[index] != CellKind.FORTUNE) continue
            var ok = false
            for (facing in Facing.entries) {
                for (load in 0 until capacity) {
                    val n = node(index, facing, load)
                    if (reachable[n] && canBank[n]) {
                        ok = true
                    }
                }
            }
            if (!ok) return false
        }
        return true
    }

    private fun bfs(start: Int, graph: Array<IntArray>, seen: BooleanArray) {
        val queue = ArrayDeque<Int>()
        seen[start] = true
        queue.addLast(start)
        while (queue.isNotEmpty()) {
            val current = queue.removeFirst()
            for (next in graph[current]) {
                if (!seen[next]) {
                    seen[next] = true
                    queue.addLast(next)
                }
            }
        }
    }

    private fun node(cell: Int, facing: Facing, load: Int): Int =
        (cell * 4 + facing.ordinal) * loadStates + load

    private fun successors(cells: List<CellKind>, node: Int): IntArray {
        val load = node % loadStates
        val rest = node / loadStates
        val facing = Facing.entries[rest % 4]
        val cell = rest / 4
        if (cells[cell] == CellKind.HEDGE) return IntArray(0)
        val train = Train(listOf(cell), facing)
        val out = ArrayList<Int>(8)

        val ahead = turns.forwardTarget(train)
        if (ahead >= 0 && cells[ahead] != CellKind.HEDGE) {
            for (nextLoad in entryLoads(cells[ahead], load)) {
                out.add(node(ahead, facing, nextLoad))
            }
        }
        for (toLeft in listOf(true, false)) {
            val preview = turns.preview(cells, train, load, toLeft)
            if (!preview.legal) continue
            val turned = turns.turnHead(train, toLeft)
            val target = turned.first
            if (target < 0 || cells[target] == CellKind.HEDGE) continue
            for (nextLoad in entryLoads(cells[target], load)) {
                out.add(node(target, turned.second, nextLoad))
            }
        }
        return out.toIntArray()
    }

    private fun entryLoads(kind: CellKind, load: Int): List<Int> = when (kind) {
        CellKind.BARN -> listOf(0)
        CellKind.PLOT -> if (load < capacity) listOf(load, load + 1) else listOf(load)
        CellKind.FORTUNE -> if (load <= 1) listOf(load, minOf(capacity, load + 3)) else listOf(load)
        else -> listOf(load)
    }
}
