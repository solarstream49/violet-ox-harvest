package com.Qifrore4.Cinhul.presentation.menu

data class MenuUiState(
    val unlockedFields: Int = 1,
    val totalFields: Int = 6,
    val selectedField: Int = 0,
    val selectedFieldNameRes: Int = 0,
    val tripBudget: Int = 3,
    val bestScore: Int = 0,
    val totalBundles: Int = 0
) {
    val hasProgress: Boolean get() = bestScore > 0 || totalBundles > 0
}
