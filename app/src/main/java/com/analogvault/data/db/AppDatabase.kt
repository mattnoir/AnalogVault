package com.analogvault.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.analogvault.data.model.*

/** Add pushIso/totalShots to rolls, adapterMounts to cameras (v1 → v2) */
val MIGRATION_1_2 = object : Migration(1, 2) {
    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL("ALTER TABLE rolls ADD COLUMN pushIso TEXT NOT NULL DEFAULT ''")
        db.execSQL("ALTER TABLE rolls ADD COLUMN totalShots INTEGER NOT NULL DEFAULT 36")
        // adapterMounts was added to the Camera entity at the same time but was never migrated,
        // causing INSERT crashes on existing installs.  Empty JSON array "[]" is the correct
        // default — matches what StringListConverter.fromList(emptyList()) produces.
        db.execSQL("ALTER TABLE cameras ADD COLUMN adapterMounts TEXT NOT NULL DEFAULT '[]'")
    }
}

/** Add bulk_rolls table (v2 → v3) */
val MIGRATION_2_3 = object : Migration(2, 3) {
    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL("""
            CREATE TABLE IF NOT EXISTS `bulk_rolls` (
                `id` TEXT NOT NULL,
                `name` TEXT NOT NULL DEFAULT '',
                `brand` TEXT NOT NULL DEFAULT '',
                `type` TEXT NOT NULL DEFAULT 'B&W',
                `iso` INTEGER NOT NULL DEFAULT 400,
                `totalFrames` INTEGER NOT NULL DEFAULT 0,
                `usedFrames` INTEGER NOT NULL DEFAULT 0,
                `notes` TEXT NOT NULL DEFAULT '',
                `purchaseDate` TEXT NOT NULL DEFAULT '',
                `expiryDate` TEXT NOT NULL DEFAULT '',
                PRIMARY KEY(`id`)
            )
        """.trimIndent())
    }
}

/**
 * Retroactive fixes for installs that went v1→v2→v3 WITHOUT the adapterMounts column fix,
 * and to add expiryDate to bulk_rolls if it was created without it.
 * Uses pragma-based existence checks instead of try/catch to be safe on all SQLite versions.
 */
val MIGRATION_3_4 = object : Migration(3, 4) {
    override fun migrate(db: SupportSQLiteDatabase) {
        // Check if adapterMounts already exists before adding it
        val camerasCursor = db.query("PRAGMA table_info(cameras)")
        val hasAdapterMounts = generateSequence { if (camerasCursor.moveToNext()) camerasCursor else null }
            .any { it.getString(it.getColumnIndexOrThrow("name")) == "adapterMounts" }
        camerasCursor.close()
        if (!hasAdapterMounts) {
            db.execSQL("ALTER TABLE cameras ADD COLUMN adapterMounts TEXT NOT NULL DEFAULT '[]'")
        }

        // Check if expiryDate already exists in bulk_rolls
        val bulkCursor = db.query("PRAGMA table_info(bulk_rolls)")
        val hasExpiry = generateSequence { if (bulkCursor.moveToNext()) bulkCursor else null }
            .any { it.getString(it.getColumnIndexOrThrow("name")) == "expiryDate" }
        bulkCursor.close()
        if (!hasExpiry) {
            db.execSQL("ALTER TABLE bulk_rolls ADD COLUMN expiryDate TEXT NOT NULL DEFAULT ''")
        }
    }
}

/** Add mfFormat to cameras; filmFormat and frameCount to films (v4 → v5) */
val MIGRATION_4_5 = object : Migration(4, 5) {
    override fun migrate(db: SupportSQLiteDatabase) {
        val camCursor = db.query("PRAGMA table_info(cameras)")
        val hasMfFormat = generateSequence { if (camCursor.moveToNext()) camCursor else null }
            .any { it.getString(it.getColumnIndexOrThrow("name")) == "mfFormat" }
        camCursor.close()
        if (!hasMfFormat) {
            db.execSQL("ALTER TABLE cameras ADD COLUMN mfFormat TEXT NOT NULL DEFAULT ''")
        }

        val filmCursor = db.query("PRAGMA table_info(films)")
        val cols = generateSequence { if (filmCursor.moveToNext()) filmCursor else null }
            .map { it.getString(it.getColumnIndexOrThrow("name")) }.toSet()
        filmCursor.close()
        if ("filmFormat" !in cols)
            db.execSQL("ALTER TABLE films ADD COLUMN filmFormat TEXT NOT NULL DEFAULT '135 (35mm)'")
        if ("frameCount" !in cols)
            db.execSQL("ALTER TABLE films ADD COLUMN frameCount INTEGER NOT NULL DEFAULT 36")
    }
}

