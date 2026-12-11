package com.Qifrore4.Cinhul.core.navigation

import com.Qifrore4.Cinhul.domain.model.RoundResult

sealed interface Screen {
    data object Splash : Screen
    data object Menu : Screen
    data object Fields : Screen
    data object Rules : Screen
    data class Game(val token: Int) : Screen
    data class GameOver(val result: RoundResult) : Screen
}
