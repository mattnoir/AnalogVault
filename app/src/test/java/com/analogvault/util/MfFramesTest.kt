package com.analogvault.util

import com.analogvault.data.model.Camera
import com.analogvault.data.model.FilmStock
import com.analogvault.data.model.framesFor
import com.analogvault.data.model.meterFrame
import org.junit.Assert.assertEquals
import org.junit.Test

class MfFramesTest {

    private val roll120 = FilmStock(id = "f", filmFormat = "120", frameCount = 12)
    private val roll220 = FilmStock(id = "g", filmFormat = "220", frameCount = 24)

    private fun body(mfFormat: String, mfFrames: Int = 0) =
        Camera(id = "c", format = "120 (MF)", mfFormat = mfFormat, mfFrames = mfFrames)

    @Test
    fun `a 645 body without a choice keeps loading 16 frames`() {
        assertEquals(16, body("6x4.5").framesFor(roll120))
        assertEquals(32, body("6x4.5").framesFor(roll220))
    }

    @Test
    fun `a 645 body set to 15 loads 15 frames of 120 and 30 of 220`() {
        assertEquals(15, body("6x4.5", 15).framesFor(roll120))
        assertEquals(30, body("6x4.5", 15).framesFor(roll220))
    }

    @Test
    fun `the 645 count is ignored on other frame sizes and out-of-range values`() {
        assertEquals(12, body("6x6", 15).framesFor(roll120))
        assertEquals(16, body("6x4.5", 14).framesFor(roll120))
    }

    @Test
    fun `a 15-frame 120 stock is shot in 6x4_5`() {
        assertEquals("6x4.5", Constants.mfFormatForFrames(15))
        assertEquals("6x4.5", Constants.mfFormatForFrames(16))
        assertEquals("4:3", roll120.copy(frameCount = 15).meterFrame())
        assertEquals("4:3", roll220.copy(frameCount = 30).meterFrame())
    }

    @Test
    fun `stock presets offer both 645 counts once each`() {
        val presets = Constants.MF_STOCK_PRESETS
        assertEquals(listOf(16, 15), presets.filter { it.first == "6x4.5" }.map { it.second })
        assertEquals(presets.size, presets.map { it.second }.distinct().size)
    }
}
