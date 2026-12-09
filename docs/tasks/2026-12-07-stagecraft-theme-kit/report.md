# Report — Bespoke S1: Stagecraft theme and component kit (NAM-15)

## Changed vs plan
All seven [plan](plan.md) tasks are done. Each has its own commit.

1. **Fonts and coverage.** Bundled `bricolage_grotesque.ttf` (weight axis only, made with `font_cost.py`), `dm_mono_regular.ttf` and `dm_mono_medium.ttf`, plus their OFL texts. The new `docs/design/bespoke-checks/dm_serif_coverage.py` generates `ui/theme/DmSerifCoverage.kt`: 43 ranges, 333 code points.
2. **Tokens and theme.** `StagecraftColors` holds light and dark values for every §Colour token, the stub cycle and the grain. It is provided through `LocalStagecraftColors`, and the `Stagecraft` accessor reads it.
   - `NamesTheme` is now a plain `MaterialTheme`. `MaterialExpressiveTheme`, `MotionScheme.expressive()` and dynamic colour are gone.
   - Light `background`/`surface` = `bg`, and `surfaceContainer(Lowest)` = `card`.
   - The window background is `bg`.
3. **Type and name fallback.** Bricolage at 400, 500, 600 and 700 through `FontVariation`; DM Serif; DM Mono.
   - Material roles are remapped: display and headlineLarge/Medium use DM Serif; everything else uses Bricolage.
   - `StagecraftType` has the `button` and `monoLabel` styles.
   - `nameFontFamily(name)` (SD11) normalises to NFC and returns DM Serif only if every letter, digit and mark is covered. Otherwise it returns `FontFamily.Serif`. Results go in an LRU cache.
4. **Motion.** `StagecraftSprings` holds the toggle spring (0.55 / 700) and a critically damped effect spring. `StagecraftMotionScheme` is passed to `MaterialTheme`.
5. **Haptics.** `HapticMoment` plus a pure `hapticFor(moment, sdkInt)`.
   - `rememberHaptics()` plays feedback through `View.performHapticFeedback`. It plays the stamp's `EFFECT_HEAVY_CLICK` through the Vibrator on API 29+, gated on the touch-feedback setting.
   - The manifest gains `VIBRATE`, and the per-upload check in `docs/play-store-compliance.md` now allows it.
6. **Kit.** Added to `ui/components`:
   - `GoldButton`, `InkButton` and `GhostButton`: pills with a hard edge drawn by `drawBehind` that presses down 3 dp.
   - `TicketSnackbar` with a gold mono Undo pill.
   - `StageMenu` and `StageMenuItem`.
   - `Modifier.dotGrain()`.

   Each has `@StagePreviews` in light and dark.
7. **Close-out.** Commented on NAM-15 that only `SegmentedListItem` still needs the material3 1.5 pin. Full verify and an emulator smoke test passed.

Review ([review.md](review.md)) fixed one blocking bug: buttons didn't pass a fill, weight or height down to the face. It also fixed three advisories, and the report re-verify caught one more lint warning, which is now fixed. No screen was restyled. The 3.0 screens pick up only the new colours, faces and springs through `MaterialTheme`.

## Deviations
- **Name fallback uses a generated code-point set, not `Paint.hasGlyph`** (approved at gate 1). `hasGlyph` checks the whole fallback chain (`Paint.java`: "Checking is done on the entire fallback chain"). On a device it returns true for Cyrillic, so names would mix fonts, which SD11 forbids. The set comes from the bundled font's cmap, works on API 26+, and needs no Context.
- **Extra tokens.** `StagecraftColors` also carries the pairs that `contrast.py` defines and checks: `onAccent`, `dockHint`, `paneSoft`, `table`, `tableSoft`, `sheet`, `link`, `fieldHint`. Later tickets then use contrast-checked values instead of inventing near-matches.
- **The name rule checks only letters, digits and combining marks.** Whitespace, punctuation and symbols, emoji included, are ignored. SD11 is about letters, and emoji come from the emoji font whatever the family, so treating them as uncovered would only push names like "Sam ⭐" to the system serif for nothing. The plan's assumption had said emoji → system serif.
- **Compliance doc.** Only the "verify before each upload" check changed to allow `VIBRATE`. The other bullet that mentions permissions describes the shipped v2.6.1 and stays as history. `docs/privacy-policy.html` ("no runtime permissions") is still accurate, because VIBRATE is install-time.
- **Haptic moments.** The spec's "Slip toggle, put back" row is split into `SlipToggle` and `PutBack`, so call sites read clearly. Both map to `CLOCK_TICK`.
- **`StagePreviews.kt`.** This file wasn't in the plan's file list. It is the light and dark multipreview annotation that AC4 needs. `PressableButton` is private behind the three variants.
- **Motion scheme damping.** The fast and slow spatial specs also change damping (0.6 / 1400 and 0.65 / 300), not only stiffness, so short and long moves settle without a wobble. This is documented in the KDoc.

