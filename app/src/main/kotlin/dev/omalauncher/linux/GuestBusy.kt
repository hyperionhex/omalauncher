package dev.omalauncher.linux

import android.system.Os
import java.io.File

private val RESTING =
    setOf(
        "bash", "zsh", "fish", "sh", "dash", "nu", "foot", "tmux", "screen", "login", "sleep", "less", "cat", "env",
        "dbus-daemon", "dbus-launch", "pulseaudio", "pipewire", "wireplumber",
        "btop", "htop", "top", "cava", "cmatrix", "asciiquarium", "fastfetch",
    )

internal fun restingProgram(cmdline: String): Boolean {
    val name = cmdline.substringBefore('\u0000').trim().substringAfterLast('/').removePrefix("-")
    return name.substringBefore(':') in RESTING
}

fun guestBusy(): Boolean =
    File("/proc").listFiles().orEmpty().any { dir ->
        dir.name.all(Char::isDigit) &&
            runCatching { Os.readlink(File(dir, "exe").path) }.getOrNull()?.endsWith("/libproot-loader.so") == true &&
            runCatching { File(dir, "cmdline").readText() }.getOrNull()?.takeIf { it.isNotEmpty() }?.let { !restingProgram(it) } == true
    }
