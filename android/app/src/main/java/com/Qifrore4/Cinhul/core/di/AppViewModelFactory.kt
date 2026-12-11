package com.Qifrore4.Cinhul.core.di

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.Qifrore4.Cinhul.domain.repository.ProgressRepository
import com.Qifrore4.Cinhul.presentation.app.AppViewModel
import com.Qifrore4.Cinhul.presentation.fields.FieldSelectViewModel
import com.Qifrore4.Cinhul.presentation.game.GameViewModel
import com.Qifrore4.Cinhul.presentation.gameover.GameOverViewModel
import com.Qifrore4.Cinhul.presentation.menu.MenuViewModel
import com.Qifrore4.Cinhul.presentation.rules.RulesViewModel
import com.Qifrore4.Cinhul.presentation.splash.SplashViewModel

class AppViewModelFactory(
    private val progress: ProgressRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val created: ViewModel = when {
            modelClass.isAssignableFrom(AppViewModel::class.java) -> AppViewModel()
            modelClass.isAssignableFrom(SplashViewModel::class.java) -> SplashViewModel()
            modelClass.isAssignableFrom(MenuViewModel::class.java) -> MenuViewModel(progress)
            modelClass.isAssignableFrom(GameViewModel::class.java) -> GameViewModel(progress)
            modelClass.isAssignableFrom(GameOverViewModel::class.java) -> GameOverViewModel(progress)
            modelClass.isAssignableFrom(FieldSelectViewModel::class.java) -> FieldSelectViewModel(progress)
            modelClass.isAssignableFrom(RulesViewModel::class.java) -> RulesViewModel(progress)
            else -> AppViewModel()
        }
        return created as T
    }
}
