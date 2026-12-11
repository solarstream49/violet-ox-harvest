package com.Qifrore4.Cinhul.presentation.menu

import androidx.lifecycle.ViewModel
import com.Qifrore4.Cinhul.core.config.GameConfig
import com.Qifrore4.Cinhul.data.sample.SampleData
import com.Qifrore4.Cinhul.domain.repository.ProgressRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class MenuViewModel(private val progress: ProgressRepository) : ViewModel() {

    private val _state = MutableStateFlow(MenuUiState())
    val state: StateFlow<MenuUiState> = _state.asStateFlow()

    init {
        refresh()
    }

    fun refresh() {
        val selected = progress.selectedField()
        val spec = SampleData.specFor(selected)
        _state.update {
            it.copy(
                unlockedFields = progress.unlockedField(),
                totalFields = GameConfig.FIELD_COUNT,
                selectedField = selected,
                selectedFieldNameRes = spec.nameRes,
                tripBudget = spec.trips,
                bestScore = progress.bestScore(),
                totalBundles = progress.totalBundles()
            )
        }
    }
}
