package com.safemode.safekeepingforffx2

import android.app.Application
import com.safemode.safekeepingforffx2.di.AppContainer

class Ffx2Application : Application() {
    val container: AppContainer by lazy { AppContainer(this) }
}
