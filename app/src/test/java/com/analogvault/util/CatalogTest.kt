package com.analogvault.util

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

/** The shipped gear catalog (the TSV files in resources/catalog) holds only values the forms can take. */
class CatalogTest {

    @Test
    fun `the catalog files load and are much bigger than the old built-in lists`() {
        assertTrue(Catalog.films.size >= 250)
        assertTrue(Catalog.cameras.size >= 1000)
        assertTrue(Catalog.lenses.size >= 1000)
    }

    @Test
    fun `names are unique`() {
        listOf(Catalog.films.map { it.name }, Catalog.cameras.map { it.name }, Catalog.lenses.map { it.name })
            .forEach { names ->
                val dupes = names.groupBy { it.lowercase() }.filterValues { it.size > 1 }.keys
                assertTrue("duplicates: $dupes", dupes.isEmpty())
            }
    }

    @Test
    fun `films carry a known type and a box speed`() {
        Catalog.films.forEach { f ->
            assertTrue("${f.name}: ${f.type}", f.type in Constants.FILM_TYPES)
            assertTrue("${f.name}: ${f.iso}", f.iso > 0)
            assertTrue(f.name, f.brand.isNotBlank())
        }
    }

    @Test
    fun `cameras carry a known format, lens system, mount and frame size`() {
        Catalog.cameras.forEach { c ->
            assertTrue("${c.name}: ${c.format}", c.format in Constants.CAMERA_FORMATS)
            assertTrue("${c.name}: ${c.lensSystem}", c.lensSystem in listOf("", "fixed", "interchangeable"))
            assertTrue("${c.name}: ${c.mount}", c.mount.isBlank() || c.mount in Constants.COMMON_MOUNTS)
            assertTrue("${c.name}: ${c.mfFormat}", c.mfFormat.isBlank() || c.mfFormat in Constants.MF_FORMATS)
            if (c.mfFormat.isNotBlank()) assertEquals(c.name, "120 (MF)", c.format)
            if (c.lensSystem == "fixed") assertTrue(c.name, c.mount.isBlank())
        }
    }

    @Test
    fun `lenses carry a known mount and numbers the lens form reads`() {
        Catalog.lenses.forEach { l ->
            assertTrue("${l.name}: ${l.mount}", l.mount.isBlank() || l.mount in Constants.COMMON_MOUNTS)
            assertTrue("${l.name}: ${l.focalLength}", l.focalLength.isBlank() || Regex("""\d+(-\d+)?""").matches(l.focalLength))
            assertTrue("${l.name}: ${l.maxAperture}", l.maxAperture.isBlank() || l.maxAperture.toDoubleOrNull() != null)
        }
    }

    @Test
    fun `the old built-in suggestions are still there`() {
        listOf("Kodak Portra 400", "Ilford HP5 Plus 400", "Fomapan 100", "CineStill 800T", "Polaroid 600")
            .forEach { assertNotNull(it, Catalog.film(it)) }
        listOf("Nikon F3", "Canon AE-1", "Pentax K1000", "Hasselblad 500 C/M", "Mamiya RB67 Pro-S", "Fujifilm Instax Mini")
            .forEach { assertNotNull(it, Catalog.camera(it)) }
        listOf("Nikkor 50mm f/1.4", "Helios 44-2 58mm f/2", "Leica Summicron-M 50mm f/2", "Zeiss Planar 80mm f/2.8 CF")
            .forEach { assertNotNull(it, Catalog.lens(it)) }
        assertEquals(Triple("Kodak", 400, "Color Negative (C-41)"), Constants.FILM_METADATA["Kodak Portra 400"])
        assertEquals(Pair("Nikon", "35mm"), Constants.CAMERA_METADATA["Nikon F3"])
    }

    @Test
    fun `new entries bring their mount and frame size`() {
        val rz = Catalog.camera("Mamiya RZ67 Pro II")!!
        assertEquals("Mamiya RB/RZ", rz.mount)
        assertEquals("6x7", rz.mfFormat)
        assertEquals("Minolta A", Catalog.camera("Minolta Maxxum 7")!!.mount)
        assertEquals("Pentacon Six", Catalog.lens("Carl Zeiss Jena Biometar 80mm f/2.8")!!.mount)
        assertEquals(Triple("Harman", 125, "Color Negative (C-41)"), Constants.FILM_METADATA["Harman Red 125"])
    }
}
