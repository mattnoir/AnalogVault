# Changelog

Notable changes to Analog Vault, newest first. The format follows
[Keep a Changelog](https://keepachangelog.com) and versions follow
[Semantic Versioning](https://semver.org); see CONTRIBUTING.md for how entries
are added and releases are cut.

## [Unreleased]

## [0.11.0] - 2026-12-06

### Added
- Many more suggestions when you add gear: about 270 film stocks (including 2025–2026 releases such as Harman Red, Phoenix II, Kentmere Pan 200 and Kodacolor), about 1,260 cameras and about 1,370 lenses, up from about 110, 210 and 155. Picking a camera from the list now also fills in its lens system, mount and frame size; picking a lens fills in its brand, focal length (a zoom's wide end), widest aperture and mount.
- New mounts to choose from: Minolta A (Maxxum/Dynax), Konica AR, Praktica B, Exakta, Contax G, Contax/Kiev rangefinder, Pentax 67, Pentax 645, Mamiya 7, Mamiya 6, Mamiya C (TLR), Mamiya Press, Hasselblad H, Rollei 6000 and Fujifilm GX680.

## [0.10.0] - 2026-12-06

### Added
- A medium-format camera that shoots 6x4.5 can be set to 15 or 16 frames per roll of 120: Mamiya 645, Pentax 645 and Bronica ETR bodies fit 15, a Fuji GA645 16. Rolls loaded into it get that count (twice as many on 220), and a roll already loaded is re-counted if you change it. A 120 stock can also be set to 15 frames. Existing 6x4.5 cameras keep 16 until you change them.
- A frame logged from the light meter while it previews in black and white is shown in black and white, at the meter's contrast, in the shot log, contact sheet, map and PDF contact sheet. Opening a frame's photo now has a switch between black and white and colour, for frames logged either way.

### Fixed
- A camera's adapter mounts can now be any other mount, so you can record a Pentacon Six lens on a Mamiya 645 or a medium-format lens on a 35mm body. Medium-format cameras used to offer only T2. The adapter list shows the common pairings for the camera's mount first. Pentacon Six is now one of them for Mamiya 645, Nikon F, Canon EF, M42 and Pentax K.
- The light meter's preview keeps the focal length you picked when you come back to the app, instead of dropping to 1x while the preset still showed the old zoom.

## [0.9.1] - 2026-11-10

### Fixed
- Switching between the Numbers, Habits and Badges tabs in Stats no longer stalls partway through the slide.

## [0.9.0] - 2026-11-08

### Added
- **App icons in each palette**: Settings → Display has an App icon picker. The film-strip icon comes in each palette you've unlocked, its three frames in that palette's colours. The new icon goes in when you next leave the app; a home-screen shortcut follows it on launchers that support that.
- **Share a badge as an image**: an earned badge's sheet has a Share image button. It draws the badge as a frame on a contact sheet, in the palette you're using, with when and on which roll you earned it and your edge print along the rebate, and opens the share sheet, where you can save it or send it on. Under Safelight the image comes out in Dye Layer.
- **More rewards from badges**: grain stocks for the app's film grain (T-grain, Pushed, Sheet film), shutter-iris variants for the shutter button (five or nine blades, or rounded), your own edge print (a line of text along the edge of every roll and stock, and how the shot log prints frame numbers), and technique cards: earning a Craft badge or Sunny 16 opens a short note on that technique from its badge. Each badge says what it unlocks before you earn it; secrets keep theirs hidden. Choose them in Settings → Display. They're included in backups, along with the palette.
- **Palettes as secret rewards**: four secret achievements each unlock a palette of their own (Expired, Cyanotype, Slide and Aerochrome). A palette you haven't earned stays out of sight; once earned, it shows up in Settings → Display, and the badge says which palette it unlocked.
- **Achievements**: Stats has a third tab, Badges, laid out as a contact sheet of 42 achievements in three groups: milestones (first frame, finished rolls, stocks and formats shot, a roll taken all the way to scanned), craft (pushing, stand development, golden hour, shooting through an adapter) and secrets, which stay "???" until you earn them. They're worked out from what your vault already holds, so a vault you've used for a while starts with whatever it has already earned, dated by your own rolls. Tap a badge to see its tiers, when it was earned and the roll that earned it, and to open that roll. Earned badges are included in backups. Some count things only the app sees, such as darkroom timers run to the end, frames logged from the meter and backups made. Rolls now also record the date they were finished, developed and scanned. A new badge is announced with a banner across the top of the screen; tap it to see your badges. A badge earned with the app in the background, such as a darkroom timer finishing, comes as a notification instead, which can be turned off under Settings → Reminders. Home can show your latest badge and the nearest one to earn: turn the Achievements row on in More → Home layout.
- **Meter zoom across every lens, with a slider**: under the light meter's focal-length presets there is now a zoom slider. Below 1x it switches to the phone's ultrawide, and further up to each telephoto lens your phone has. The readout names the lens in use and the focal length it frames like.
- **Aperture clicks and custom stops per lens**: each lens (and the built-in lens of a fixed-lens camera) now has a Clicks setting, full, half or third stops, and a Custom stops field for off-scale apertures older lenses are engraved with, e.g. f/3.5 or f/4.5. The editor spells out every stop the ring has. The light meter, the shot sheet and the DOF calculator offer exactly those stops.
- **Set the aperture between its clicks**: in the light meter's A and M modes, a ring slider under the aperture controls sets the held aperture in tenths of a stop between the lens's stops, e.g. f/6.7 between f/5.6 and f/8. It drops onto a stop when you get close to one. Aperture priority picks the nearest shutter speed for it and shows how far off that leaves the frame. Logged frames keep the in-between value.

### Changed
- Settings → Display has a Palette picker in place of the Legacy amber switch. It shows each palette in its own colours; Dye Layer and Legacy amber are always there, and if Legacy amber was on, it still is.
- The light meter no longer offers apertures your lens doesn't have. Its exposure ladder used to snap to third stops, so the same lens read f/5.6, f/8, f/11 in one room and f/5, f/7.1, f/10 in a dimmer one. It now keeps to the lens's own stops, and each rung shows how far it lands off the reading instead (e.g. -0.3). Existing lenses are set to full stops; pick half or third stops in the lens editor if the ring has them.
- The light meter's focal lengths now come from your phone's own lens data: lens focal length, sensor size and crop factor. They used to assume every phone's main camera is 23mm. Each zoom level can be set by hand in the meter's EDIT sheet or under Settings → Light meter. A zoom level can also be added by focal length alone, e.g. 50mm. If the phone doesn't report its lens data, the focal lengths are marked with a "?" and a note asks you to set them. Presets the phone's cameras can't reach say OUT OF RANGE. Duplicate presets left behind by earlier restores are merged.

### Fixed
- Opening a roll from the shot map or the Home screen sometimes landed on the Rolls list instead of the roll itself.
- Tapping a selected focal-length preset again in the light meter left the camera zoomed in; it now goes back to 1x.

## [0.8.0] - 2026-11-01

### Added
- **Buffer frames when cutting bulk film**: the "Cut rolls" sheet has a Buffer frames field for the film your bulk loader fogs while loading each roll. Those frames come off the canister (and count toward each roll's cost) but not toward the roll's exposures. Change the number and a "Save as default?" button appears; saving makes it the value the field starts with next time.

### Fixed
- The LOAD ROLL button on bulk film cards in the Stash was missing whenever the card's tags didn't fit on one line: the wrapped line was cut off. Roll cards had the same problem with long tag lists.
- Backup, restore and shot-log export results now pop up at the bottom of the Backup screen instead of appearing below the cards, where they were missed unless you scrolled. Successes clear after a few seconds; errors stay until you close them.

## [0.7.1] - 2026-10-25

### Fixed
- Closing a bottom sheet with a flick takes a faster, more deliberate flick. Scrolling a long form back to its top no longer carries on into closing the sheet; pull it down with a new gesture from the top.

## [0.6.9] - 2026-10-25

### Added
- **Meter frame shape**: the light meter's viewfinder can crop the preview to the shape of the negative — 3:2, 4:3, 5:4, 1:1, 16:9, XPan or 3:1 — and turn it horizontal or vertical. AUTO (the default) takes the shape from the roll's camera: 3:2 for 35mm, square for a 6x6, 5:4 for a 6x7 or 4x5, and so on. When the camera doesn't say, as with a 120 body that has no shooting format, it comes from the film instead: a 16-exposure 120 roll is 6x4.5, a 12-exposure one 6x6. FILL keeps the old uncropped view. A GRID switch next to it hides or shows the thirds grid. Because the phone's sensor doesn't turn, a horizontal frame on an upright phone is a strip of a tall image, and the other way round.
- **Manual mode in the meter**: next to A and S, **M** lets you set the shutter and the aperture yourself. A needle shows how many stops over or under the reading you are, and the log button records the frame as you set it. Switching to M keeps the speed or stop the meter had just worked out, and settings your camera or lens can't reach are hatched.
- **Shutter priority dial**: in shutter priority the light meter now has a dial with every shutter speed, third stops included. Set any speed and the meter works out the aperture, the way the S mode on a camera does. Speeds the body can't run are hatched but can still be set, and when the light leaves no aperture on the scale the log button says so.
- **Black & white meter preview**: the light meter's viewfinder can show the scene in black and white, with a contrast ruler (set a little punchier than flat by default) to judge how tones will separate. It switches on by itself when the roll is black-and-white or infrared film; on any other roll a COLOUR / B&W switch turns it on.
- **Meter frames keep a photo**: logging a frame from the light meter with the camera on attaches what the viewfinder showed at that moment to the shot, so you can see what each frame was of in the shot log, contact sheet and map.

### Fixed
- Bottom sheets close again when flicked or dragged down, or when you tap outside them. Before, they followed your finger and then snapped back, and a tap outside did nothing. It takes a real flick or a long pull: a slow or short drag springs back, so resting a hand on a form won't throw it away.
- Tall bottom sheets stop below the status bar instead of running up under the clock.

## [0.6.8] - 2026-10-19

### Added
- **Custom timers linked to your chemistry**: each step of a custom timer can be linked to a chemical or a kit bath from the Chemistry tab. The step then keeps your own time, agitation and role, and lengthens by its per-roll amount as that chemistry wears. A pencil on the "From your chemistry" and "Your kits" timer cards opens that timer as a custom one, already linked, so you can change its agitation and times or add stop, fix and wash steps. A timer linked to a kit is listed under that kit in "Your kits".

## [0.6.6] - 2026-10-19

### Added
- **Meter priority lock**: the light meter can hold the aperture or the shutter while the light changes. Aperture priority opens the lens wide by default and picks the speed whose aperture is at or just wider than wide open; ↺ goes back to wide open after a rung was tapped.
- **Swap lenses in the meter**: on an interchangeable-lens camera, the meter lists every lens that fits the mount (natively or through an adapter) and meters against the one you pick. The roll keeps its own lens.

### Changed
- Exposures outside what the camera or lens can be set to stay hatched on the meter's ladder but can now be picked and logged; the log button marks them "beyond gear".

## [0.6.5] - 2026-10-19

### Added
- **Chemistry kits**: save a kit like Cinestill Cs41 or Kodak Flexicolor as one item with its own baths, temperature and shared roll count. It shows up under Timers as the full process, and each bath is lengthened by its own per-roll amount as the kit wears.
- **Fixed-lens aperture**: a fixed-lens camera can now carry its lens's widest and narrowest aperture. The light meter hatches exposures the lens can't reach, and the shot log's aperture list starts at the lens's widest stop.

### Fixed
- 120 and 220 rolls now get the frame count of the camera they're loaded into (8 in a 6x9, 10 in a 6x7, 16 in a 6x4.5, doubled for 220) instead of always 12. Rolls already in a camera are corrected too, unless more frames are logged than the new count allows.

[v0.5.0] - 2026-07-02
-
**Light meter overhaul**
- **Priority modes**: shutter-priority (fix shutter → solve aperture, as before), new **aperture-priority** (fix aperture → solve shutter, snapped to the standard scale with the exact time as footnote), and a full **EV table** mode listing every equivalent shutter/aperture pair — tap a row to select it.
- **Tap-to-meter**: in Spot / Center-Weighted mode, tap the viewfinder to place the AE metering region on the subject; double-tap to recenter. The reticle follows the tap.
- **Zone System placement**: in Spot mode, place the metered area on Zones II–VIII (e.g. Zone III shadow → −2 stops exposure). Mark shadow + highlight readings to see the scene contrast range in stops with an N/N±1 development hint.
- **Reciprocity failure correction**: when the shutter goes to 1 s or longer, a corrected exposure time is shown for a selectable film (Schwarzschild exponents for HP5+, Tri-X, T-Max, Delta, Fomapan, Acros, Portra and more, plus generic fallbacks).
- **Low-light honesty**: below the phone sensor's reliable range the meter now says so instead of showing confident nonsense.
- Meter readings, EV lock and zone marks now survive tab switches (state hoisted to the ViewModel); the exposure math moved into a pure, testable `Exposure` utility.

**Shooting quality-of-life**
- **Quick-log (+1)**: a one-tap frame counter on roll cards and the roll detail screen — logs a shot instantly with the last shot's exposure, current time, cached weather, and fills GPS asynchronously (if permission is already granted). Edit the details later.
- **DOF / hyperfocal calculator** on every lens card: aperture, focus distance and format in → near/far limits, total depth of field and hyperfocal distance out (format-correct circles of confusion, 35mm through 4×5).
- **Agitation cues**: while a darkroom timer runs, a short vibration marks each minute (classic "agitate 10 s per minute" rhythm). Toggle on the timer screen.

**Roll exports**
- **Per-roll CSV** (film/camera/dev header + one row per frame) and a **printable PDF contact sheet** (thumbnails + exposure data, A4, paginated) — from the Export button on each roll's shot log. Archive it with your negatives.
- **All-rolls CSV** export from the Backup screen for spreadsheet analysis.

**Reminders (opt-in, Settings)**
- Daily check with notifications for: film expiring within 60 days (or expired), finished rolls sitting undeveloped for 3+ weeks (latent image fades), and chemistry mixed 60+ days ago.
- Per-category toggles; per-item anti-nag (re-notified at most every 2 weeks); requests the notification permission on Android 13+.
- New dependencies: WorkManager + Hilt work integration.



[v0.4.1] - 2026-07-02
-
**Bug fixes**
- **Push/pull direction was inverted**
    - Shooting film above box speed (e.g. ISO 400 film at EI 800) was labelled "pull"; it is a push. Fixed in the load sheet and roll detail tags.
- **GPS and costs broken on comma-decimal locales**
    - GPS coordinates were formatted with the device locale ("40,416775, -3,703790"), which the shot map could not parse. Coordinates are now locale-invariant.
    - Editing a film/bulk/dev/scan cost on those locales pre-filled "12,50", which silently reset to 0 on save. Cost fields now format and parse locale-safely.
- **Shot photos could be silently deleted by the OS**
    - Photos were stored in the app cache, which Android purges under storage pressure. They now live in permanent app storage; existing photos are migrated (and paths rewritten) on first launch.
- **Backup fixes**
    - Export/import no longer runs file I/O on the main thread (could freeze the UI / ANR on large backups).
    - ZIP import now streams the archive instead of loading it fully into memory (OOM risk on photo-heavy backups).
    - Malformed or hand-edited backup files no longer crash mid-restore — missing fields are sanitised and corrupt records skipped.
- **Camera lifecycle**
    - The camera is now released when leaving the Meter tab or closing the photo-capture dialog (it previously kept running — privacy indicator on, battery draining).
    - A failed photo capture no longer crashes the app.
- **Darkroom timer rework**
    - The countdown is now wall-clock based (it used to drift and stall when the screen slept — ruinous for development timing).
    - A running timer survives switching tabs, the screen stays on while it runs, and the phone vibrates when a step completes.
- **Bulk film footage math was ~4× off**
    - "Frames per foot/metre" now uses realistic yields (≈6.5 frames/ft, ≈21/m — 100 ft ≈ 18×36exp rolls).
- **Wind speed in imperial mode**
    - Was labelled mph but showed the raw m/s value; now converted.

**Light meter improvements**
- Calibration offset now moves in **1/3-stop increments** (classic camera convention, was 1/5) and is displayed camera-style (+1⅓); the manual EV slider uses 1/3 steps too.
- Calibration offset, ISO, shutter and metering mode are now **persisted** — the comment said "persists" but they reset on every tab switch.
- The metering mode selector now actually applies an AE region for Spot / Center-Weighted (it previously only changed the overlay graphics); falls back to full-frame on unsupported devices.
- Suggested aperture snaps to the nearest standard third-stop f-number (what a lens ring can be set to), with the exact value shown as a footnote. Equivalent-exposure table snaps too.
- Live readings are throttled (~4 Hz) instead of recomposing the screen on every camera frame.
- Camera permission is no longer re-requested on every tab visit when already granted.

**Improvements**
- Weather screen and dashboard snapshot now respect the metric/imperial setting (temperature, wind, visibility).
- Shot photos are downscaled to real thumbnails (max 1280 px, EXIF rotation applied) — much smaller storage and backups.
- Films whose last roll was loaded are no longer invisible — a collapsible "Out of stock" section allows restocking or deleting them.
- New Settings toggle to disable the forced 120 Hz refresh rate (battery).
- Backup rules added (`dataExtractionRules`/`fullBackupContent`): user data is deliberately included in device backups, device-specific map prefs excluded.
- Room schema export enabled (schemas land in `app/schemas` on build) to de-risk future migrations.

**Removed / cleanup**
- Removed unused FileProvider declaration and `file_paths.xml`.
- Removed unused `navigation-compose` dependency (navigation is hand-rolled); `exifinterface` is now actually used (thumbnail rotation).
- Removed leftover debug `usesCleartextTraffic` manifest flag.
- Removed duplicate camera entries in the autocomplete database and a duplicate metadata key.
- Merged duplicate GPS helper functions; removed an unused variable in Stats.
- Backup screen copy no longer describes the old JSON-only format ("photos not included" — they are, when toggled).



[v0.4.0] - 2026-06-18
-
**Code rework and fixes**
- **Currency missing in Stats**
    - Fixed Stats tab not passing the user's selected currency.
    - Cost Breakdown now correctly respects the app currency setting instead of always displaying `€`.
    - Removed unreachable tab logic.

- **Progress calculations using legacy shot count**
    - Fixed progress tracking using the deprecated `shots` field instead of `frameCount`.
    - Updated:
        - Dashboard
        - Roll list cards
        - Roll details

- **Incorrect film format detection for shot options**
    - Replaced fragile shot-count string matching with proper `filmFormat` detection.
    - Correct handling added for:
        - 120
        - 220
        - 4×5
        - 110
        - 126
        - 135

- **Weather data race condition**
    - Fixed weather occasionally appearing empty on slower connections.
    - Weather loading now waits for the actual fetch result instead of relying on a fixed delay.


- **Removed**
  - Removed development HTTP logger that sent debug logs to local development endpoints.
  - Removed unused `LocalSetMapScreenActive` CompositionLocal left from removed navigation code.
  - Removed unused hardcoded currency symbol.
  - Removed unused "future use" code and related imports.
  - Removed unused GPS wrapper function.


- **Maintenance**
  - Fixed deprecated Material 3 `Divider` usage.
  - Replaced deprecated tab indicator implementation with the current approach.
  - Removed duplicate `SectionCard` component and switched to the shared component.
  - Limited OkHttp logging to debug builds only.
  - Simplified redundant cost filtering logic.
  - Extracted duplicated weather formatting code into a reusable function.
  - Corrected misleading comments around bottom sheet dismissal behavior.


- **UI Improvements**
  - Added missing borders to roll cards for visual consistency with other app surfaces.
  - Improved card styling consistency across the app.


- **Versioning**
  - Versioning now works and is not stuck at 1.0



**Feature work and further fixes**
- **Build / compilation**
    - Fixed an invalid Kotlin compiler flag and an incorrect `@Suppress` that broke the build.
    - Removed the no-op `ExperimentalCamera2Interop` opt-in (not an opt-in marker in CameraX 1.3.x) and unused CameraX interop imports.

- **Loading film into camera**
    - Unified the stash and Loaded-tab load flows into a single consistent sheet.
    - Load Date is now a date picker instead of free text.
    - Removed the manual exposure count — taken from the film's own frame count.
    - "Shoot at ISO" is now available when loading from stash.
    - Custom ISO values are now selectable (and can be added inline) in "Shoot at ISO".
    - Added an **Unload** button that returns a mistakenly-loaded roll to the stash.

- **Light meter "Use in Shot"**
    - Fixed the prefill being cleared before the shot sheet read it — shutter, aperture and ISO now carry over.
    - Aperture normalised to match the shot form's options (e.g. `f/8`, not `f/8.0`).
    - Fixed a stale meter reading re-opening the shot sheet when later opening the Loaded tab.

- **Costs**
    - Per-roll film cost now shown for bulk-cut rolls (canister price amortised per roll).
    - Fixed Stats cost total double-counting bulk canisters — now counts the uncut remainder.
    - Added a **Purchase Date** field to individual film stocks (previously bulk-only).

- **Date & time pickers**
    - Tap a day / month / year value to jump directly via a dropdown, not just the arrows.
    - Tap the time to open a classic analog clock.
    - Unified the expiry month/year picker to the same style.
    - Consistent year range across pickers (1950 → +30 years); shot log limited to the last 2 years.

- **Navigation**
    - Reworked into a clear hierarchy (Home → tabs → sub-screens); Back walks up toward Home.
    - System Back now closes an open roll before leaving the Loaded tab.
    - Tab transitions slide toward the side the target tab sits on (position-aware), instead of always one direction.
    - Subtle scale animation on the selected bottom-bar icon.

- **Units**
    - Metric / Imperial setting now applies to bulk film, showing canister length in `ft` or `m`.

- **Database**
    - Added migration to schema v7 for the new film purchase-date field.

- **Cleanup / warnings**
    - Set `isShrinkResources = true` on the minified release build (required alongside `isMinifyEnabled`).
    - Removed the dead EXIF reader path from the light meter (`ExifPanel`, `readExif`, unused state).
    - Removed unused variables, repository functions, imports, and a stale version-catalog alias.


**Known bugs**
-
- now I really don't know, make an issue if you find any