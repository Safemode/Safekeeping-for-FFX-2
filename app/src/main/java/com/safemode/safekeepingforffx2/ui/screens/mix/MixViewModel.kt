package com.safemode.safekeepingforffx2.ui.screens.mix

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.safemode.safekeepingforffx2.data.reference.MixCombination
import com.safemode.safekeepingforffx2.data.reference.MixIngredient
import com.safemode.safekeepingforffx2.data.reference.MixResult
import com.safemode.safekeepingforffx2.data.reference.MixTable
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/** Which of the two slots a pick is for. */
enum class MixSlot { FIRST, SECOND }

/**
 * The calculator's two questions, one at a time: what do these two items make, or how do I make this
 * result. Each keeps its own answer, so switching back and forth loses nothing.
 */
enum class MixMode(val label: String) {
    COMBINE("Combine"),
    FIND_RECIPE("Find recipe")
}

data class MixUiState(
    val mode: MixMode = MixMode.COMBINE,
    val first: MixIngredient? = null,
    val second: MixIngredient? = null,
    /** The result being looked up in reverse, independent of the two slots. */
    val browsedResult: MixResult? = null,
    val combinations: List<MixCombination> = emptyList()
) {
    val result: MixResult? = resultFor(first, second)

    /** What the same two items make picked the other way round, or null when that changes nothing. */
    val swappedResult: MixResult? = resultFor(second, first).takeIf { it != result }

    private fun resultFor(a: MixIngredient?, b: MixIngredient?): MixResult? =
        if (a == null || b == null) null else MixTable.resultFor(a, b)
}

/** Pure lookup over [MixTable]: nothing here is stored or tracked. */
class MixViewModel(private val background: CoroutineDispatcher = Dispatchers.Default) : ViewModel() {

    private val _uiState = MutableStateFlow(MixUiState())
    val uiState = _uiState.asStateFlow()

    /** The reverse lookup in flight, cancelled when another starts so an older one can't land last. */
    private var browseJob: Job? = null

    /** Reverse lookup, off the main thread: it goes through every pair there is. */
    fun browse(result: MixResult) {
        browseJob?.cancel()
        browseJob = viewModelScope.launch {
            val combinations = withContext(background) { MixTable.combinationsFor(result) }
            _uiState.update { it.copy(browsedResult = result, combinations = combinations) }
        }
    }

    fun stopBrowsing() {
        browseJob?.cancel()
        _uiState.update { it.copy(browsedResult = null, combinations = emptyList()) }
    }

    fun setMode(mode: MixMode) {
        _uiState.update { it.copy(mode = mode) }
    }

    fun choose(slot: MixSlot, ingredient: MixIngredient) {
        _uiState.update {
            when (slot) {
                MixSlot.FIRST -> it.copy(first = ingredient)
                MixSlot.SECOND -> it.copy(second = ingredient)
            }
        }
    }

    /**
     * Loads one pair from a reverse lookup into the slots, in the order that makes the result, and
     * switches to Combine.
     */
    fun useCombination(anchor: MixIngredient, partner: MixIngredient) {
        _uiState.update { it.copy(mode = MixMode.COMBINE, first = anchor, second = partner) }
    }

    fun swap() {
        _uiState.update { it.copy(first = it.second, second = it.first) }
    }

    fun clear() {
        _uiState.update { it.copy(first = null, second = null) }
    }

    companion object {
        val Factory = viewModelFactory { initializer { MixViewModel() } }
    }
}
