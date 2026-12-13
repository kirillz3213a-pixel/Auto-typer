package com.autotyper

/** Shared settings/state between the activity and the accessibility service. */
object TyperState {
    enum class Mode { NORMAL, MESSAGES, REPLACE }

    @Volatile var text: String = ""
    @Volatile var mode: Mode = Mode.NORMAL
    @Volatile var delayMs: Long = 40
    @Volatile var step: Int = 1
    @Volatile var jitter: Boolean = true
    @Volatile var armed: Boolean = false
    @Volatile var autoSend: Boolean = false
    @Volatile var splitMode: Boolean = false
    @Volatile var splitNewline: Boolean = false
    @Volatile var pauseMs: Long = 800
    @Volatile var humanize: Boolean = false
    @Volatile var typoPercent: Int = 3
}
