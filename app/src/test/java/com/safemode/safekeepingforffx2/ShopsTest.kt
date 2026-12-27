package com.safemode.safekeepingforffx2

import com.safemode.safekeepingforffx2.data.reference.Accessories
import com.safemode.safekeepingforffx2.data.reference.GarmentGrids
import com.safemode.safekeepingforffx2.data.reference.ItemList
import com.safemode.safekeepingforffx2.data.reference.KeyItems
import com.safemode.safekeepingforffx2.data.reference.ReferenceItem
import com.safemode.safekeepingforffx2.data.reference.Shops
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ShopsTest {

    private val accessories = Accessories.items.map { it.title }.toSet()
    private val known = accessories + (ItemList.items + GarmentGrids.items + KeyItems.items).map { it.title }

    /** One accessory sold in one place, during one chapter unless the price is in credits. */
    private data class Sale(val accessory: String, val place: String, val chapter: Int?, val price: String)

    private val pricedLine = Regex("""^([^:]+): (\d{1,3}(?:,\d{3})* (?:gil|credits))(.*)$""")

    private fun prices(item: ReferenceItem): List<MatchResult> =
        item.detail.lines().mapNotNull { pricedLine.find(it) }

    /** "Ch. 3, 5" is 3 and 5. "not Ch. 4" is all but that one. */
    private fun chapters(text: String): List<Int?> = when {
        "Any time" in text || "any time" in text -> listOf(1, 2, 3, 4, 5)
        "not Ch. 4" in text -> listOf(1, 2, 3, 5)
        else -> Regex("""Ch\. (\d(?:, \d)*)""").find(text)!!.groupValues[1].split(", ").map { it.toInt() }
    }

    /** The accessory list's name for each shop. */
    private val placeById = mapOf(
        "celsius_barkeep" to "Celsius", "besaid" to "Besaid Village", "kilika_port" to "Kilika Port",
        "miihen" to "Mi'ihen Highroad", "guadosalam" to "Guadosalam", "thunder" to "Thunder Plains",
        "macalania_oaka" to "O'aka", "macalania_wantz" to "Wantz", "macalania" to "Al Bhed",
        "bikanel_oasis" to "Bikanel Oasis", "bikanel" to "Bikanel", "calm_open_air" to "Open Air, Inc.",
        "calm_argent" to "Argent, Inc.", "calm" to "Calm Lands", "zanarkand" to "Zanarkand Dome"
    )

    private fun fromAccessories(accessory: ReferenceItem): List<Sale> {
        val sources = Regex("""Shop: (.*?)(?:\. [A-Z][a-z]+: |\.?$)""").find(accessory.detail)
            ?.groupValues?.get(1)?.split("; ").orEmpty()
        return sources.flatMap { source ->
            val price = Regex("""\d{1,3}(,\d{3})* (gil|credits)""").find(source)!!.value
            if (price.endsWith("credits")) {
                return@flatMap listOf(Sale(accessory.title, source.substringBefore(", $price"), null, price))
            }
            val names = source.substringBefore(", $price")
            val places = if (names.startsWith("Lake Macalania")) {
                listOf("O'aka", "Wantz", "Al Bhed").filter { it in names }
            } else {
                listOf(names.substringBefore(" (").removeSuffix(" Agency"))
            }
            places.flatMap { place -> chapters(names).map { Sale(accessory.title, place, it, price) } }
        }
    }

    private fun fromShop(item: ReferenceItem): List<Sale> {
        val sold = prices(item).filter { it.groupValues[1] in accessories }
        if (sold.isEmpty()) return emptyList()
        val place = placeById.entries.first { item.id.startsWith("shop_${it.key}") }.value
        val chapters = if (item.tag == "Credits") listOf(null) else chapters(item.tag!!)
        return sold.flatMap { line ->
            chapters.map { Sale(line.groupValues[1], place, it, line.groupValues[2]) }
        }
    }

    @Test
    fun `everything for sale exists`() {
        val sold = Shops.items.flatMap { prices(it) }.map { it.groupValues[1] }.toSet()
        assertEquals(emptySet<String>(), sold - known)
        assertTrue(sold.size > 80)
    }

    @Test
    fun `accessories agree with the accessory list, both ways`() {
        val expected = Accessories.items.flatMap { fromAccessories(it) }
        val actual = Shops.items.flatMap { fromShop(it) }
        assertEquals("missing", emptySet<Sale>(), expected.toSet() - actual.toSet())
        assertEquals("extra", emptySet<Sale>(), actual.toSet() - expected.toSet())
        assertEquals(actual.size, actual.toSet().size)
    }

    @Test
    fun `publicity levels agree with the accessory list`() {
        val level = Regex("""ublicity level (\d)""")
        Shops.items.filter { it.tag == "Credits" }.forEach { shop ->
            prices(shop).filter { it.groupValues[1] in accessories }.forEach { line ->
                val name = line.groupValues[1]
                val source = Accessories.items.first { it.title == name }.detail
                    .substringAfter("${shop.title}, ").substringBefore(";").substringBefore(". ")
                assertEquals(
                    name,
                    level.find(source)?.groupValues?.get(1),
                    level.find(line.groupValues[3])?.groupValues?.get(1)
                )
            }
        }
    }

    @Test
    fun `standard items cost what the item list says`() {
        prices(Shops.items.first()).forEach { line ->
            val item = ItemList.items.first { it.title == line.groupValues[1] }
            assertTrue(item.title, "Costs ${line.groupValues[2]}." in item.detail)
        }
    }

    @Test
    fun `every shop belongs to a town and says when it is open`() {
        Shops.items.forEach { assertTrue(it.id, it.section != null) }
        Shops.items.drop(1).forEach { assertTrue(it.id, it.tag != null) }
    }
}
