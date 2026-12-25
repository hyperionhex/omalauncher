package dev.omalauncher.system

import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.BatteryManager
import android.os.PowerManager
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

object BatterySaver {
    private const val LOW = 20

    private var low by mutableStateOf(false)
    private var saving by mutableStateOf(false)

    val on get() = low || saving

    fun start(context: Context) {
        val power = context.getSystemService(PowerManager::class.java)
        saving = power.isPowerSaveMode
        context.registerNotExported(IntentFilter(Intent.ACTION_BATTERY_CHANGED)) { low = isLow(it.getIntExtra(BatteryManager.EXTRA_LEVEL, 100), it.getIntExtra(BatteryManager.EXTRA_SCALE, 100), it.getIntExtra(BatteryManager.EXTRA_PLUGGED, 0)) }
        context.registerNotExported(IntentFilter(PowerManager.ACTION_POWER_SAVE_MODE_CHANGED)) { saving = power.isPowerSaveMode }
    }

    internal fun isLow(
        level: Int,
        scale: Int,
        plugged: Int,
    ) = plugged == 0 && level * 100 < LOW * scale.coerceAtLeast(1)
}
