package com.example

import com.example.ui.SpeedTestUiState
import com.example.ui.formatSpeedValueAndUnit
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SpeedFormattingUnitTest {

    @Test
    fun `default ui state starts in dark mode`() {
        assertTrue(SpeedTestUiState().isDarkMode)
    }

    @Test
    fun `formatSpeedValueAndUnit displays Kbps cleanly for sub-Mbps speeds`() {
        assertEquals("0" to "Mbps", formatSpeedValueAndUnit(0.0))
        assertEquals("1" to "Kbps", formatSpeedValueAndUnit(0.001))
        assertEquals("1" to "Kbps", formatSpeedValueAndUnit(0.0004))
        assertEquals("450" to "Kbps", formatSpeedValueAndUnit(0.45))
        assertEquals("5.2" to "Mbps", formatSpeedValueAndUnit(5.2))
        assertEquals("51" to "Mbps", formatSpeedValueAndUnit(51.4))
        assertEquals("1.3" to "Gbps", formatSpeedValueAndUnit(1250.0))
    }
}
