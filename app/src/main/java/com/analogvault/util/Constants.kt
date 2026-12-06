package com.analogvault.util

import kotlin.math.abs
import kotlin.math.log2
import kotlin.math.sqrt
import kotlin.math.pow

/**
 * Parse a user-typed decimal that may use a comma separator ("12,50").
 * Decimal keyboards produce ',' in many locales; a plain toDoubleOrNull()
 * would fail and silently drop the value.
 */
fun String.toDecimalOrNull(): Double? = trim().replace(',', '.').toDoubleOrNull()

/**
 * Days from today until [raw] ("yyyy-MM-dd", or "yyyy-MM" = first of that month).
 * Negative = already past. Null when unparseable.
 */
fun daysUntilDate(raw: String): Int? {
    if (raw.isBlank()) return null
    val dateStr = if (raw.length == 7) "$raw-01" else raw
    return try {
        val date = java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.US)
            .parse(dateStr) ?: return null
        ((date.time - java.util.Date().time) / 86_400_000L).toInt()
    } catch (_: Exception) { null }
}

object Constants {
    /**
     * Settings key holding the user's saved darkroom timers, as a JSON array.
     * Shared by the Darkroom (which reads and writes it) and the backup (which
     * carries it), so the two cannot drift onto different keys.
     */
    const val SAVED_TIMERS_SETTING = "saved_timers"
    /** Settings key holding the user's named agitation patterns, as a JSON array. */
    const val SAVED_AGITATIONS_SETTING = "saved_agitations"
    val STORAGE_TYPES = listOf("Shelf","Fridge","Freezer","Cool Dark Place","Custom")
    val FILM_TYPES = listOf("Color Negative (C-41)","Black & White","Slide (E-6)","Infrared","Instant")
    val ISOS = listOf(25,32,40,50,64,80,100,125,160,200,250,320,400,500,640,800,1000,1250,1600,2000,2500,3200,4000,5000,6400,12800,25600)
    val SHUTTER_SPEEDS = listOf(
        "1/8000","1/6400","1/5000",
        "1/4000","1/3200","1/2500",
        "1/2000","1/1600","1/1250",
        "1/1000","1/800","1/640",
        "1/500","1/400","1/320",
        "1/250","1/200","1/160",
        "1/125","1/100","1/80",
        "1/60","1/50","1/40",
        "1/30","1/25","1/20",
        "1/15","1/13","1/10",
        "1/8","1/6","1/5",
        "1/4","1/3","0.4s",
        "1/2","0.6s","0.8s",
        "1s","1.3s","1.6s",
        "2s","2.5s","3s",
        "4s","5s","6s",
        "8s","10s","13s",
        "15s","20s","25s","30s","B"
    )
    /**
     * The whole-stop subset of [SHUTTER_SPEEDS], in the same order.
     *
     * A film body's dial has whole stops; the third-stops in the full list exist
     * so a reading can be recorded precisely, not so they can be offered as
     * choices. The exposure ladder shows these, which is the difference between
     * a ten-rung ladder and a thirty-rung scroll.
     */
    val WHOLE_STOP_SHUTTERS = listOf(
        "1/8000","1/4000","1/2000","1/1000","1/500","1/250","1/125","1/60","1/30",
        "1/15","1/8","1/4","1/2","1s","2s","4s","8s","15s","30s"
    )
    val APERTURES = listOf(0.95,1.0,1.1,1.2,1.4,1.6,1.8,2.0,2.2,2.5,2.8,3.2,3.5,4.0,4.5,5.0,5.6,6.3,7.1,8.0,9.0,10.0,11.0,13.0,14.0,16.0,18.0,20.0,22.0,25.0,29.0,32.0)
    /**
     * The whole-stop subset of [APERTURES] — the clicks a lens ring is engraved
     * with, and what the meter's manual mode offers as its aperture dial.
     */
    val WHOLE_STOP_APERTURES = listOf(1.0,1.4,2.0,2.8,4.0,5.6,8.0,11.0,16.0,22.0,32.0)
    // Short, single-word labels. The old names ("Evaluative/Matrix",
    // "Center-Weighted") were wider than the dropdown they live in and wrapped
    // mid-word to "Evaluativ / e/Matrix". These are also the words the labels on
    // an actual camera use, so nothing is lost by shortening them.
    const val METERING_MATRIX    = "MATRIX"
    const val METERING_CENTRE    = "CENTRE"
    const val METERING_SPOT      = "SPOT"
    const val METERING_HIGHLIGHT = "HIGHLIGHT"
    val METERING_TYPES = listOf(METERING_MATRIX, METERING_CENTRE, METERING_SPOT, METERING_HIGHLIGHT)

