package com.Qifrore4.Cinhul.presentation.app

import androidx.lifecycle.ViewModel
import com.Qifrore4.Cinhul.core.navigation.Screen
import com.Qifrore4.Cinhul.domain.model.RoundResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class AppViewModel : ViewModel() {

    private val _screen = MutableStateFlow<Screen>(Screen.Splash)
    val screen: StateFlow<Screen> = _screen.asStateFlow()

    private val backStack = ArrayDeque<Screen>()
    private var roundToken = 0

    fun showMenu() {
        backStack.clear()
        _screen.value = Screen.Menu
    }

    fun openGame() {
        roundToken += 1
        push(Screen.Game(roundToken))
    }

    fun replayGame() {
        roundToken += 1
        backStack.clear()
        backStack.addLast(Screen.Menu)
        _screen.value = Screen.Game(roundToken)
    }

    fun openFields() {
        push(Screen.Fields)
    }

    fun openRules() {
        push(Screen.Rules)
    }

    fun finishRound(result: RoundResult) {
        backStack.clear()
        backStack.addLast(Screen.Menu)
        _screen.value = Screen.GameOver(result)
    }

    fun back(): Boolean {
        if (_screen.value is Screen.Splash) return true
        val previous = backStack.removeLastOrNull() ?: return false
        _screen.value = previous
        return true
    }

    private fun push(target: Screen) {
        backStack.addLast(_screen.value)
        _screen.value = target
    }
}
