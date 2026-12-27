package com.safemode.safekeepingforffx2

import com.safemode.safekeepingforffx2.data.reference.Accessories
import com.safemode.safekeepingforffx2.data.reference.Bribes
import com.safemode.safekeepingforffx2.data.reference.ItemList
import com.safemode.safekeepingforffx2.data.reference.ReferenceItem
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class BribesTest {

    private val accessories = Accessories.items.map { it.title }.toSet()
    private val known = accessories + ItemList.items.map { it.title }

    /** The "; " between sources, not one inside a source, as in "Chocobo (strong type; Fiend Arena)". */
    private val outsideBrackets = Regex("""; (?![^(]*\))""")

    /** "Gives X-Potion x10, rarely x12." gives X-Potion. */
    private fun gives(item: ReferenceItem): Set<String> = item.detail.lines().first()
        .removePrefix("Gives ").removeSuffix(".").split(", rarely ")
        .map { it.replace(Regex("""(^| )x\d+$"""), "") }.filter { it.isNotEmpty() }.toSet()

    private fun givesOversouled(item: ReferenceItem): Set<String> =
        item.detail.lines().getOrNull(1)?.removePrefix("Oversouled: ")?.removeSuffix(".")
            ?.split(", ")?.toSet().orEmpty()

    @Test
    fun `every fiend has a price and gives items that exist`() {
        Bribes.items.forEach { item ->
            assertTrue(item.title, Regex("""\d{1,3}(,\d{3})* gil""").matches(item.tag.orEmpty()))
            assertTrue(item.title, item.detail.startsWith("Gives "))
            assertEquals(item.title, emptySet<String>(), gives(item) + givesOversouled(item) - known)
        }
    }

    @Test
    fun `fiends are in alphabetical order`() {
        val names = Bribes.items.map { it.title.lowercase() }
        assertEquals(names.sorted(), names)
    }

    @Test
    fun `bribes agree with the accessory list, both ways`() {
        val fromAccessories = Accessories.items.flatMap { accessory ->
            val sources = Regex("""Bribe: (.*?)(?:\. [A-Z][a-z]+: |\.?$)""").find(accessory.detail)
                ?.groupValues?.get(1)?.split(outsideBrackets).orEmpty()
            // Fiend Arena opponents are a list of their own, so they are left out here.
            sources.filterNot { "Fiend Arena" in it }.map { it to accessory.title }
        }.toSet()
        val fromBribes = Bribes.items.flatMap { item ->
            (gives(item) intersect accessories).map { item.title to it } +
                givesOversouled(item).map { "${item.title} (Oversoul)" to it }
        }.toSet()
        // The accessory list only knows these two from the Fiend Arena.
        val arenaOnly = setOf("Critical Bug", "Insect Matriarch")
        assertEquals(fromAccessories, fromBribes.filterNot { it.first in arenaOnly }.toSet())
    }
}