    /**
     * Map a persisted metering setting onto the current vocabulary.
     *
     * Installs from before the rename hold the old long names; without this the
     * dropdown would show a value that is not in its own option list and the
     * overlay would silently fall through to the matrix grid.
     */
    fun normaliseMetering(stored: String?): String = when (stored) {
        null, "" -> METERING_MATRIX
        "Evaluative/Matrix"  -> METERING_MATRIX
        "Center-Weighted"    -> METERING_CENTRE
        "Spot"               -> METERING_SPOT
        "Highlight-Weighted" -> METERING_HIGHLIGHT
        in METERING_TYPES    -> stored
        else                 -> METERING_MATRIX
    }

    /**
     * Contrast of the meter's black-and-white preview, in tenths of a multiplier
     * around mid-grey. The default sits at the middle of the range so the ruler's
     * centre tick marks it.
     */
    const val MONO_CONTRAST_DEFAULT = 13
    val MONO_CONTRAST_RANGE = 4..22

    val DEVELOP_PROCESSES = listOf("C-41 (Color)","B&W (Standard)","B&W (Stand)","B&W (Semi-Stand)","E-6 (Slide)","Custom")
    val SCAN_METHODS = listOf("Flatbed Scanner","DSLR/Mirrorless","Phone Scan","Lab Scan","Drum Scan")
    val ACCESSORY_TYPES = listOf("Filter","Flash","Tripod","Cable Release","Light Meter","Film Changing Bag","Darkroom Equipment","Bag/Case","Strap","Lens Hood","Other")
    val CHEM_TYPES = listOf("Developer","Fixer","Blix","Bleach","Stop Bath","Stabiliser","Wetting Agent","Kit","Custom")
    val CHEM_UNITS = listOf("ml","L","g","oz","mixed (L)")
    val MF_FORMATS = listOf("6x4.5","6x6","6x7","6x9","6x17")
    // frames per roll by MF format
    val MF_FRAME_COUNTS = mapOf("6x4.5" to 16, "6x6" to 12, "6x7" to 10, "6x9" to 8, "6x17" to 4)
    /**
     * Frames a 6x4.5 body fits on a 120 roll. Bodies differ: a Mamiya 645,
     * Pentax 645 or Bronica ETR gives 15, a Fuji GA645 or a 16-frame insert 16.
     * The first is what a 6x4.5 body without a choice gets.
     */
    val MF_645_FRAME_CHOICES = listOf(16, 15)
    /** Frame count presets for a 120 stock: both 6x4.5 counts, then one per frame size. */
    val MF_STOCK_PRESETS: List<Pair<String, Int>> =
        MF_FORMATS.flatMap { fmt ->
            if (fmt == "6x4.5") MF_645_FRAME_CHOICES.map { fmt to it }
            else listOf(fmt to (MF_FRAME_COUNTS[fmt] ?: 0))
        }
    /** The frame size a 120 roll of [perRoll] frames is shot in, or null if no size gives that count. */
    fun mfFormatForFrames(perRoll: Int): String? =
        MF_STOCK_PRESETS.firstOrNull { it.second == perRoll }?.first
    // frame count options for 135 (quick-pick)
    val FRAMES_135 = listOf(12, 24, 36)
        val CAMERA_FORMATS = listOf("35mm","120 (MF)","4x5","110","Instant")
    val CONDITIONS = listOf("Mint","Excellent","Good","Fair","Needs CLA")
    val LENS_CONDITIONS = listOf("Mint","Excellent","Good","Fair")

