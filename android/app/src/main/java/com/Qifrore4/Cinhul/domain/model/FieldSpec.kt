package com.Qifrore4.Cinhul.domain.model

data class FieldSpec(
    val index: Int,
    val nameRes: Int,
    val plots: Int,
    val hasFortune: Boolean,
    val hedges: Int,
    val trips: Int,
    val capacity: Int
)

data class FieldLayout(
    val cells: List<CellKind>,
    val seed: Long,
    val generated: Boolean
)
