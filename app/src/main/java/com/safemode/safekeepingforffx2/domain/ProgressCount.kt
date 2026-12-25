package com.safemode.safekeepingforffx2.domain

import java.util.Locale

/**
 * How much of something is done: [found] out of [total]. Adds up across lists.
 *
 * [tenths] is the Story Completion percentage so far, in tenths of a percent, and null for every list
 * that is only counted. It never carries into a sum, since a percentage of one list says nothing about
 * several.
 */
data class ProgressCount(val found: Int, val total: Int, val tenths: Int? = null) {
    operator fun plus(other: ProgressCount) = ProgressCount(found + other.found, total + other.total)
}

/** Tenths of a percent as the player reads them: 724 is "72.4%". */
fun formatTenths(tenths: Int): String = String.format(Locale.US, "%d.%d%%", tenths / 10, tenths % 10)