    /**
     * Shapes the meter's viewfinder can crop the preview to, as long side over
     * short side. Whether the long side runs across or up is a separate choice,
     * so one entry covers both a horizontal and a vertical frame.
     */
    val METER_FRAMES = linkedMapOf(
        "3:2"  to 3f / 2f,
        "4:3"  to 4f / 3f,
        "5:4"  to 5f / 4f,
        "1:1"  to 1f,
        "16:9" to 16f / 9f,
        "XPAN" to 65f / 24f,
        "3:1"  to 3f,
    )
    /** The shape of the roll's camera, else of its film, else [METER_FRAME_FILL]. */
    const val METER_FRAME_AUTO = "AUTO"
    /** No crop: the preview fills the viewfinder, as it did before frames existed. */
    const val METER_FRAME_FILL = "FILL"

    fun normaliseMeterFrame(stored: String?): String =
        stored?.takeIf { it == METER_FRAME_FILL || it in METER_FRAMES } ?: METER_FRAME_AUTO

    // ── Gear catalog ────────────────────────────────────────────────────────
    // The film, camera and lens suggestions live in resources/catalog/*.tsv
    // (see Catalog); these are the shapes the forms have always used.
    val FILM_DB: List<String> by lazy { Catalog.films.map { it.name } }
    val CAMERA_DB: List<String> by lazy { Catalog.cameras.map { it.name } }
    val LENS_DB: List<String> by lazy { Catalog.lenses.map { it.name } }
    val DEV_DB = listOf(
        "Kodak D-76","Kodak HC-110","Ilford ID-11","Ilford Ilfosol 3","Ilford Microphen",
        "Rodinal (R09)","Caffenol-C","Xtol","Pyrocat HD","PMK Pyro","Cinestill Df96 Monobath",
        "Kodak C-41 Kit","Tetenal Colortec C-41","Unicolor C-41","Cinestill CS41"
    )
    val FIX_DB = listOf(
        "Ilford Rapid Fixer","Kodak Rapid Fixer","Sprint Record Fixer","TF-4 Archival Fixer","Sodium Thiosulfate"
    )


