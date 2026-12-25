package com.safemode.safekeepingforffx2

import com.safemode.safekeepingforffx2.data.reference.ArenaCups
import com.safemode.safekeepingforffx2.data.reference.Bestiary
import com.safemode.safekeepingforffx2.data.reference.Creatures
import com.safemode.safekeepingforffx2.data.reference.DressphereAbilities
import com.safemode.safekeepingforffx2.data.reference.FiendTales
import com.safemode.safekeepingforffx2.data.reference.GameVersion
import com.safemode.safekeepingforffx2.data.reference.Playthrough
import com.safemode.safekeepingforffx2.data.reference.StoryCompletion
import com.safemode.safekeepingforffx2.data.reference.StoryPath
import com.safemode.safekeepingforffx2.data.reference.Trophies
import com.safemode.safekeepingforffx2.ui.navigation.AllLists
import org.junit.Assert.assertEquals
import org.junit.Assert.assertSame
import org.junit.Assert.assertTrue
import org.junit.Test

class PlaythroughTest {

    private val original = Playthrough(version = GameVersion.ORIGINAL_PS2)

    @Test
    fun `the default is the HD Remaster on the side that reaches 100 percent`() {
        assertEquals(Playthrough(GameVersion.INTERNATIONAL_HD, StoryPath.YOUTH_LEAGUE), Playthrough())
    }

    @Test
    fun `the original release drops the lists the International version added`() {
        val gone = AllLists.categories.filterNot { it.isAvailableOn(original.version) }.map { it.id }.toSet()
        assertEquals(
            setOf(Trophies.CATEGORY_ID, Creatures.CATEGORY_ID, FiendTales.CATEGORY_ID, ArenaCups.CATEGORY_ID),
            gone
        )
        // Shinra's Bestiary is in every version.
        assertTrue(Bestiary.category.isAvailableOn(original.version))
    }

    @Test
    fun `the original release has no Psychic or Festivalist abilities`() {
        val sections = DressphereAbilities.category.forPlaythrough(original).items.mapNotNull { it.section }
        assertTrue(sections.none { it == "Psychic" || it == "Festivalist" })
        assertTrue(sections.any { it == "Songstress" })
    }

    @Test
    fun `switching sides swaps scenes without touching the shared ones`() {
        val league = StoryCompletion.category.forPlaythrough(Playthrough(path = StoryPath.YOUTH_LEAGUE))
        val yevon = StoryCompletion.category.forPlaythrough(Playthrough(path = StoryPath.NEW_YEVON))
        val shared = StoryCompletion.items.filter { it.path == null }.map { it.id }.toSet()

        assertEquals(shared, league.items.map { it.id }.toSet() intersect yevon.items.map { it.id }.toSet())
    }

    @Test
    fun `a list with nothing to leave out is handed back as it is`() {
        assertSame(Bestiary.category, Bestiary.category.forPlaythrough(original))
    }
}
