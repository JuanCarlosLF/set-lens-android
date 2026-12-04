package com.jclopez.setlens.domain.model.recording

import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class CountdownDurationTest {
    @Test
    fun `duration accepts every whole second from one to sixty`() {
        for (seconds in 1..60) {
            assertEquals(seconds, CountdownDuration(seconds).seconds)
        }
    }

    @Test
    fun `duration rejects values outside the valid range`() {
        for (seconds in listOf(Int.MIN_VALUE, -1, 0, 61, Int.MAX_VALUE)) {
            assertThrows(IllegalArgumentException::class.java) {
                CountdownDuration(seconds)
            }
        }
    }

    @Test
    fun `factory default is three seconds`() {
        assertEquals(3, CountdownDuration.DEFAULT.seconds)
    }
}
