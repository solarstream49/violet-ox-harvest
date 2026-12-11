package com.Qifrore4.Cinhul.domain.model

enum class RoundOutcome {
    CLEARED,
    TRIPS_SPENT,
    OX_SPENT
}

data class RoundResult(
    val outcome: RoundOutcome,
    val fieldIndex: Int,
    val bundles: Int,
    val fortuneBanked: Boolean,
    val tripsUsed: Int,
    val tripBudget: Int,
    val strainLeft: Int,
    val strainTotal: Int,
    val score: Int,
    val isNewBest: Boolean,
    val unlockedNext: Boolean,
    val difficulty: Difficulty
)
