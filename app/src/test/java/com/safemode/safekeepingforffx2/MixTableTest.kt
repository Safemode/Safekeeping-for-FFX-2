package com.safemode.safekeepingforffx2

import com.safemode.safekeepingforffx2.data.reference.ItemList
import com.safemode.safekeepingforffx2.data.reference.MixResult
import com.safemode.safekeepingforffx2.data.reference.MixTable
import com.safemode.safekeepingforffx2.ui.screens.mix.MixUiState
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class MixTableTest {

    private val items = MixTable.ingredients.associateBy { it.name }

    private fun mix(first: String, second: String) =
        MixTable.resultFor(items.getValue(first), items.getValue(second)).label

    private val everyPair = MixTable.ingredients.flatMap { a -> MixTable.ingredients.map { b -> a to b } }

    @Test
    fun `every item in the item list can be mixed, once`() {
        assertEquals(ItemList.items.map { it.title }.sorted(), MixTable.ingredients.map { it.name }.sorted())
    }

    @Test
    fun `every pair makes something, and each result comes up as often as it should`() {
        val expected = mapOf(
            "Abaddon Flame" to 22,
            "Aqua Toxin" to 32,
            "Archangel" to 31,
            "Black Hole" to 172,
            "Black Ice" to 32,
            "Blaster Mine" to 370,
            "Brimstone" to 32,
            "Burning Soul" to 81,
            "Chocobo Wing" to 51,
            "Cluster Bomb" to 232,
            "Dark Rain" to 22,
            "Electroshock" to 32,
            "Fantasy Phoenix" to 4,
            "Final Elixir" to 126,
            "Final Phoenix" to 99,
            "Final Wall" to 112,
            "Firestorm" to 46,
            "Flash Flood" to 46,
            "Grand Slam" to 38,
            "Hazardous Shell" to 170,
            "Heat Blaster" to 13,
            "Hero Drink" to 15,
            "Hi-Potion" to 16,
            "Hi-Wall" to 51,
            "Icefall" to 46,
            "Krysta" to 22,
            "Lightning Bolt" to 81,
            "Mega Cocktail" to 218,
            "Mega Mana" to 88,
            "Mega Phoenix" to 18,
            "Mega Vitality" to 88,
            "Mega-Potion" to 348,
            "Miracle Drink" to 130,
            "Nega Burst" to 49,
            "Panacea" to 61,
            "Pineapple" to 21,
            "Potato Masher" to 195,
            "Remedy" to 68,
            "Rolling Thunder" to 46,
            "Snow Flurry" to 13,
            "Soul Sea" to 8,
            "Soul Spring" to 81,
            "Sunburst" to 130,
            "Tallboy" to 16,
            "Thunderblast" to 22,
            "Thunderbolt" to 13,
            "Tidal Wave" to 81,
            "Ultra Cure" to 106,
            "Ultra Potion" to 510,
            "Wall" to 102,
            "Waterfall" to 13,
            "White Hole" to 124,
            "Winter Storm" to 81
        )
        assertEquals(68 * 68, expected.values.sum())
        assertEquals(
            expected,
            everyPair.groupingBy { (a, b) -> MixTable.resultFor(a, b).label }.eachCount()
        )
        assertEquals(MixResult.entries.size, expected.size)
    }

    @Test
    fun `known recipes come out right`() {
        listOf(
            Triple("Potion", "Potion", "Hi-Potion"),
            Triple("Potion", "Hi-Potion", "Mega-Potion"),
            Triple("Potion", "Elixir", "Ultra Potion"),
            Triple("Ether", "Holy Water", "Mega-Potion"),
            Triple("Megalixir", "Megalixir", "Final Elixir"),
            Triple("Megalixir", "Phoenix Down", "Fantasy Phoenix"),
            Triple("Dark Matter", "Grenade", "Miracle Drink"),
            Triple("Mana Tonic", "Bomb Core", "Mega Cocktail"),
            Triple("Chocobo Wing", "Stamina Tablet", "Final Wall"),
            Triple("Three Stars", "Candle of Life", "Grand Slam"),
            Triple("Supreme Gem", "Fish Scale", "Sunburst"),
            Triple("Chocobo Feather", "Remedy", "Chocobo Wing"),
            Triple("Remedy", "Antidote", "Panacea"),
            Triple("Bomb Fragment", "Antarctic Wind", "Pineapple"),
            Triple("Mana Tablet", "Stamina Tablet", "Soul Sea")
        ).forEach { (first, second, result) -> assertEquals("$first + $second", result, mix(first, second)) }
    }

    @Test
    fun `order only matters between equally strong items`() {
        assertEquals("Blaster Mine", mix("Poison Fang", "Holy Water"))
        assertEquals("Archangel", mix("Holy Water", "Poison Fang"))
        everyPair.filter { (a, b) -> MixTable.resultFor(a, b) != MixTable.resultFor(b, a) }
            .forEach { (a, b) -> assertEquals("${a.name} + ${b.name}", a.strength, b.strength) }
    }

    @Test
    fun `the reverse lookup lists every pair exactly once, in an order that works`() {
        MixTable.results.forEach { result ->
            val listed = MixTable.combinationsFor(result).flatMap { combination ->
                combination.partners.flatMap { partner ->
                    val pair = combination.anchor to partner
                    if (combination.anchorFirst || combination.anchor == partner) {
                        listOf(pair)
                    } else {
                        listOf(pair, partner to combination.anchor)
                    }
                }
            }
            val making = everyPair.filter { (a, b) -> MixTable.resultFor(a, b) == result }
            assertEquals(result.label, making.size, listed.size)
            assertEquals(result.label, making.toSet(), listed.toSet())
        }
    }

    @Test
    fun `combinations have ids of their own`() {
        MixTable.results.forEach { result ->
            val ids = MixTable.combinationsFor(result).map { it.id }
            assertEquals(result.label, ids.size, ids.toSet().size)
        }
    }

    @Test
    fun `the screen warns about order only when it changes the result`() {
        val fang = items.getValue("Poison Fang")
        val water = items.getValue("Holy Water")
        assertEquals(MixResult.ARCHANGEL, MixUiState(first = fang, second = water).swappedResult)
        assertNull(MixUiState(first = fang, second = fang).swappedResult)
        assertNull(MixUiState(first = items["Potion"], second = items["Elixir"]).swappedResult)
        assertNull(MixUiState(first = fang).result)
    }

    @Test
    fun `text is plain and says something`() {
        MixResult.entries.forEach {
            assertTrue(it.name, it.effect.endsWith("."))
            assertTrue(it.name, (it.label + it.effect).all { char -> char in ' '..'~' })
        }
    }
}
