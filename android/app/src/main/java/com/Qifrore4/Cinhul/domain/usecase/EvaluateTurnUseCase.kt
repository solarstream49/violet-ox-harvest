package com.Qifrore4.Cinhul.domain.usecase

import com.Qifrore4.Cinhul.domain.model.CellKind
import com.Qifrore4.Cinhul.domain.model.Facing
import com.Qifrore4.Cinhul.domain.model.Train
import com.Qifrore4.Cinhul.domain.model.TurnPreview

class EvaluateTurnUseCase(private val cols: Int, private val rows: Int) {

    fun swingRadius(load: Int): Int {
        var radius = 1
        if (load >= 2) radius += 1
        if (load >= 4) radius += 1
        return radius
    }

    fun forwardTarget(train: Train): Int {
        val col = train.head % cols + train.facing.dCol
        val row = train.head / cols + train.facing.dRow
        if (col < 0 || col >= cols || row < 0 || row >= rows) return -1
        return row * cols + col
    }

    fun forwardLegal(cells: List<CellKind>, train: Train): Boolean {
        val target = forwardTarget(train)
        if (target < 0) return false
        if (cells[target] == CellKind.HEDGE) return false
        val occupied = train.cells.dropLast(1)
        return !occupied.contains(target)
    }

    fun preview(cells: List<CellKind>, train: Train, load: Int, toLeft: Boolean): TurnPreview {
        val after = if (toLeft) train.facing.turnedLeft() else train.facing.turnedRight()
        val outward = train.facing
        val radius = swingRadius(load)
        val headCol = train.head % cols
        val headRow = train.head / cols
        val newCol = headCol + after.dCol
        val newRow = headRow + after.dRow
        val footprint = LinkedHashSet<Int>()
        val blocked = LinkedHashSet<Int>()
        var legal = true
        for (i in 0 until radius) {
            for (j in 0 until radius) {
                val col = newCol + after.dCol * i + outward.dCol * j
                val row = newRow + after.dRow * i + outward.dRow * j
                if (col < 0 || col >= cols || row < 0 || row >= rows) {
                    legal = false
                    continue
                }
                val index = row * cols + col
                if (train.cells.contains(index)) continue
                footprint.add(index)
                if (cells[index] == CellKind.HEDGE) {
                    legal = false
                    blocked.add(index)
                }
            }
        }
        if (newCol < 0 || newCol >= cols || newRow < 0 || newRow >= rows) legal = false
        return TurnPreview(footprint, blocked, legal)
    }

    fun turnHead(train: Train, toLeft: Boolean): Pair<Int, Facing> {
        val after = if (toLeft) train.facing.turnedLeft() else train.facing.turnedRight()
        val col = train.head % cols + after.dCol
        val row = train.head / cols + after.dRow
        if (col < 0 || col >= cols || row < 0 || row >= rows) return Pair(-1, after)
        return Pair(row * cols + col, after)
    }
}
