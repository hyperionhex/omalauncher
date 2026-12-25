package dev.omalauncher

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.SystemClock
import dev.omalauncher.system.registerNotExported

class IdleStop(
    private val context: Context,
    private val wanted: () -> Boolean,
) {
    private val alarms = context.getSystemService(AlarmManager::class.java)
    private val stop by lazy { PendingIntent.getService(context, 2, Intent(context, LinuxService::class.java).setAction(LinuxService.IDLE), PendingIntent.FLAG_IMMUTABLE) }
    private var off = false

    fun start() {
        val screen = IntentFilter(Intent.ACTION_SCREEN_OFF).apply { addAction(Intent.ACTION_SCREEN_ON) }
        context.registerNotExported(screen) {
            off = it.action == Intent.ACTION_SCREEN_OFF
            if (off) again() else alarms.cancel(stop)
        }
    }

    fun again() {
        if (off && wanted()) alarms.setAndAllowWhileIdle(AlarmManager.ELAPSED_REALTIME_WAKEUP, SystemClock.elapsedRealtime() + AFTER_MS, stop)
    }

    private companion object {
        const val AFTER_MS = 30 * 60_000L
    }
}
