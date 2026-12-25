package com.safemode.safekeepingforffx2.data.reference

/**
 * The three playable characters. Each learns dressphere abilities on her own, so lists about learning
 * keep a set of ticks per character.
 *
 * The name is part of a storage key, see [ChecklistCategory.progressKey], so it must never change.
 */
enum class Gullwing(val displayName: String) {
    YUNA("Yuna"),
    RIKKU("Rikku"),
    PAINE("Paine")
}
