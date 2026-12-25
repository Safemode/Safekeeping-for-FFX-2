package com.safemode.safekeepingforffx2

import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.os.SystemClock
import android.view.View
import android.view.ViewTreeObserver
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.core.content.IntentCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.lifecycleScope
import com.safemode.safekeepingforffx2.data.SFFX2_EXTENSION
import com.safemode.safekeepingforffx2.data.SFFX2_MIME
import com.safemode.safekeepingforffx2.data.backup.BackupCodec
import com.safemode.safekeepingforffx2.data.backup.IncomingBackup
import com.safemode.safekeepingforffx2.data.isSffx2Name
import com.safemode.safekeepingforffx2.data.reference.ThemePreference
import com.safemode.safekeepingforffx2.ui.AppScaffold
import com.safemode.safekeepingforffx2.ui.ThemeViewModel
import com.safemode.safekeepingforffx2.ui.screens.settings.BackupTooLargeException
import com.safemode.safekeepingforffx2.ui.screens.settings.displayName
import com.safemode.safekeepingforffx2.ui.screens.settings.readBackupText
import com.safemode.safekeepingforffx2.ui.theme.SafekeepingForFFX2Theme
import java.io.IOException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : ComponentActivity() {

    private val themeViewModel: ThemeViewModel by viewModels { ThemeViewModel.Factory }

    /** Set once a composition has run with the saved theme, which is what lets the first frame draw. */
    private var themeApplied = false

    private val container get() = (application as Ffx2Application).container

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        holdFirstFrameUntilThemeApplied()
        setContent {
            val loaded by themeViewModel.theme.collectAsStateWithLifecycle()
            // Only reached unloaded if the wait below ran out, in which case System is the best guess.
            val preference = loaded ?: ThemePreference.DEFAULT
            if (loaded != null) SideEffect { themeApplied = true }

            val darkTheme = when (preference) {
                ThemePreference.SYSTEM -> isSystemInDarkTheme()
                ThemePreference.LIGHT -> false
                ThemePreference.DARK, ThemePreference.MIDNIGHT -> true
            }

            // Re-apply edge-to-edge whenever the effective darkness changes. Without this the
            // system bar icons keep following the *system* setting, so forcing Light while the
            // device is in dark mode leaves white icons on a white bar.
            DisposableEffect(darkTheme) {
                enableEdgeToEdge(
                    statusBarStyle = SystemBarStyle.auto(
                        Color.TRANSPARENT,
                        Color.TRANSPARENT
                    ) { darkTheme },
                    navigationBarStyle = SystemBarStyle.auto(
                        LIGHT_SCRIM,
                        DARK_SCRIM
                    ) { darkTheme }
                )
                onDispose {}
            }

            val incomingBackup by container.incomingBackup.collectAsStateWithLifecycle()

            SafekeepingForFFX2Theme(themePreference = preference) {
                AppScaffold(backupArrived = incomingBackup != null)
            }
        }
        // A recreated activity has already taken the file it was opened with. So has one reopened
        // from Recents after the player backed out: Android hands it the intent that first started
        // the task, which would offer the same file again, or fail on one it may no longer read.
        val fromRecents = intent.flags and Intent.FLAG_ACTIVITY_LAUNCHED_FROM_HISTORY != 0
        if (savedInstanceState == null && !fromRecents) receiveSharedFile(intent)
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        receiveSharedFile(intent)
    }

    /**
     * Takes a `.sffx2` backup opened with the app or shared to it, and hands it to Settings, which asks
     * before restoring.
     */
    private fun receiveSharedFile(intent: Intent) {
        val uri = when (intent.action) {
            Intent.ACTION_VIEW -> intent.data
            Intent.ACTION_SEND -> IntentCompat.getParcelableExtra(intent, Intent.EXTRA_STREAM, Uri::class.java)
            else -> return
        }
        if (uri == null) {
            toast("That file couldn't be opened.")
            return
        }
        lifecycleScope.launch {
            val name = withContext(Dispatchers.IO) { displayName(contentResolver, uri) }
            // The app is offered for any file Android can't type, since that's how a downloaded
            // .sffx2 usually arrives. One whose name says it's something else is turned away unread.
            // An unknown name gets the benefit of the doubt: the contents are checked anyway.
            if (intent.type != SFFX2_MIME && name != null && !isSffx2Name(name)) {
                toast("Safekeeping for FFX-2 only opens its own .$SFFX2_EXTENSION files.")
                return@launch
            }
            val text = try {
                withContext(Dispatchers.IO) {
                    contentResolver.openInputStream(uri)?.use { readBackupText(it) }
                }
            } catch (_: BackupTooLargeException) {
                toast("That file is too large to open.")
                return@launch
            } catch (_: IOException) {
                null
            } catch (_: SecurityException) {
                null
            }
            when {
                text == null -> toast("That file couldn't be opened.")
                withContext(Dispatchers.Default) { BackupCodec.isBackup(text) } ->
                    container.incomingBackup.value = IncomingBackup(name, text)
                else -> toast("That file isn't a Safekeeping for FFX-2 backup.")
            }
        }
    }

    private fun toast(message: String) = Toast.makeText(this, message, Toast.LENGTH_LONG).show()

    /**
     * Keeps the launch screen up until the saved theme has been composed, so a player who forced
     * Light or Dark never sees a frame drawn in the system theme first. The check is on the
     * composition rather than on the loaded value, because the value can arrive a frame before the
     * UI has been rebuilt with it.
     *
     * Capped at [THEME_WAIT_MS] of held frames. On a cold start of a debug build on the emulator the
     * theme landed 150-210 ms after the first frame tried to draw; a slow disk should cost at most a
     * brief flash, never a launch screen that won't go away.
     */
    private fun holdFirstFrameUntilThemeApplied() {
        val content = findViewById<View>(android.R.id.content)
        content.viewTreeObserver.addOnPreDrawListener(object : ViewTreeObserver.OnPreDrawListener {
            /**
             * When the first frame tried to draw. The wait is timed from here rather than from
             * onCreate: building the first screen can keep the main thread busy for longer than the
             * whole wait, which would use it up before a single frame was held.
             */
            private var firstAttempt = 0L

            override fun onPreDraw(): Boolean {
                val now = SystemClock.uptimeMillis()
                if (firstAttempt == 0L) firstAttempt = now
                val ready = themeApplied || now - firstAttempt > THEME_WAIT_MS
                if (ready) content.viewTreeObserver.removeOnPreDrawListener(this)
                return ready
            }
        })
    }

    private companion object {
        // Matches the scrims androidx uses for three-button navigation bars.
        val LIGHT_SCRIM = Color.argb(0xe6, 0xFF, 0xFF, 0xFF)
        val DARK_SCRIM = Color.argb(0x80, 0x1b, 0x1b, 0x1b)

        const val THEME_WAIT_MS = 500L
    }
}