    // Camera metadata: model name -> Pair(brand, format), from the catalog.
    // Used by CameraSheet to auto-fill Brand and Format when a model is selected.
    val CAMERA_METADATA: Map<String, Pair<String, String>> by lazy {
        Catalog.cameras.associate { it.name to Pair(it.brand, it.format) }
    }
    // Mount groups
    data class MountGroup(val native: List<String>, val adapters: List<String>)
    val MOUNT_GROUPS: Map<String, MountGroup> = mapOf(
        "Nikon F"         to MountGroup(listOf("Nikon F","Nikon AI","Nikon AIS","Nikon Non-AI"), listOf("M42","Canon FD","Contax/Yashica","Olympus OM","Minolta MD","Leica R","Pentax K","Pentacon Six","T2")),
        "Canon FD"        to MountGroup(listOf("Canon FD","Canon FL"),                            listOf("M42","T2")),
        "Canon EF"        to MountGroup(listOf("Canon EF","Canon EF-S"),                          listOf("M42","Nikon F","Leica R","Olympus OM","Contax/Yashica","Minolta MD","Pentax K","Pentacon Six","T2")),
        "M42"             to MountGroup(listOf("M42"),                                             listOf("Pentacon Six","T2")),
        "Olympus OM"      to MountGroup(listOf("Olympus OM"),                                     listOf("M42","T2")),
        "Minolta MD"      to MountGroup(listOf("Minolta MD","Minolta MC","Minolta SR"),            listOf("M42","T2")),
        "Pentax K"        to MountGroup(listOf("Pentax K","Pentax KA","Pentax KAF","Pentax M42"), listOf("M42","Pentacon Six","T2")),
        "Contax/Yashica"  to MountGroup(listOf("Contax/Yashica","C/Y"),                           listOf("M42","T2")),
        "Leica M"         to MountGroup(listOf("Leica M","Voigtländer VM","Zeiss ZM"),            listOf("Leica L39/LTM","T2")),
        "Leica R"         to MountGroup(listOf("Leica R"),                                         listOf("M42","T2")),
        "Leica L39/LTM"   to MountGroup(listOf("Leica L39/LTM","LTM","L39"),                     listOf("T2")),
        "Hasselblad V"    to MountGroup(listOf("Hasselblad V"),                                    listOf("T2")),
        "Mamiya 645"      to MountGroup(listOf("Mamiya 645"),                                      listOf("Pentacon Six","T2")),
        "Mamiya RB/RZ"    to MountGroup(listOf("Mamiya RB67","Mamiya RZ67"),                      listOf("T2")),
        "Bronica ETR"     to MountGroup(listOf("Bronica ETR"),                                     listOf("T2")),
        "Bronica SQ"      to MountGroup(listOf("Bronica SQ"),                                      listOf("T2")),
        "Bronica GS"      to MountGroup(listOf("Bronica GS"),                                      listOf("T2")),
        "Pentacon Six"    to MountGroup(listOf("Pentacon Six","P6","Kiev 60","Exakta 66"),         listOf("T2")),
        "Kiev 88"         to MountGroup(listOf("Kiev 88","Salyut"),                                listOf("T2")),
        "Kowa Six"        to MountGroup(listOf("Kowa Six","Kowa Super 66"),                        listOf("T2")),
        "Rolleiflex SL66" to MountGroup(listOf("Rolleiflex SL66","Rolleiflex 6008"),               listOf("T2")),
        "Minolta A"       to MountGroup(listOf("Minolta A","Minolta AF","Maxxum","Dynax","Sony A"),     listOf("M42","T2")),
        "Konica AR"       to MountGroup(listOf("Konica AR"),                                       listOf("M42","T2")),
        "Praktica B"      to MountGroup(listOf("Praktica B"),                                      listOf("M42","T2")),
        "Exakta"          to MountGroup(listOf("Exakta"),                                          listOf("M42","T2")),
        "Contax G"        to MountGroup(listOf("Contax G"),                                        emptyList()),
        "Contax RF"       to MountGroup(listOf("Contax RF","Kiev RF"),                             emptyList()),
        "Pentax 67"       to MountGroup(listOf("Pentax 67","Pentax 6x7"),                         listOf("T2")),
        "Pentax 645"      to MountGroup(listOf("Pentax 645"),                                      listOf("Pentax 67","Pentacon Six","T2")),
        "Mamiya 7"        to MountGroup(listOf("Mamiya 7"),                                        emptyList()),
        "Mamiya 6"        to MountGroup(listOf("Mamiya 6"),                                        emptyList()),
        "Mamiya C"        to MountGroup(listOf("Mamiya C"),                                        emptyList()),
        "Mamiya Press"    to MountGroup(listOf("Mamiya Press"),                                    emptyList()),
        "Hasselblad H"    to MountGroup(listOf("Hasselblad H"),                                    listOf("Hasselblad V")),
        "Rollei 6000"     to MountGroup(listOf("Rollei 6000","Rolleiflex 6000"),                   emptyList()),
        "Fujifilm GX680"  to MountGroup(listOf("Fujifilm GX680"),                                  emptyList()),
        "T2"              to MountGroup(listOf("T2"),                                               emptyList()),
    )
    val COMMON_MOUNTS = MOUNT_GROUPS.keys.toList()

    /**
     * Adapter mounts a body with [cameraMount] can be given: the pairings known to
     * work first, then every other mount. The adapters on a body are ones the
     * owner says they have, so the app offers all mounts rather than ruling any out
     * (a Pentacon Six lens on a Mamiya 645 used to be impossible to record). Mounts
     * already picked that are no longer in the list, e.g. from an old backup, are
     * kept with the others so they can still be turned off.
     */
    fun adapterOptions(cameraMount: String, picked: List<String> = emptyList()): Pair<List<String>, List<String>> {
        val known = MOUNT_GROUPS[cameraMount]?.adapters.orEmpty()
        val others = (COMMON_MOUNTS + picked).distinct()
            .filter { it.isNotBlank() && it != cameraMount && it !in known }
        return known to others
    }

