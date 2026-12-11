package com.Qifrore4.Cinhul.presentation.rules

import androidx.lifecycle.ViewModel
import com.Qifrore4.Cinhul.domain.model.Difficulty
import com.Qifrore4.Cinhul.domain.repository.ProgressRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class RulesUiState(
    val difficulty: Difficulty = Difficulty.STEADY
)

class RulesViewModel(private val progress: ProgressRepository) : ViewModel() {

    private val _state = MutableStateFlow(RulesUiState())
    val state: StateFlow<RulesUiState> = _state.asStateFlow()

    init {
        refresh()
    }

    fun refresh() {
        _state.update { it.copy(difficulty = progress.difficulty()) }
    }

    fun choose(value: Difficulty) {
        progress.setDifficulty(value)
        _state.update { it.copy(difficulty = value) }
    }
}
