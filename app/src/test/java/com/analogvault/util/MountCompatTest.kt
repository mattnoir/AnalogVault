package com.analogvault.util

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class MountCompatTest {

    @Test
    fun `a Mamiya 645 body lists Pentacon Six as a common adapter`() {
        val (known, _) = Constants.adapterOptions("Mamiya 645")
        assertTrue("Pentacon Six" in known)
        assertEquals("adapter", Constants.mountCompat("Mamiya 645", "Pentacon Six"))
    }

    @Test
    fun `35mm SLR mounts with common Pentacon Six adapters list it`() {
        listOf("Nikon F", "Canon EF", "M42", "Pentax K").forEach { body ->
            assertEquals(body, "adapter", Constants.mountCompat(body, "Pentacon Six"))
        }
    }

    @Test
    fun `every other mount can still be picked as an adapter`() {
        val (known, others) = Constants.adapterOptions("Mamiya RB/RZ")
        val all = known + others
        assertFalse("Mamiya RB/RZ" in all)
        assertEquals(Constants.COMMON_MOUNTS.size - 1, all.size)
        assertEquals(all.size, all.distinct().size)
        // Not a known pairing, but picking it makes the lens usable on the body.
        assertTrue("Pentacon Six" in others)
        assertEquals("incompatible", Constants.mountCompat("Mamiya RB/RZ", "Pentacon Six"))
        assertEquals("adapter", Constants.mountCompat("Mamiya RB/RZ", "Pentacon Six", listOf("Pentacon Six")))
    }

    @Test
    fun `an already picked mount outside the list stays visible`() {
        val (_, others) = Constants.adapterOptions("Mamiya 645", listOf("Exakta"))
        assertTrue("Exakta" in others)
    }
}
