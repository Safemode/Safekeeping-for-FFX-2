package com.safemode.safekeepingforffx2.data

/** The extension of a backup file. It is JSON inside. Matched in the manifest's intent filters too. */
const val SFFX2_EXTENSION = "sffx2"

/**
 * The type a `.sffx2` file is written and sent as. Mail, chat and cloud apps keep the type they were
 * given, so a file opened from one of them comes back to the app by this type. Matched in the
 * manifest too.
 */
const val SFFX2_MIME = "application/vnd.safekeepingforffx2+json"

/** Whether a file name is one of ours by its extension. */
fun isSffx2Name(name: String): Boolean = name.endsWith(".$SFFX2_EXTENSION", ignoreCase = true)
