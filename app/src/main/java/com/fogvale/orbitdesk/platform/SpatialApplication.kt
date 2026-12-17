package com.fogvale.orbitdesk.platform

import android.app.Application
import com.pico.spatial.ui.foundation.dsl.launch
import com.fogvale.orbitdesk.desk.DeskState
import com.fogvale.orbitdesk.mainApp

class SpatialApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        DeskState.restore(this)
        launch(::mainApp)
    }
}