/** Add cost tracking fields: costPerRoll to films, totalCost to bulk_rolls, devCost/scanCost/isSelfDev to rolls (v5 → v6) */
val MIGRATION_5_6 = object : Migration(5, 6) {
    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL("ALTER TABLE films ADD COLUMN costPerRoll REAL NOT NULL DEFAULT 0.0")
        db.execSQL("ALTER TABLE rolls ADD COLUMN devCost REAL NOT NULL DEFAULT 0.0")
        db.execSQL("ALTER TABLE rolls ADD COLUMN scanCost REAL NOT NULL DEFAULT 0.0")
        db.execSQL("ALTER TABLE rolls ADD COLUMN isSelfDev INTEGER NOT NULL DEFAULT 0")
        db.execSQL("ALTER TABLE bulk_rolls ADD COLUMN totalCost REAL NOT NULL DEFAULT 0.0")
    }
}

/** Add purchaseDate to films (v6 → v7) */
val MIGRATION_6_7 = object : Migration(6, 7) {
    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL("ALTER TABLE films ADD COLUMN purchaseDate TEXT NOT NULL DEFAULT ''")
    }
}

/**
 * Add stockAccent to films (v7 → v8).
 *
 * Blank is the meaningful default, not a placeholder: it means "derive the
 * colour from the stock name and process", so existing rows keep working and
 * only stocks the user deliberately recolours carry a stored value.
 */
val MIGRATION_7_8 = object : Migration(7, 8) {
    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL("ALTER TABLE films ADD COLUMN stockAccent TEXT NOT NULL DEFAULT ''")
    }
}

/**
 * Add the gear limits the meter clamps against (v8 → v9).
 *
 * Every column defaults to "unknown" rather than to a plausible value. The meter
 * treats unknown as unclamped, so an install that never fills any of this in
 * behaves exactly as it did before — and a guessed default would be worse than
 * nothing, because it would hazard-stripe a rung the gear can actually reach.
 */
val MIGRATION_8_9 = object : Migration(8, 9) {
    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL("ALTER TABLE cameras ADD COLUMN fastestShutter TEXT NOT NULL DEFAULT ''")
        db.execSQL("ALTER TABLE cameras ADD COLUMN slowestShutter TEXT NOT NULL DEFAULT ''")
        db.execSQL("ALTER TABLE cameras ADD COLUMN hasBulb INTEGER NOT NULL DEFAULT 0")
        db.execSQL("ALTER TABLE lenses ADD COLUMN minAperture TEXT NOT NULL DEFAULT ''")
    }
}

/**
 * Let one chemistry row be a whole kit (v9 → v10).
 *
 * Every existing row is a single chemical, which is exactly what an empty step
 * list and a blank process mean — nothing about it changes.
 */
val MIGRATION_9_10 = object : Migration(9, 10) {
    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL("ALTER TABLE chemicals ADD COLUMN kitSteps TEXT NOT NULL DEFAULT '[]'")
        db.execSQL("ALTER TABLE chemicals ADD COLUMN process TEXT NOT NULL DEFAULT ''")
        db.execSQL("ALTER TABLE chemicals ADD COLUMN kitTempC TEXT NOT NULL DEFAULT ''")
    }
}

/**
 * Give fixed-lens bodies the aperture range of their built-in lens (v10 → v11).
 *
 * Blank means unknown and unknown means unclamped, so every existing camera
 * meters exactly as it did before.
 */
