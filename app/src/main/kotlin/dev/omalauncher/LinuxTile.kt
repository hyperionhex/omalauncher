package dev.omalauncher

import android.service.quicksettings.Tile
import android.service.quicksettings.TileService

class LinuxTile : TileService() {
    private val runtime get() = (application as App).runtime

    override fun onStartListening() = show()

    override fun onClick() {
        if (runtime.linuxStopped) runtime.startLinux() else runtime.stopLinux()
        show()
    }

    private fun show() {
        val tile = qsTile ?: return
        tile.state = if (runtime.linuxStopped) Tile.STATE_INACTIVE else Tile.STATE_ACTIVE
        tile.label = getString(R.string.linux_tile)
        tile.updateTile()
    }
}
