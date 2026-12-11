package com.Qifrore4.Cinhul.domain.model

enum class Facing(val dCol: Int, val dRow: Int, val degrees: Float) {
    EAST(1, 0, 0f),
    SOUTH(0, 1, 90f),
    WEST(-1, 0, 180f),
    NORTH(0, -1, 270f);

    fun turnedLeft(): Facing = when (this) {
        EAST -> NORTH
        NORTH -> WEST
        WEST -> SOUTH
        SOUTH -> EAST
    }

    fun turnedRight(): Facing = when (this) {
        EAST -> SOUTH
        SOUTH -> WEST
        WEST -> NORTH
        NORTH -> EAST
    }
}
