package com.jclopez.setlens.domain.model.recording

data class CountdownDuration(val seconds: Int) {
    init {
        require(seconds in MIN_SECONDS..MAX_SECONDS) {
            "Countdown duration must be between $MIN_SECONDS and $MAX_SECONDS seconds"
        }
    }

    companion object {
        const val MIN_SECONDS = 1
        const val MAX_SECONDS = 60
        val DEFAULT = CountdownDuration(3)
    }
}
