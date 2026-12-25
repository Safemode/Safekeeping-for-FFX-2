package com.safemode.safekeepingforffx2

import com.safemode.safekeepingforffx2.data.reference.Gullwing
import com.safemode.safekeepingforffx2.ui.screens.checklist.ChecklistCharacterMemory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertSame
import org.junit.Test

class ChecklistCharacterMemoryTest {

    @Test
    fun `a list finds the character it was left on`() {
        val memory = ChecklistCharacterMemory()
        memory.forCategory("dressphere_abilities").value = Gullwing.PAINE

        // A new ViewModel for the same list - the one built when the player comes back - reads the same.
        assertSame(memory.forCategory("dressphere_abilities"), memory.forCategory("dressphere_abilities"))
        assertEquals(Gullwing.PAINE, memory.forCategory("dressphere_abilities").value)
    }

    @Test
    fun `each list keeps its own character`() {
        val memory = ChecklistCharacterMemory()
        memory.forCategory("dressphere_abilities").value = Gullwing.RIKKU
        assertEquals(Gullwing.YUNA, memory.forCategory("another_list").value)
    }
}