    fun mountCompat(cameraMount: String, lensMount: String, manualOverrides: List<String> = emptyList()): String {
        if (cameraMount.isBlank() || lensMount.isBlank()) return "unknown"
        if (cameraMount == lensMount) return "native"
        if (manualOverrides.contains(lensMount)) return "adapter"
        val group = MOUNT_GROUPS[cameraMount]
            ?: MOUNT_GROUPS.values.firstOrNull { it.native.contains(cameraMount) }
            ?: return "unknown"
        if (group.native.contains(lensMount)) return "native"
        if (group.adapters.contains(lensMount)) return "adapter"
        return "incompatible"
    }

    // EV helpers
    fun evalShutter(s: String): Double {
        if (s.isBlank()) return 1.0/125
        if (s == "B") return 30.0
        if (s.endsWith("s")) return s.dropLast(1).toDoubleOrNull() ?: 1.0
        val parts = s.split("/")
        return if (parts.size == 2) {
            val n = parts[0].toDoubleOrNull() ?: 1.0
            val d = parts[1].toDoubleOrNull() ?: 125.0
            n / d
        } else s.toDoubleOrNull() ?: (1.0/125)
    }
    fun calcAperture(iso: Int, shutter: String, targetEV: Double): Double {
        val t = evalShutter(shutter)
        val a2 = t * 2.0.pow(targetEV) * (iso / 100.0)
        return sqrt(maxOf(a2, 1.0))
    }

    /** Nearest standard third-stop f-number (what a classic lens ring can actually be set to). */
    fun nearestStandardAperture(ap: Double): Double =
        APERTURES.minByOrNull { abs(log2(it) - log2(ap.coerceAtLeast(0.5))) } ?: ap

    // ── Reciprocity failure (Schwarzschild exponents, t' = t^p for t > 1s) ──
    // Approximate values from datasheets and community testing; the two
    // "generic" entries are the fallback for unlisted stocks.
    val RECIPROCITY: List<Pair<String, Double>> = listOf(
        "Ilford HP5 Plus"   to 1.31,
        "Ilford FP4 Plus"   to 1.26,
        "Ilford Delta 100"  to 1.26,
        "Ilford Delta 400"  to 1.41,
        "Ilford Delta 3200" to 1.33,
        "Ilford Pan F Plus" to 1.33,
        "Ilford XP2 Super"  to 1.31,
        "Kodak Tri-X"       to 1.31,
        "Kodak T-Max 100"   to 1.11,
        "Kodak T-Max 400"   to 1.24,
        "Kodak Portra"      to 1.05,
        "Kodak Ektar"       to 1.05,
        "Fujifilm Acros"    to 1.02,
        "Fomapan"           to 1.60,
        "Kentmere"          to 1.30,
        "CineStill"         to 1.10,
        "Other B&W (generic)"   to 1.30,
        "Other color (generic)" to 1.10
    )

    // ── Zone System placements (Zone V = middle gray) ────────────────────────
    val ZONES: List<Pair<Int, String>> = listOf(
        2 to "II · deep shadow, first hint of detail",
        3 to "III · dark shadow with full detail",
        4 to "IV · dark foliage, shadowed skin",
        5 to "V · middle gray (18%)",
        6 to "VI · light skin, bright stone",
        7 to "VII · bright highlight with texture",
        8 to "VIII · last textured white"
    )

    /** Format a count of third-stops camera-style: 4 → "+1⅓", -2 → "-⅔", 0 → "0". */
    fun formatThirds(thirds: Int): String {
        if (thirds == 0) return "0"
        val sign = if (thirds > 0) "+" else "-"
        val whole = abs(thirds) / 3
        val frac = when (abs(thirds) % 3) { 1 -> "⅓"; 2 -> "⅔"; else -> "" }
        return sign + when {
            whole == 0 -> frac
            frac.isEmpty() -> "$whole"
            else -> "$whole$frac"
        }
    }
    // Film metadata: name -> Triple(brand, iso, type), from the catalog.
    val FILM_METADATA: Map<String, Triple<String, Int, String>> by lazy {
        Catalog.films.associate { it.name to Triple(it.brand, it.iso, it.type) }
    }
}
