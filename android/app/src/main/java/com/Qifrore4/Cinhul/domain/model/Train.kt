package com.Qifrore4.Cinhul.domain.model

data class Train(
    val cells: List<Int>,
    val facing: Facing
) {
    val head: Int get() = cells.first()
}

data class TurnPreview(
    val cells: Set<Int>,
    val blockedCells: Set<Int>,
    val legal: Boolean
)
