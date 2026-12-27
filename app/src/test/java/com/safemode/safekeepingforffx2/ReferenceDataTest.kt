package com.safemode.safekeepingforffx2

import com.safemode.safekeepingforffx2.data.reference.*
import com.safemode.safekeepingforffx2.ui.navigation.AllLists
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** Checks every list the app ships against the rules they all share, and pins the sizes of each. */
class ReferenceDataTest {

    private val categories = AllLists.categories

    private fun texts(category: ChecklistCategory): List<Pair<String, String>> =
        category.items.flatMap { item ->
            listOfNotNull(item.title, item.location, item.detail, item.section, item.tag)
                .map { item.id to it }
        } + listOfNotNull(category.label, category.note).map { category.id to it } +
            category.sectionNotes.flatMap { listOf(category.id to it.key, category.id to it.value) }

    @Test
    fun `list ids are distinct and item ids are unique inside each list`() {
        assertEquals(categories.size, categories.map { it.id }.toSet().size)
        categories.forEach { category ->
            val repeated = category.items.groupingBy { it.id }.eachCount().filterValues { it > 1 }.keys
            assertEquals(category.id, emptySet<String>(), repeated)
        }
    }

    @Test
    fun `text is plain ASCII, so no long dashes or curly quotes slip in`() {
        categories.flatMap(::texts).forEach { (id, text) ->
            assertTrue("$id: $text", text.all { it.code in 32..126 || it == '\n' })
        }
    }

    @Test
    fun `text has no stray spacing or doubled punctuation`() {
        val slips = Regex("""  |\.\.|,,| [.,;:]|\.;|;\.|^\s|\s$""")
        // Line by line, since a detail can give each place its own line. None may be empty.
        val found = categories.flatMap(::texts).filter { (_, text) ->
            text.isNotEmpty() && text.lines().any { it.isEmpty() || slips.containsMatchIn(it) }
        }
        assertEquals(emptyList<Pair<String, String>>(), found)
    }

    @Test
    fun `every entry has a name and says something`() {
        categories.forEach { category ->
            category.items.forEach { item ->
                assertTrue(item.id, item.title.isNotBlank())
                assertTrue(item.id, item.detail.isNotBlank() || item.location.isNotBlank())
            }
        }
    }

    @Test
    fun `group notes belong to a group that exists`() {
        categories.forEach { category ->
            val sections = category.items.mapNotNull { it.section }.toSet()
            assertEquals(category.id, emptySet<String>(), category.sectionNotes.keys - sections)
        }
    }

    @Test
    fun `lists that fold have a group for every entry`() {
        categories.filter { it.collapsible }.forEach { category ->
            assertTrue(category.id, category.items.all { it.section != null })
        }
    }

    @Test
    fun `groups are not split in two`() {
        // Two runs of the same section would merge on screen and show the entries out of order.
        categories.forEach { category ->
            val runs = category.items.map { it.section }.fold(emptyList<String?>()) { acc, section ->
                if (acc.lastOrNull() == section && acc.isNotEmpty()) acc else acc + section
            }
            assertEquals(category.id, runs.size, runs.toSet().size)
        }
    }

    @Test
    fun `lists hold what the game has`() {
        assertEquals(19, Dresspheres.items.size)
        assertEquals(64, GarmentGrids.items.size)
        assertEquals(128, Accessories.items.size)
        assertEquals(16, BlueBullets.items.size)
        assertEquals(10, CrimsonSpheres.items.size)
        assertEquals(15, EpisodeCompletes.items.size)
        assertEquals(35, Trophies.items.size)
        assertEquals(131, Bestiary.items.size)
        assertEquals(166, Bribes.items.size)
    }

    @Test
    fun `the original release has 17 dresspheres and 60 grids`() {
        val original = Playthrough(version = GameVersion.ORIGINAL_PS2)
        assertEquals(17, Dresspheres.category.forPlaythrough(original).items.size)
        assertEquals(60, GarmentGrids.category.forPlaythrough(original).items.size)
    }

    @Test
    fun `the ten gatekeepers come to ten`() {
        val gatekeepers = SideQuests.items.filter { it.section == "Ten gatekeepers" }
        // Areq and Arroja are met together, so nine entries cover all ten.
        assertEquals(9, gatekeepers.size)
        assertTrue(gatekeepers.any { it.title == "Areq and Arroja" })
    }

    @Test
    fun `every crimson sphere that can be lost is flagged`() {
        val missable = CrimsonSpheres.items.filter { it.caution == Caution.Missable }.map { it.title }
        assertEquals(listOf(1, 4, 5, 9).map { "Crimson Sphere $it" }, missable)
    }

    @Test
    fun `each oversoul family says how many kills it takes`() {
        val families = Bestiary.items.mapNotNull { it.section }.toSet() - "Always oversouled or unique"
        assertEquals(families, Bestiary.category.sectionNotes.keys)
    }
}
