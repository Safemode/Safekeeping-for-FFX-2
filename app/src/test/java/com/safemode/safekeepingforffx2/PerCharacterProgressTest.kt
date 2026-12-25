package com.safemode.safekeepingforffx2

import com.safemode.safekeepingforffx2.data.local.ChecklistProgressEntity
import com.safemode.safekeepingforffx2.data.reference.AlBhedPrimers
import com.safemode.safekeepingforffx2.data.reference.BlueBullets
import com.safemode.safekeepingforffx2.data.reference.DressphereAbilities
import com.safemode.safekeepingforffx2.data.reference.Gullwing
import com.safemode.safekeepingforffx2.data.repository.ChecklistRepository
import com.safemode.safekeepingforffx2.domain.ProgressCount
import com.safemode.safekeepingforffx2.ui.navigation.AllLists
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PerCharacterProgressTest {

    private val abilities = DressphereAbilities.category

    /** Known to everyone, and known to Yuna alone. */
    private val shared = abilities.items.first { it.characters == null }
    private val yunaOnly = abilities.items.first { it.characters == setOf(Gullwing.YUNA) }

    private fun rows(vararg ticks: Pair<Gullwing, String>) = ticks.map { (character, id) ->
        ChecklistProgressEntity(abilities.progressKey(character), id, true, 0)
    }

    @Test
    fun `only the lists about learning abilities are per character`() {
        assertEquals(
            setOf(DressphereAbilities.CATEGORY_ID, BlueBullets.CATEGORY_ID),
            AllLists.categories.filter { it.perCharacter }.map { it.id }.toSet()
        )
    }

    @Test
    fun `each character's ticks are stored under a key of their own`() {
        assertEquals("dressphere_abilities_yuna", abilities.progressKey(Gullwing.YUNA))
        val keys = abilities.progressParts.map { it.first }
        assertEquals(Gullwing.entries.size, keys.toSet().size)
        // None may land on the shared key, or one character's ticks would show for another.
        assertFalse(abilities.id in keys)
    }

    @Test
    fun `other lists ignore the character and keep their own key`() {
        assertEquals(AlBhedPrimers.CATEGORY_ID, AlBhedPrimers.category.progressKey(Gullwing.RIKKU))
        assertEquals(AlBhedPrimers.items, AlBhedPrimers.category.itemsFor(Gullwing.RIKKU))
    }

    @Test
    fun `each character has a special dressphere of her own`() {
        val special = Gullwing.entries.associateWith { character ->
            abilities.itemsFor(character).mapNotNull { it.section?.substringBefore(" - ") }.toSet()
                .intersect(setOf("Floral Fallal", "Machina Maw", "Full Throttle"))
        }
        assertEquals(setOf("Floral Fallal"), special[Gullwing.YUNA])
        assertEquals(setOf("Machina Maw"), special[Gullwing.RIKKU])
        assertEquals(setOf("Full Throttle"), special[Gullwing.PAINE])
    }

    @Test
    fun `a shared ability is done everywhere only once all three have it`() {
        val two = mapOf(
            abilities.progressKey(Gullwing.YUNA) to setOf(shared.id),
            abilities.progressKey(Gullwing.RIKKU) to setOf(shared.id)
        )
        assertFalse(shared.id in abilities.checkedEverywhere(two))
        assertTrue(shared.id in abilities.checkedEverywhere(two + (abilities.progressKey(Gullwing.PAINE) to setOf(shared.id))))
    }

    @Test
    fun `an ability only one character has needs only her`() {
        val ticks = mapOf(abilities.progressKey(Gullwing.YUNA) to setOf(yunaOnly.id))
        assertEquals(setOf(yunaOnly.id), abilities.checkedEverywhere(ticks))
    }

    @Test
    fun `progress counts every character's copy and nobody else's`() = runTest {
        val repository = ChecklistRepository(
            FakeChecklistDao(
                rows(Gullwing.YUNA to shared.id, Gullwing.RIKKU to shared.id, Gullwing.YUNA to yunaOnly.id)
            )
        )
        val expectedTotal = Gullwing.entries.sumOf { abilities.itemsFor(it).size }

        assertEquals(ProgressCount(3, expectedTotal), repository.observeProgress(abilities).first())
        assertEquals(expectedTotal, abilities.totalCount)
    }
}
