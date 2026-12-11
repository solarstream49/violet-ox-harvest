package com.Qifrore4.Cinhul.presentation.app

import android.app.Activity
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.Qifrore4.Cinhul.core.di.ServiceLocator
import com.Qifrore4.Cinhul.core.navigation.Screen
import com.Qifrore4.Cinhul.core.theme.BgDeep
import com.Qifrore4.Cinhul.presentation.fields.FieldSelectPanel
import com.Qifrore4.Cinhul.presentation.game.GameScreen
import com.Qifrore4.Cinhul.presentation.gameover.GameOverScreen
import com.Qifrore4.Cinhul.presentation.menu.MenuScreen
import com.Qifrore4.Cinhul.presentation.rules.RulesPanel
import com.Qifrore4.Cinhul.presentation.splash.SplashScreen

@Composable
fun AppRoot() {
    val appViewModel: AppViewModel = viewModel(factory = ServiceLocator.viewModelFactory)
    val screen by appViewModel.screen.collectAsStateWithLifecycle()
    val context = LocalContext.current

    BackHandler(enabled = true) {
        if (!appViewModel.back()) {
            (context as? Activity)?.finish()
        }
    }

    Box(modifier = Modifier.fillMaxSize().background(BgDeep)) {
        AnimatedContent(
            targetState = screen,
            transitionSpec = {
                if (targetState is Screen.Game) {
                    (slideInVertically(tween(300)) { full -> full / 6 } + fadeIn(tween(300)))
                        .togetherWith(fadeOut(tween(180)))
                } else {
                    fadeIn(tween(320)).togetherWith(fadeOut(tween(220)))
                }
            },
            label = "screen"
        ) { target ->
            when (target) {
                is Screen.Splash -> SplashScreen(onFinished = { appViewModel.showMenu() })
                is Screen.Menu -> MenuScreen(
                    onPlay = { appViewModel.openGame() },
                    onFields = { appViewModel.openFields() },
                    onRules = { appViewModel.openRules() }
                )
                is Screen.Fields -> FieldSelectPanel(onMenu = { appViewModel.showMenu() })
                is Screen.Rules -> RulesPanel(onMenu = { appViewModel.showMenu() })
                is Screen.Game -> GameScreen(
                    roundToken = target.token,
                    onGameOver = { result -> appViewModel.finishRound(result) },
                    onMenu = { appViewModel.showMenu() }
                )
                is Screen.GameOver -> GameOverScreen(
                    result = target.result,
                    onPlayAgain = { appViewModel.replayGame() },
                    onNextField = { appViewModel.replayGame() },
                    onMenu = { appViewModel.showMenu() }
                )
            }
        }
    }
}
