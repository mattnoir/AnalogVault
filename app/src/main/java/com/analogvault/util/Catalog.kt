package com.analogvault.util

/**
 * The gear catalog the Add Film / Add Camera / Add Lens forms suggest from:
 * films with their brand, box speed and type, cameras with their format, lens
 * system, mount and frame size, lenses with their mount, focal length and
 * widest aperture.
 *
 * It ships as tab-separated files in `src/main/resources/catalog/`, read from
 * the classpath on first use. Two thousand rows of `listOf(...)` in Kotlin would
 * all land in [Constants]' static initialiser, which the JVM caps at 64 KB of
 * bytecode; as data files they cost nothing until a form asks for them, and
 * they can be edited without touching code. Lines starting with `#` are
 * comments, blank cells mean "not known".
 *
 * Reading is lazy and thread-safe; [warm] reads everything ahead of time off
 * the main thread so the first keystroke in a form doesn't pay for it.
 */
object Catalog {

    data class Film(val name: String, val brand: String, val iso: Int, val type: String)

    data class Camera(
        val name: String,
        val brand: String,
        /** One of [Constants.CAMERA_FORMATS]. */
        val format: String,
        /** "fixed", "interchangeable" or blank when not known. */
        val lensSystem: String,
        /** A [Constants.COMMON_MOUNTS] key, or blank. */
        val mount: String,
        /** One of [Constants.MF_FORMATS] for a 120 body with one frame size, or blank. */
        val mfFormat: String,
    )

    data class Lens(
        val name: String,
        val brand: String,
        /** A [Constants.COMMON_MOUNTS] key, or blank (e.g. third-party lenses made in many mounts). */
        val mount: String,
        /** As the lens form takes it: "50", or "28-85" for a zoom. */
        val focalLength: String,
        /** Widest aperture as the lens form takes it ("1.8"); a zoom's wide end. Blank if not known. */
        val maxAperture: String,
    )

    val films: List<Film> by lazy {
        read("films.tsv") { c ->
            val iso = c.getOrNull(2)?.toIntOrNull() ?: return@read null
            Film(c[0], c.cell(1), iso, c.cell(3))
        }
    }

    val cameras: List<Camera> by lazy {
        read("cameras.tsv") { c -> Camera(c[0], c.cell(1), c.cell(2), c.cell(3), c.cell(4), c.cell(5)) }
    }

    val lenses: List<Lens> by lazy {
        read("lenses.tsv") { c -> Lens(c[0], c.cell(1), c.cell(2), c.cell(3), c.cell(4)) }
    }

    private val filmsByName by lazy { films.associateBy { it.name } }
    private val camerasByName by lazy { cameras.associateBy { it.name } }
    private val lensesByName by lazy { lenses.associateBy { it.name } }

    fun film(name: String): Film? = filmsByName[name]
    fun camera(name: String): Camera? = camerasByName[name]
    fun lens(name: String): Lens? = lensesByName[name]

    /** Read every file now, so the first form that opens finds them parsed. */
    fun warm() {
        filmsByName; camerasByName; lensesByName
    }

    private fun List<String>.cell(i: Int) = getOrNull(i)?.trim().orEmpty()

    private fun <T> read(file: String, parse: (List<String>) -> T?): List<T> {
        val stream = Catalog::class.java.getResourceAsStream("/catalog/$file") ?: return emptyList()
        return stream.bufferedReader(Charsets.UTF_8).useLines { lines ->
            lines.filter { it.isNotBlank() && !it.startsWith("#") }
                .map { it.split('\t') }
                .filter { it[0].isNotBlank() }
                .mapNotNull(parse)
                .toList()
        }
    }
}
