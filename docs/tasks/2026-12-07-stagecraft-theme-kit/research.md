# Research — NAM-15 Stagecraft theme and component kit

Spec: `docs/design/bespoke-spec.md` §Colour (l.69), §Type (l.106), §Shape (l.119), §Buttons (l.181), §Motion (l.271), §Haptics (l.306), §Contrast (l.331), §Fonts (l.393), §Hand-offs (l.449).

## Findings

### Current theme (`app/src/main/kotlin/uk/lobsterdoodle/namepicker/ui/theme/`)
- `Theme.kt:18-37` — `NamesTheme(darkTheme)` → `MaterialExpressiveTheme(colorScheme, MotionScheme.expressive(), NamesTypography)`; dynamic colour on API 31+ (`Theme.kt:31-36`), `TopHatLight/Dark` below. Callers: `MainActivity.kt`, `DrawChipSemanticsTest.kt`.
- `Color.kt` (84 lines) — `TopHatLight`/`TopHatDark` `ColorScheme`s (3.0 roles). Most bespoke tokens map onto these via the spec's "Nearest 3.0 role" column; dock/stage/stamp/paper/velvet etc. have no role.
- `Type.kt:10` — `DmSerifDisplay` family (only bundled font, `res/font/dm_serif_display.ttf`); `NamesTypography` puts it on display*/headlineLarge–Medium, rest system default.
- OFL licence text: `app/src/main/assets/licenses/OFL-DMSerifDisplay.txt` only. Bricolage + DM Mono licences must be added alongside.
- No `@Preview` anywhere in `app/src/main` yet — this ticket adds the first.
- `ui/components/` holds `HatIllustration.kt`, `SharedBounds.kt`, `UpButton.kt` — the natural home for kit parts.
- Window theme `res/values/themes.xml:4` is plain `android:Theme.Material.Light.NoActionBar` (+ `values-night`); window background doesn't match `bg` (`#F3EFFA`/`#131318`). Splash uses `@color/top_hat_indigo` `#35319A`.
- Manifest declares **no permissions** at all.

### Motion call sites that read `MaterialTheme.motionScheme`
- `ui/draw/DrawComponents.kt:175` (chip), `:289` (`defaultSpatialSpec<IntSize>`), `ui/draw/Reveal.kt:180` (`defaultSpatialSpec<Float>`). Dropping `MotionScheme.expressive()` silently makes these the *standard* (non-bouncy) scheme unless something replaces it.
- `MaterialTheme(colorScheme, motionScheme, shapes, typography, content)` exists in both material3 1.4.0 and 1.5.0-rc01 (javap on cached jars) — a custom `MotionScheme` can be passed without `MaterialExpressiveTheme`.