val MIGRATION_10_11 = object : Migration(10, 11) {
    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL("ALTER TABLE cameras ADD COLUMN maxAperture TEXT NOT NULL DEFAULT ''")
        db.execSQL("ALTER TABLE cameras ADD COLUMN minAperture TEXT NOT NULL DEFAULT ''")
    }
}

/**
 * Store each meter focal preset as a zoom ratio (v11 → v12).
 *
 * Presets used to be a focal length divided by a hard-coded 23 mm. The ratio
 * starts at 0, which the app reads as "work it out from the old row" and fills
 * in on the next launch (ZoomLevel.upgradedFromLegacy), so the zoom applied
 * stays what it was.
 */
val MIGRATION_11_12 = object : Migration(11, 12) {
    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL("ALTER TABLE zoom_levels ADD COLUMN ratio REAL NOT NULL DEFAULT 0")
        db.execSQL("ALTER TABLE zoom_levels ADD COLUMN manual INTEGER NOT NULL DEFAULT 0")
    }
}

/**
 * Give every lens, and every fixed-lens body's built-in one, its own aperture
 * scale (v12 → v13): how far apart the ring's clicks are, and any stops it has
 * off the standard scale.
 *
 * Existing rows get whole-stop clicks and no custom stops. The meter used to
 * offer third stops on every lens, which is what made its ladder drift from
 * f/5.6 to f/5 as the light dropped; whole stops are what most manual rings are
 * engraved with, and a lens with finer clicks is one dropdown away.
 */
val MIGRATION_12_13 = object : Migration(12, 13) {
    override fun migrate(db: SupportSQLiteDatabase) {
        for (table in listOf("lenses", "cameras")) {
            db.execSQL("ALTER TABLE $table ADD COLUMN apertureStep TEXT NOT NULL DEFAULT 'full'")
            db.execSQL("ALTER TABLE $table ADD COLUMN customApertures TEXT NOT NULL DEFAULT '[]'")
        }
    }
}

/**
 * Date each stage of a roll (v13 → v14): when it was marked finished,
 * developed and scanned. Until now only the load date was kept.
 *
 * Existing rolls get nulls. The dates were never recorded, and inventing them
 * would be worse than admitting it; anything that wants a roll's finish date
 * falls back to its last logged frame.
 */
val MIGRATION_13_14 = object : Migration(13, 14) {
    override fun migrate(db: SupportSQLiteDatabase) {
        for (column in listOf("finishedAt", "developedAt", "scannedAt")) {
            db.execSQL("ALTER TABLE rolls ADD COLUMN $column TEXT")
        }
    }
}

/**
 * Let a 6x4.5 body say how many frames it fits on a 120 roll (v14 → v15):
 * 15 on a Mamiya 645 or Bronica ETR, 16 on a Fuji GA645.
 *
 * Existing cameras get 0, which means the format's usual count, so a 6x4.5
 * body keeps loading 16-frame rolls until its owner picks 15.
 */
val MIGRATION_14_15 = object : Migration(14, 15) {
    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL("ALTER TABLE cameras ADD COLUMN mfFrames INTEGER NOT NULL DEFAULT 0")
    }
}

@Database(
    entities = [
        FilmStock::class, Camera::class, Lens::class,
        Accessory::class, Roll::class, Chemical::class,
        ZoomLevel::class, Setting::class, BulkRoll::class
    ],
    version = 15,
    // Schemas are exported to app/schemas (see build.gradle.kts) so future
    // migrations can be written/tested against exact historical definitions
    exportSchema = true
)
@TypeConverters(
    StringListConverter::class,
    ShotListConverter::class,
    DevLogConverter::class,
    KitStepListConverter::class,
    ScanLogConverter::class
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun filmDao(): FilmDao
    abstract fun cameraDao(): CameraDao
    abstract fun lensDao(): LensDao
    abstract fun accessoryDao(): AccessoryDao
    abstract fun rollDao(): RollDao
    abstract fun chemicalDao(): ChemicalDao
    abstract fun zoomLevelDao(): ZoomLevelDao
    abstract fun settingDao(): SettingDao
    abstract fun bulkRollDao(): BulkRollDao
}
