package dev.omalauncher.linux

import dev.omalauncher.system.BatterySaver
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class GuestBusyTest {
    @Test fun shellsAndMonitorsRest() {
        for (line in listOf("-bash", "/usr/bin/zsh\u0000-l", "btop", "tmux: server")) assertTrue(line, restingProgram(line))
    }

    @Test fun workKeepsLinuxOn() {
        for (line in listOf("opencode", "node\u0000/usr/bin/claude", "/usr/bin/pacman\u0000-Syu", "python3\u0000train.py")) assertFalse(line, restingProgram(line))
    }

    @Test fun lowOnlyUnplugged() {
        assertTrue(BatterySaver.isLow(19, 100, 0))
        assertFalse(BatterySaver.isLow(19, 100, 1))
        assertFalse(BatterySaver.isLow(20, 100, 0))
    }
}