### What still needs material3 1.5 after S1 (for the ticket note)
Checked symbol presence in the cached 1.4.0 (BOM 2026.09.00's version) vs 1.5.0-rc01 jars:
| API | Where | In 1.4.0? | Removed by |
|---|---|---|---|
| `SegmentedListItem`, `ListItemDefaults.segmentedColors/Shapes` | `ui/lists/ListsScreen.kt:218-223` | **No — 1.5 only** | S2 (NAM-16) |
| `LargeFlexibleTopAppBar` | `ListsScreen.kt:120` | Yes (Expressive, experimental) | S2 |
| `MediumFlexibleTopAppBar` (+ `@OptIn(ExperimentalMaterial3ExpressiveApi)`) | `ui/draw/DrawScreen.kt:74,131` | Yes (experimental) | S4 (NAM-20) |
| `MaterialExpressiveTheme`, `MotionScheme.expressive()` | `Theme.kt` | Yes | **this ticket** |
So the pin is held by `SegmentedListItem` alone; it can drop after S2 (Draw's flexible bar compiles on 1.4 with opt-in).

### Material components the interim screens still use (need the underlying MaterialTheme mapping)
`Scaffold`, `SnackbarHost` (×3), `DropdownMenu`/`DropdownMenuItem` (×3), `ModalBottomSheet`, `OutlinedTextField` (×2), `Button`/`OutlinedButton`/`FilledTonalButton`/`TextButton`, `ExtendedFloatingActionButton`, `TopAppBar`, `HorizontalDivider`, `IconButton`/`FilledIconButton`.

### Tests
- `app/src/test/resources/robolectric.properties`: `sdk=34` (JDK 17 constraint). Prior art for Compose-under-Robolectric: `ui/draw/DrawChipSemanticsTest.kt:22`.
- Name fallback (AC3) via `Paint.hasGlyph`: under Robolectric's default (legacy) graphics shadows `hasGlyph` is not real; needs `@GraphicsMode(Mode.NATIVE)` (Robolectric 4.10+, project on 4.17) to load the real typeface. Risk — keep the glyph check behind a small seam so the "whole name or nothing" rule is also unit-testable with a fake.
- Haptics fallback (AC5) is a pure `(moment, sdkInt) → effect` mapping → plain JUnit, no device.

### Fonts
- Bundle per spec: Bricolage (wght only, `opsz=14, wdth=100` pinned by `docs/design/bespoke-checks/font_cost.py`), DM Serif Display Regular (already present), DM Mono Regular + Medium. Spec estimate ≈172 KB deflated total, i.e. ≈132 KB *added* (DM Serif already ships) — inside AC2's 180 KB.
- Sources: google/fonts `ofl/bricolagegrotesque/BricolageGrotesque[opsz,wdth,wght].ttf`, `ofl/dmmono/DMMono-{Regular,Medium}.ttf` (+ their `OFL.txt`). `fontTools` is **not installed** locally → use a scratch venv to run `font_cost.py`.
- Variable weight via `Font(R.font.x, weight, variationSettings = FontVariation.Settings(FontVariation.weight(n)))`, API 26+.
- DM Serif lacks Greek/Cyrillic/Vietnamese and has Latin Ext-A 67% — spec's "Missing name letters" column says none of the 89 European name letters are missing, so "Łukasz"/"Zoë" stay in DM Serif (AC3).

## Constraints & prior art
- Spec decisions: SD5 no dynamic colour, SD6 haptics table, SD11 whole-name fallback, SD2 shake-to-draw dropped.
- CI required checks `lint`, `unit-tests`, `assemble`, `ios-compile` — never rename jobs (memory: repo layout).
- Build gotchas memory: `--no-watch-fs`; no commas in KMP test names; Robolectric sdk=34; `:app:clean` after deleting res dirs.
- AC7: existing 3.0 screens must still build and work; they look interim until S2–S6.

## Open questions (triaged)

**Shape-changing → ask now**
1. Stamp haptic `EFFECT_HEAVY_CLICK` needs `Vibrator`, which needs `android.permission.VIBRATE` — the app's **first** permission (normal, install-time; no prompt). And `Vibrator` bypasses `performHapticFeedback`'s respect for the system setting, so we'd gate it ourselves (`VibrationAttributes.USAGE_TOUCH` on 33+). Alternative: stay permission-free and use `performHapticFeedback` for the stamp too (e.g. `CONFIRM` 30+ / `LONG_PRESS` below).

**Conventional defaults → record, don't ask**
- Tokens: `StagecraftColors` data class + `LocalStagecraftColors`, accessed via a `Stagecraft` object (`Stagecraft.colors`, `.type`, `.motion`). `MaterialTheme` underneath maps tokens to roles per the spec's "nearest 3.0 role" column; roles without a token keep the current Top Hat values.
- Typography: `MaterialTheme.typography` body/title/label → Bricolage, display/headline → DM Serif (so interim screens take the new faces); separate Stagecraft text styles for mono labels and the canvas sizes.
- Motion: named spring specs object, **and** a custom `MotionScheme` passed to `MaterialTheme` built from them, so the three `motionScheme` call sites keep a springy feel until S4/S6 replace them.
- Kit parts: gold/ink/ghost buttons with `drawBehind` hard edge, ticket snackbar (a `SnackbarHost` content lambda), `StageMenu` wrapper, dot-grain `Modifier`. Previews light+dark. **Not** wired into screens (S2–S6).
- Window background in `themes.xml` set to `bg` (light/night) to avoid a flash — small, in scope of "theme".

**Deferred / tunable (owner noted)**
- "Draw: shake → 3 × CLOCK_TICK" row survives in the haptics table though SD2 dropped shake-to-draw. Include the moment in the helper (AC5 says every row); whether anything fires it is S5/S6's call.
- Real-device check of haptic fallbacks: owner, after S7 (spec Q3).
- Dropping the 1.5 pin: after S2 (see table above).
