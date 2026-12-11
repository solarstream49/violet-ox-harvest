package com.Qifrore4.Cinhul.presentation.game

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.Qifrore4.Cinhul.R
import com.Qifrore4.Cinhul.core.config.GameConfig
import com.Qifrore4.Cinhul.data.sample.SampleData
import com.Qifrore4.Cinhul.domain.model.CellKind
import com.Qifrore4.Cinhul.domain.model.Facing
import com.Qifrore4.Cinhul.domain.model.RoundOutcome
import com.Qifrore4.Cinhul.domain.model.RoundResult
import com.Qifrore4.Cinhul.domain.model.Train
import com.Qifrore4.Cinhul.domain.repository.ProgressRepository
import com.Qifrore4.Cinhul.domain.usecase.EvaluateTurnUseCase
import com.Qifrore4.Cinhul.domain.usecase.GenerateFieldUseCase
import com.Qifrore4.Cinhul.domain.usecase.MoveTrainUseCase
import com.Qifrore4.Cinhul.domain.usecase.ScoreRoundUseCase
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class GameViewModel(private val progress: ProgressRepository) : ViewModel() {

    private val turns = EvaluateTurnUseCase(GameConfig.COLS, GameConfig.ROWS)
    private val mover = MoveTrainUseCase()
    private val scorer = ScoreRoundUseCase()
    private val generator = GenerateFieldUseCase(
        cols = GameConfig.COLS,
        rows = GameConfig.ROWS,
        barn = SampleData.BARN_CELL,
        protectedCells = SampleData.PROTECTED_CELLS,
        fallback = { spec -> SampleData.fallbackLayout(spec) }
    )

    private val _state = MutableStateFlow(GameUiState())
    val state: StateFlow<GameUiState> = _state.asStateFlow()

    private val _events = Channel<RoundResult>(Channel.BUFFERED)
    val events = _events.receiveAsFlow()

    private var currentToken = -1
    private var animationJob: Job? = null
    private var bannerJob: Job? = null
    private var fortuneOnSled = false
    private var fortuneBanked = false

    fun enterField(token: Int) {
        if (token == currentToken) return
        currentToken = token
        beginRound()
    }

    fun pause() {
        animationJob?.cancel()
        bannerJob?.cancel()
    }

    fun openPause() {
        _state.update { it.copy(pauseOpen = true) }
    }

    fun closePause() {
        _state.update { it.copy(pauseOpen = false) }
    }

    fun openQuit() {
        _state.update { it.copy(quitOpen = true) }
    }

    fun closeQuit() {
        _state.update { it.copy(quitOpen = false) }
    }

    fun onGo() {
        val current = _state.value
        if (!current.ready || current.busy || current.pauseOpen || current.quitOpen) return
        if (!turns.forwardLegal(current.cells, current.train)) {
            refuse(current, setOfNotNull(current.forwardCell.takeIf { it >= 0 }), R.string.wall_ahead)
            return
        }
        commit(current, turns.forwardTarget(current.train), current.train.facing)
    }

    fun onTurn(toLeft: Boolean) {
        val current = _state.value
        if (!current.ready || current.busy || current.pauseOpen || current.quitOpen) return
        val preview = if (toLeft) current.leftPreview else current.rightPreview
        val turned = turns.turnHead(current.train, toLeft)
        if (!preview.legal || turned.first < 0) {
            refuse(current, preview.blockedCells.ifEmpty { preview.cells }, R.string.row_too_narrow)
            return
        }
        commit(current, turned.first, turned.second)
    }

    private fun beginRound() {
        animationJob?.cancel()
        bannerJob?.cancel()
        fortuneOnSled = false
        fortuneBanked = false
        val spec = SampleData.specFor(progress.selectedField())
        val difficulty = progress.difficulty()
        val layout = generator(spec)
        val train = Train(
            listOf(SampleData.START_HEAD, SampleData.START_HEAD - 1, SampleData.BARN_CELL),
            Facing.EAST
        )
        val base = GameUiState(
            ready = true,
            fieldIndex = spec.index,
            fieldNameRes = spec.nameRes,
            cells = layout.cells,
            train = train,
            load = 0,
            capacity = spec.capacity,
            plotsTotal = layout.cells.count { it == CellKind.PLOT },
            plotsCleared = 0,
            bundles = 0,
            tripsUsed = 0,
            tripBudget = spec.trips,
            strainLeft = difficulty.strain,
            strainTotal = difficulty.strain,
            score = 0,
            seed = layout.seed,
            generated = layout.generated,
            difficulty = difficulty,
            phase = GamePhase.IDLE
        )
        _state.value = withPreviews(base)
    }

    private fun commit(current: GameUiState, target: Int, facing: Facing) {
        val cells = current.cells.toMutableList()
        var load = current.load
        var bundles = current.bundles
        var trips = current.tripsUsed
        var cleared = current.plotsCleared
        var banner = 0
        var banking = false
        when (cells[target]) {
            CellKind.PLOT -> {
                if (load < current.capacity) {
                    cells[target] = CellKind.STUBBLE
                    load += 1
                    cleared += 1
                } else {
                    banner = R.string.sled_full
                }
            }
            CellKind.FORTUNE -> {
                if (load <= GameConfig.FORTUNE_MAX_LOAD_TO_TAKE) {
                    cells[target] = CellKind.STUBBLE
                    load = minOf(current.capacity, load + GameConfig.FORTUNE_LOAD)
                    fortuneOnSled = true
                    banner = R.string.fortune_taken
                } else {
                    banner = R.string.no_room_fortune
                }
            }
            CellKind.BARN -> {
                if (load > 0) {
                    bundles += load
                    load = 0
                    trips += 1
                    banking = true
                    if (fortuneOnSled) {
                        fortuneBanked = true
                        fortuneOnSled = false
                    }
                    banner = R.string.banked
                }
            }
            else -> Unit
        }
        val moved = mover(current.train, target, facing)
        val next = current.copy(
            cells = cells,
            train = moved,
            load = load,
            bundles = bundles,
            tripsUsed = trips,
            plotsCleared = cleared,
            score = liveScore(bundles, trips, current.tripBudget, current.strainLeft, current),
            popCell = target,
            flashCells = emptySet(),
            bannerRes = banner,
            phase = if (banking) GamePhase.BANKING else GamePhase.MOVING
        )
        _state.value = withPreviews(next)
        scheduleBanner(banner)
        animationJob?.cancel()
        animationJob = viewModelScope.launch {
            delay(if (banking) GameConfig.BANK_ANIM_MS.toLong() else GameConfig.MOVE_ANIM_MS.toLong())
            val settled = _state.value.copy(popCell = -1, phase = GamePhase.IDLE)
            _state.value = settled
            if (banking) checkRoundEnd(settled)
        }
    }

    private fun refuse(current: GameUiState, blocked: Set<Int>, bannerRes: Int) {
        val strain = (current.strainLeft - 1).coerceAtLeast(0)
        val next = current.copy(
            strainLeft = strain,
            flashCells = blocked,
            shakeTick = current.shakeTick + 1,
            bannerRes = bannerRes,
            phase = GamePhase.REFUSED,
            score = liveScore(current.bundles, current.tripsUsed, current.tripBudget, strain, current)
        )
        _state.value = next
        scheduleBanner(bannerRes)
        animationJob?.cancel()
        animationJob = viewModelScope.launch {
            delay(GameConfig.REFUSAL_ANIM_MS.toLong())
            val settled = _state.value.copy(flashCells = emptySet(), phase = GamePhase.IDLE)
            _state.value = settled
            if (settled.strainLeft <= 0) {
                finish(settled, RoundOutcome.OX_SPENT)
            }
        }
    }

    private fun checkRoundEnd(current: GameUiState) {
        val plotsLeft = current.cells.count { it == CellKind.PLOT }
        if (plotsLeft == 0 && current.load == 0) {
            finish(current, RoundOutcome.CLEARED)
            return
        }
        if (current.tripsUsed >= current.tripBudget) {
            finish(current, RoundOutcome.TRIPS_SPENT)
        }
    }

    private fun finish(current: GameUiState, outcome: RoundOutcome) {
        animationJob?.cancel()
        bannerJob?.cancel()
        val tripsLeft = (current.tripBudget - current.tripsUsed).coerceAtLeast(0)
        val score = scorer(
            bundles = current.bundles,
            fortuneBanked = fortuneBanked,
            tripsLeft = tripsLeft,
            strainLeft = current.strainLeft,
            difficulty = current.difficulty
        )
        val previousBest = progress.bestScore()
        val unlockTarget = current.fieldIndex + 2
        val unlocked = outcome == RoundOutcome.CLEARED &&
            unlockTarget <= GameConfig.FIELD_COUNT &&
            unlockTarget > progress.unlockedField()
        val result = RoundResult(
            outcome = outcome,
            fieldIndex = current.fieldIndex,
            bundles = current.bundles,
            fortuneBanked = fortuneBanked,
            tripsUsed = current.tripsUsed,
            tripBudget = current.tripBudget,
            strainLeft = current.strainLeft,
            strainTotal = current.strainTotal,
            score = score,
            isNewBest = score > previousBest,
            unlockedNext = unlocked,
            difficulty = current.difficulty
        )
        _state.value = current.copy(phase = GamePhase.FINISHED, score = score)
        progress.record(result)
        viewModelScope.launch {
            _events.send(result)
        }
    }

    private fun scheduleBanner(bannerRes: Int) {
        bannerJob?.cancel()
        if (bannerRes == 0) return
        bannerJob = viewModelScope.launch {
            delay(GameConfig.BANNER_MS)
            _state.update { if (it.bannerRes == bannerRes) it.copy(bannerRes = 0) else it }
        }
    }

    private fun liveScore(
        bundles: Int,
        tripsUsed: Int,
        tripBudget: Int,
        strainLeft: Int,
        current: GameUiState
    ): Int = scorer(
        bundles = bundles,
        fortuneBanked = fortuneBanked,
        tripsLeft = (tripBudget - tripsUsed).coerceAtLeast(0),
        strainLeft = strainLeft,
        difficulty = current.difficulty
    )

    private fun withPreviews(source: GameUiState): GameUiState {
        val radius = turns.swingRadius(source.load)
        val left = turns.preview(source.cells, source.train, source.load, true)
        val right = turns.preview(source.cells, source.train, source.load, false)
        val forwardCell = turns.forwardTarget(source.train)
        return source.copy(
            radius = radius,
            leftPreview = left,
            rightPreview = right,
            forwardLegal = turns.forwardLegal(source.cells, source.train),
            forwardCell = forwardCell
        )
    }
}