## Evidence
Verify at d88f9ae: scope none, no platforms configured, so CI's four required jobs cover the same ground.
```
$ ./gradlew --no-watch-fs :app:assembleDebug :shared:allTests :app:testDebugUnitTest :app:lintDebug
BUILD SUCCESSFUL in 8s
121 actionable tasks: 7 executed, 114 up-to-date
app unit tests: 178, 0 skipped, 0 failures, 0 errors   (13 new: NameFontTest 8, HapticsTest 2, KitSmokeTest 3; counted from result XML)
shared tests:   328, 0 failures
lint: 0 errors, 18 warnings — all pre-existing dependency-version / targetSdk notices; none from this branch
```

| AC | Result |
|---|---|
| AC1 fixed tokens | `grep -rn "dynamic.*ColorScheme" app/src` returns nothing. Pixel picks on `niah_debug_api36` (API 36): light page `#F3EFFA`, card `#FFFFFF`; dark page `#131318`, card `#1F1F25`. See [lists-light](screens/lists-light.png) and [lists-dark](screens/lists-dark.png). |
| AC2 ≤ 180 KB | `assembleRelease` APK went from 15,053,459 B to 15,192,907 B, **+139,448 B (≈136 KB)**. |
| AC3 name fallback | `NameFontTest` passes 8/8 against the real coverage set: Łukasz, Zoë (NFC and decomposed), Anaïs, Søren and Ōta use DM Serif; Дмитрий, Νίκος, Nguyễn and "Zoë Дмитрий" use the system serif. The reviewer rebuilt the cmap independently and got an exact match. In the render ([kit-light](screens/kit-light.png)) the non-Latin names are entirely in the system serif. |
| AC4 kit | `KitSmokeTest` passes 3/3. In light and dark: buttons are ≥ 56 dp, Undo and menu items ≥ 48 dp, the actions fire, and the disabled button isn't clickable. A fill-width button's face fills its parent. The temporary native-graphics renders [kit-light](screens/kit-light.png) and [kit-dark](screens/kit-dark.png) were checked by eye: edges, the fill and weight rows, Bricolage 400–700 distinct, and mono labels. |
| AC5 haptics | `HapticsTest` passes 2/2: every moment at API 26, 29, 30 and 34, the switch-overs at 28, 29 and 33, and Shake = 3 × `CLOCK_TICK`. |
| AC6 | `grep -rn "MaterialExpressiveTheme\|MotionScheme.expressive" app/src` returns nothing. |
| AC7 | On the emulator, in dark: chip toggle; Draw 1 → reveal ([reveal-dark](screens/reveal-dark.png)) → Done; reset → Undo restored "1 drawn"; delete Beta → Undo restored it; Edit list opens ([edit-dark](screens/edit-dark.png)). `DrawChipSemanticsTest` passes 4/4. |

## Follow-ups
- **Drop the material3 1.5 pin** after S2 (NAM-16) removes `SegmentedListItem`. **1.5.0 final is now out** (per lint), so S2 can go straight to it, or to the BOM if 1.5 is in it.
- **The interim spatial spring** (0.55 / 700) is bouncier than 3.0's (0.8 / 380). Draw's `animateContentSize` and the reveal cards overshoot more until S4 and S6 replace them.
- **The ink button's 35% black edge is nearly invisible on the dark page.** That follows the spec, but it's worth a look on the canvas during S3 (Edit list Done).
- **Haptic fallbacks on a real device:** owner, after S7 (spec Q3).
- **The S2–S6 snackbar swap:** `SnackbarHost(state) { TicketSnackbar(it) }`. The Undo semantics stay "Undo", so existing tests keep working.
