package com.safemode.safekeepingforffx2

import com.safemode.safekeepingforffx2.data.reference.CampaignReplies
import com.safemode.safekeepingforffx2.data.reference.ReferenceItem
import com.safemode.safekeepingforffx2.data.reference.SideQuests
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class CampaignRepliesTest {

    private val items = CampaignReplies.items

    private fun ReferenceItem.chapter() = section!!.substringAfter("Chapter ").take(1).toInt()

    private fun ReferenceItem.reply(campaign: String) =
        Regex("$campaign: reply (\\d)").find(detail)?.groupValues?.get(1)?.toInt()

    @Test
    fun `everyone has a publicity reply, and the ones for marriage are marked`() {
        items.forEach { item ->
            assertTrue(item.id, item.reply("Publicity") in 1..5)
            val marriage = item.reply("Marriage")
            assertEquals(item.id, if (marriage == null) null else "Both", item.tag)
            assertTrue(item.id, marriage == null || marriage in 1..5)
        }
    }

    @Test
    fun `a person gives the same answers in every chapter`() {
        items.groupBy { Triple(it.section!!.substringAfter(" - ").substringBefore(","), it.title, it.location) }
            .forEach { (who, visits) ->
                assertEquals("$who", 1, visits.map { it.reply("Publicity") to it.reply("Marriage") }.toSet().size)
            }
    }

    @Test
    fun `the totals in the note add up`() {
        assertEquals(94, items.count { it.chapter() in 2..4 })
        assertTrue(items.count { it.chapter() in 2..4 } * 5 > 400)
        assertTrue(items.count { it.chapter() in 2..4 && it.tag == "Both" } >= 15)
    }

    @Test
    fun `there are twelve monkey pairs, in order`() {
        val pairs = SideQuests.items.filter { it.id.startsWith("side_monkey_") }
        assertEquals((1..12).map { "Pair $it" }, pairs.map { it.tag })
        val names = pairs.flatMap { it.title.split(" and ") }
        assertEquals(24, names.toSet().size)
        pairs.forEach { pair -> pair.title.split(" and ").forEach { assertTrue(it, "$it: " in pair.location) } }
    }
}
