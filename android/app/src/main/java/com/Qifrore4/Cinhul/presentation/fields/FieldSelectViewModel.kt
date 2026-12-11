package com.Qifrore4.Cinhul.presentation.fields

import androidx.lifecycle.ViewModel
import com.Qifrore4.Cinhul.data.sample.SampleData
import com.Qifrore4.Cinhul.domain.model.FieldSpec
import com.Qifrore4.Cinhul.domain.repository.ProgressRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class FieldCardState(
    val spec: FieldSpec,
    val unlocked: Boolean,
    val selected: Boolean,
    val best: Int
)

data class FieldSelectUiState(
    val cards: List<FieldCardState> = emptyList(),
    val noticeIndex: Int = 0
)

class FieldSelectViewModel(private val progress: ProgressRepository) : ViewModel() {

    private val _state = MutableStateFlow(FieldSelectUiState())
    val state: StateFlow<FieldSelectUiState> = _state.asStateFlow()

    init {
        refresh()
    }

    fun refresh() {
        val unlocked = progress.unlockedField()
        val selected = progress.selectedField()
        _state.update { current ->
            current.copy(
                cards = SampleData.FIELDS.map { spec ->
                    FieldCardState(
                        spec = spec,
                        unlocked = spec.index < unlocked,
                        selected = spec.index == selected,
                        best = progress.bestScoreForField(spec.index)
                    )
                }
            )
        }
    }

    fun select(index: Int) {
        if (index < progress.unlockedField()) {
            progress.selectField(index)
            _state.update { it.copy(noticeIndex = 0) }
            refresh()
        } else {
            _state.update { it.copy(noticeIndex = progress.unlockedField()) }
        }
    }
}
