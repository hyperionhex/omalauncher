package dev.omalauncher.widgets.render

internal class TickPacer(
    private var due: Long,
) {
    fun restart(now: Long) {
        due = now
    }

    /** Milliseconds that can be slept before the next tick is due, leaving a little time to catch its frame. */
    fun rest(now: Long): Long = (due - now) / 1_000_000 - 10

    fun ticks(
        now: Long,
        tick: Long,
    ): Boolean {
        val mostEarly = tick / 4
        if (due - now > tick + mostEarly) due = now
        if (now < due - mostEarly) return false
        due = if (now - due > tick) now + tick else due + tick
        return true
    }
}
