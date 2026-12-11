package com.Qifrore4.Cinhul.presentation.gameover

import androidx.lifecycle.ViewModel
import com.Qifrore4.Cinhul.core.config.GameConfig
import com.Qifrore4.Cinhul.domain.repository.ProgressRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class GameOverUiState(
    val bestScore: Int = 0,
    val unlockedFields: Int = 1,
    val totalBundles: Int = 0
)

class GameOverViewModel(private val progress: ProgressRepository) : ViewModel() {

    private val _state = MutableStateFlow(GameOverUiState())
    val state: StateFlow<GameOverUiState> = _state.asStateFlow()

    fun refresh() {
        _state.update {
            it.copy(
                bestScore = progress.bestScore(),
                unlockedFields = progress.unlockedField(),
                totalBundles = progress.totalBundles()
            )
        }
    }

    fun chooseNextField(currentField: Int) {
        val next = currentField + 1
        if (next < GameConfig.FIELD_COUNT && next < progress.unlockedField()) {
            progress.selectField(next)
        }
    }
}
