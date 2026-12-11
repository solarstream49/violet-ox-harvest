package com.Qifrore4.Cinhul.domain.repository

import com.Qifrore4.Cinhul.domain.model.Difficulty
import com.Qifrore4.Cinhul.domain.model.RoundResult

interface ProgressRepository {
    fun unlockedField(): Int
    fun selectedField(): Int
    fun selectField(index: Int)
    fun bestScore(): Int
    fun bestScoreForField(index: Int): Int
    fun totalBundles(): Int
    fun difficulty(): Difficulty
    fun setDifficulty(value: Difficulty)
    fun record(result: RoundResult)
}
