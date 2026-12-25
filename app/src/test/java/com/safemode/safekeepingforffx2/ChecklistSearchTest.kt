package com.safemode.safekeepingforffx2

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.emptyPreferences
import com.safemode.safekeepingforffx2.data.reference.Creatures
import com.safemode.safekeepingforffx2.data.repository.ChecklistRepository
import com.safemode.safekeepingforffx2.data.repository.FavoritesRepository
import com.safemode.safekeepingforffx2.data.repository.SettingsRepository
import com.safemode.safekeepingforffx2.ui.screens.checklist.ChecklistViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class ChecklistSearchTest {

    private class FakePreferences : DataStore<Preferences> {
        override val data = MutableStateFlow(emptyPreferences())
        override suspend fun updateData(transform: suspend (t: Preferences) -> Preferences) =
            transform(data.value).also { data.value = it }
    }

    private val dispatcher = StandardTestDispatcher()

    @Before
    fun setUp() = Dispatchers.setMain(dispatcher)

    @After
    fun tearDown() = Dispatchers.resetMain()

    @Test
    fun `the search field keeps up with typing before the list is rebuilt`() = runTest(dispatcher) {
        val viewModel = ChecklistViewModel(
            ChecklistRepository(FakeChecklistDao()),
            SettingsRepository(FakePreferences()),
            FavoritesRepository(FakeFavoriteDao()),
            Creatures.category
        )
        backgroundScope.launch { viewModel.uiState.collect {} }
        advanceUntilIdle()

        // Each key lands on what the field shows, with no time for the list to catch up.
        "Zalamander".forEach { viewModel.setQuery(viewModel.query.value + it) }
        assertEquals("Zalamander", viewModel.query.value)
        assertEquals("", viewModel.uiState.value.query)

        advanceUntilIdle()
        assertEquals("Zalamander", viewModel.uiState.value.query)
        assertEquals(listOf("Zalamander"), viewModel.uiState.value.visibleItems.map { it.title })
    }
}
