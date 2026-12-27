package io.github.usbdebugtile

import android.provider.Settings
import android.service.quicksettings.Tile
import android.service.quicksettings.TileService
import android.widget.Toast

class UsbDebugTileService : TileService() {

    override fun onStartListening() {
        super.onStartListening()
        render()
    }

    override fun onClick() {
        super.onClick()
        if (isLocked) return

        // タイルの表示ではなく、実際の設定値を基準に反転する
        val target = !isAdbEnabled()
        val error = try {
            val written = Settings.Global.putInt(
                contentResolver,
                Settings.Global.ADB_ENABLED,
                if (target) 1 else 0,
            )
            if (written && isAdbEnabled() == target) null else R.string.error_write
        } catch (_: SecurityException) {
            R.string.error_permission
        } catch (_: RuntimeException) {
            R.string.error_write
        }

        render()
        if (error != null) Toast.makeText(this, error, Toast.LENGTH_LONG).show()
    }

    private fun isAdbEnabled(): Boolean =
        Settings.Global.getInt(contentResolver, Settings.Global.ADB_ENABLED, 0) != 0

    private fun render() {
        val tile = qsTile ?: return
        val enabled = isAdbEnabled()
        tile.state = if (enabled) Tile.STATE_ACTIVE else Tile.STATE_INACTIVE
        tile.subtitle = getString(if (enabled) R.string.state_on else R.string.state_off)
        tile.updateTile()
    }
}
