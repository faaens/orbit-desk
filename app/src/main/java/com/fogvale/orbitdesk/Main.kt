package com.fogvale.orbitdesk

import androidx.compose.ui.unit.dp
import com.fogvale.orbitdesk.desk.DESK_ID
import com.fogvale.orbitdesk.desk.DeskPage
import com.fogvale.orbitdesk.desk.NOTES_ID
import com.fogvale.orbitdesk.desk.NotesPage
import com.fogvale.orbitdesk.desk.TIMER_ID
import com.fogvale.orbitdesk.desk.TimerPage
import com.pico.spatial.ui.design.PicoTheme
import com.pico.spatial.ui.foundation.dsl.DefaultWindowContainer
import com.pico.spatial.ui.foundation.dsl.Form
import com.pico.spatial.ui.foundation.dsl.Placement
import com.pico.spatial.ui.foundation.dsl.SpatialAppScope
import com.pico.spatial.ui.foundation.dsl.WindowContainer
import com.pico.spatial.ui.foundation.dsl.WindowContainerSize

fun mainApp(scope: SpatialAppScope) =
    with(scope) {
        // The launch window; its id "Desk" is set in AndroidManifest.xml.
        DefaultWindowContainer {
            PicoTheme { DeskPage() }
        }
        WindowContainer(
            id = NOTES_ID,
            form = Form.Planar,
            defaultSize = WindowContainerSize(width = 480.dp, height = 520.dp),
            placement = {
                val desk = containers.firstOrNull { it.id == DESK_ID }
                if (desk != null) Placement.right(desk, offset = 24.dp) else Placement.none()
            },
        ) {
            PicoTheme { NotesPage() }
        }
        WindowContainer(
            id = TIMER_ID,
            form = Form.Planar,
            defaultSize = WindowContainerSize(width = 400.dp, height = 360.dp),
            placement = {
                val desk = containers.firstOrNull { it.id == DESK_ID }
                if (desk != null) Placement.left(desk, offset = 24.dp) else Placement.none()
            },
        ) {
            PicoTheme { TimerPage() }
        }
    }
