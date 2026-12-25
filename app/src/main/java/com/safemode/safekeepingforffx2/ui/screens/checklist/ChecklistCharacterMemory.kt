package com.safemode.safekeepingforffx2.ui.screens.checklist

import com.safemode.safekeepingforffx2.data.reference.Gullwing
import java.util.concurrent.ConcurrentHashMap
import kotlinx.coroutines.flow.MutableStateFlow

/**
 * Which character each per-character list is showing, held for as long as the app runs. A list's
 * ViewModel is cleared when the player leaves it, so a character kept only there would go back to
 * Yuna on every visit. In memory only: a cold start opens on her.
 */
class ChecklistCharacterMemory {

    private val selected = ConcurrentHashMap<String, MutableStateFlow<Gullwing>>()

    /** The selection for [categoryId], shared by every ViewModel that list gets. */
    fun forCategory(categoryId: String): MutableStateFlow<Gullwing> =
        selected.getOrPut(categoryId) { MutableStateFlow(Gullwing.YUNA) }
}
