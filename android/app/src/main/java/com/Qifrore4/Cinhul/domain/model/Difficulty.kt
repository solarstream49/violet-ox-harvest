package com.Qifrore4.Cinhul.domain.model

enum class Difficulty(val key: String, val strain: Int, val multiplier: Float) {
    STEADY("steady", 3, 1.0f),
    DRIVEN("driven", 2, 1.5f);

    companion object {
        fun fromKey(key: String?): Difficulty = entries.firstOrNull { it.key == key } ?: STEADY
    }
}
