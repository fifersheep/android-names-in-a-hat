# Plan — Bespoke S1: Stagecraft theme and component kit (NAM-15)

## Intent
Lay the foundation the other bespoke tickets (S2–S8) build on: fixed Top Hat tokens, the three bundled faces, the whole-name serif fallback, named springs, a haptics helper and the reusable kit (gold, ink and ghost buttons, ticket snackbar, menu, dot grain). No screen is restyled. The 3.0 screens keep working and look interim.

## Acceptance criteria
- [ ] AC1 `ui/theme` has no dynamic-colour branch: `grep -rn "dynamic.*ColorScheme" app/src` is empty. On an API 31+ emulator with a non-purple wallpaper, the page background is `#F3EFFA` in light and `#131318` in dark, with list cards `#FFFFFF` and `#1F1F25`. Check with a screenshot and a colour pick.
- [ ] AC2 `res/font` holds `dm_serif_display.ttf`, `bricolage_grotesque.ttf` (weight axis only), `dm_mono_regular.ttf` and `dm_mono_medium.ttf`. The APK built by `assembleRelease` (unminified, `app/build.gradle.kts:48`) grows by ≤ 180 KB against the baseline. Use `assembleDebug` if release signing isn't available locally, and record which one was used. Both sizes go in workflow.md. The OFL texts for Bricolage and DM Mono are in `assets/licenses`.
- [ ] AC3 JVM test: "Łukasz", "Zoë" (both NFC and decomposed), "Anaïs" and "Ţ"-free Latin names → DM Serif. "Дмитрий", "Νίκος", "Nguyễn" and the mixed "Zoë Дмитрий" → `FontFamily.Serif`. The test runs against the real coverage set generated from the bundled font's cmap.
- [ ] AC4 `GoldButton`, `InkButton`, `GhostButton`, `TicketSnackbar`, `StageMenu` and `Modifier.dotGrain()` exist in `ui/components`, each with light and dark `@Preview`s. A Robolectric `KitSmokeTest` composes each one in light and dark. It asserts the buttons' height is at least 56 dp and the Undo pill's touch target at least 48 dp.
- [ ] AC5 `Haptics` covers every row of spec §Haptics. `HapticsTest` (JUnit) asserts the effect chosen for every moment at API 26, 29, 30 and 34, including Shake = 3 × `CLOCK_TICK`.
- [ ] AC6 `grep -rn "MaterialExpressiveTheme\|MotionScheme.expressive" app/src` is empty.
- [ ] AC7 The verify command passes (including the existing `DrawChipSemanticsTest`). On an emulator these still work: Lists → Edit list → Draw → reveal → reset → Undo, and delete list → Undo.

## Approach
`NamesTheme` provides `LocalStagecraftColors`: light and dark `StagecraftColors` holding every §Colour token, plus the stub cycle. A `Stagecraft` accessor object exposes `.colors`, `.type` and `.springs`. Underneath is a plain `MaterialTheme` with these pieces:

- **ColorScheme:** the existing Top Hat scheme with the overrides below. Every other role keeps its current value.

  | Role | Light | Dark |
  |---|---|---|
  | `background` = `surface` | `bg` `#F3EFFA` | `#131318` (unchanged) |
  | `surfaceContainer` = `surfaceContainerLowest` | `card` `#FFFFFF` | `#1F1F25` / `#0E0E13` (unchanged) |

  This keeps the `background == surface` invariant (`Color.kt:9`). In light, the interim cards and bars move from tinted-on-white to white-on-tinted, which is the bespoke relation (`card` on `bg`). Dark already matches the tokens.
- **Typography:** body, title, label and headlineSmall use Bricolage, so there's no third face; display and headlineLarge/Medium stay DM Serif. Bricolage is declared at W400, W500, W600 and W700 through `FontVariation`, so Material's W500 roles stay medium.
- **MotionScheme:** `StagecraftMotionScheme : MotionScheme`. Spatial specs use the toggle spring (damping 0.55, stiffness 700); fast and slow are stiffness variants. The effects specs are critically damped (damping 1.0, as in M3's own schemes), so colour and alpha never overshoot. The three existing `motionScheme` call sites keep a spring feel until S4 and S6 replace them.

**Name fallback (SD11). This deviates from the ticket's `Paint.hasGlyph` note.** `hasGlyph` checks the whole fallback chain, so on a device it returns true for Cyrillic (`Paint.java:3049`), and the font would mix within one name. Instead:

- A script, `docs/design/bespoke-checks/dm_serif_coverage.py`, reads DM Serif's cmap with fontTools and generates `ui/theme/DmSerifCoverage.kt`, a sorted array of code-point ranges.
- `nameFontFamily(name: String): FontFamily` first normalises to NFC. It skips whitespace and Unicode punctuation, and returns `DmSerifDisplay` only if every remaining code point is in the set; otherwise it returns `FontFamily.Serif`. Results are cached in an LRU cache.
- It needs no Context and is pure JVM-testable.

Alternative: `TextRunShaper` (API 31+ only). Rejected because minSdk is 26.

**Haptics.** `hapticFor(moment, sdkInt): HapticEffect` is a pure function. The sealed `HapticEffect` has these variants:

- `Feedback(constant, repeat = 1)`
- `HeavyClick`
- `None`

`rememberHaptics()` plays `Feedback` through `View.performHapticFeedback`, with the repeats about 60 ms apart. It plays `HeavyClick` through `Vibrator.vibrate(EFFECT_HEAVY_CLICK)` (see the Assumptions for the VIBRATE question).

## Assumptions & open questions
- [answered 2026-12-07; re-confirmed 2026-12-09 with the compliance doc in view] Add `android.permission.VIBRATE` for the stamp's `EFFECT_HEAVY_CLICK`. The critic found that `docs/play-store-compliance.md:87,96` says "no `<uses-permission>` entries" and "verify before each upload: no new `<uses-permission>`". That is a Families-policy release check the earlier answer didn't take into account.
  - If kept: Task 5 updates that doc to allow VIBRATE as a normal install-time permission. The privacy policy (`docs/privacy-policy.html:104`, "no runtime permissions") stays accurate.
  - The haptic-setting gate applies only on API 29–32 (`HAPTIC_FEEDBACK_ENABLED` plus `View.isHapticFeedbackEnabled`). On 33+, `USAGE_TOUCH` attributes let the system apply the user setting.
  - If dropped: the stamp uses `CONFIRM` on 30+ and `LONG_PRESS` below, with no manifest change.
- [answered 2026-12-07] Mode: full.
- [assumed] Bricolage is instanced with `wdth=100, opsz=14` pinned, as `font_cost.py:65` does ("bundle this", spec §Fonts).
- [assumed] Fonts come from google/fonts on GitHub. fontTools runs in a scratchpad venv because it isn't installed.
- [assumed] The colour-role overrides are exactly the table in Approach. Every other role keeps its `Color.kt` value.
- [assumed] Interim screens get the new faces through `MaterialTheme.typography`, with no screen edits ("look interim", AC7). The kit isn't wired into screens, and the `SnackbarHost`s keep the default snackbar until S2–S6.
- [assumed] The name rule ignores whitespace and punctuation. Any other uncovered code point, emoji included, sends the whole name to the system serif. That is conservative and follows SD11.
- [assumed] Window background in `themes.xml` (+ night) = `bg`, to avoid a flash before Compose draws.
- [assumed] The "Draw: shake → 3 × CLOCK_TICK" row stays as a `Shake` moment even though SD2 dropped shake-to-draw. AC5 says "every row".
- [assumed] Named springs are limited to what the spec gives numbers for: the toggle spring, plus the critically damped effects spec. The peek, squash, deal and sheet springs belong to S4, S5 and S6, which tune them on a device (YAGNI).
- [assumed] The dot grain and the stub colours are in S1, because the ticket's Spec list names "the dot grain" under Shape and material, and the stubs are colour tokens.
- [open — S2 (NAM-16)] Dropping the `material3 1.5.0-rc01` pin. Only `SegmentedListItem` (`ListsScreen.kt:221`) needs 1.5; the flexible top bars exist in 1.4. This goes on NAM-15 as a comment.
- [open — owner, after S7] Check the haptic fallbacks on a real device (spec Q3).

## Tasks
1. **Fonts and coverage.**
   - Fetch the OFL sources and set up a scratch venv with fontTools.
   - Run `font_cost.py` and bundle `wght_only.ttf` and the DM Mono files.
   - Add the OFL texts.
   - Write `dm_serif_coverage.py` and generate `DmSerifCoverage.kt`.
   - Files: `res/font/*`, `assets/licenses/OFL-{BricolageGrotesque,DMMono}.txt`, `docs/design/bespoke-checks/dm_serif_coverage.py`, `ui/theme/DmSerifCoverage.kt`.
   - Verify: `:app:compileDebugKotlin`, then compare the APK size with the baseline and log both in workflow.md.
2. **Tokens and theme.**
   - Add `StagecraftColors`, the light and dark sets and the stubs to `Color.kt`, and apply the role overrides.
   - In `Theme.kt`, replace Expressive and dynamic colour with `MaterialTheme` plus the locals and the `Stagecraft` accessor.
   - Set the window background.
   - Files: `ui/theme/{Color,Theme}.kt`, `res/values{,-night}/{themes,colors}.xml`.
   - Verify: the AC1 and AC6 greps, and `:app:testDebugUnitTest --tests '*DrawChipSemanticsTest*'`.
3. **Type and name fallback.**
   - Add the Bricolage (400/500/600/700), DM Serif and DM Mono families.
   - Add `StagecraftType`: mono labels with 0.12 em tracking, buttons at 17 sp bold.
   - Remap `NamesTypography`.
   - Add `nameFontFamily` in `NameFont.kt`.
   - Files: `ui/theme/{Type,NameFont}.kt`, `test/.../ui/theme/NameFontTest.kt`. `DrawChipSemanticsTest` is affected because it now loads Bricolage.
   - Verify: `:app:testDebugUnitTest --tests '*NameFontTest*' --tests '*DrawChipSemanticsTest*'`.
4. **Motion.**
   - Add `StagecraftSprings` and `StagecraftMotionScheme`, and wire them into the theme.
   - Files: `ui/theme/Motion.kt`, `Theme.kt`.
   - Verify: compile. On the emulator, the Draw chip toggle and the reveal spring, and the chip colour changes don't overshoot.
5. **Haptics.**
   - Add `HapticMoment`, `HapticEffect`, `hapticFor` and `rememberHaptics`.
   - If VIBRATE is kept: add it to the manifest and the compliance doc.
   - Files: `ui/theme/Haptics.kt`, `AndroidManifest.xml`, `docs/play-store-compliance.md`, `test/.../ui/theme/HapticsTest.kt`.
   - Verify: `--tests '*HapticsTest*'`, then `:app:lintDebug`.
6. **Kit.**
   - `PressableButton`: hard edge drawn with `drawBehind`, `brass` for gold and 35% black for ink, pressing down 3 dp. Full pill, 56 dp minimum height. It has gold, ink and ghost variants.
   - `TicketSnackbar`: `head` container with `bg2` text, a gold mono Undo pill, 16 dp corners and a 48 dp touch target.
   - `StageMenu` and `StageMenuItem`: `bg2`, 16 dp corners, 48 dp items with icons.
   - `Modifier.dotGrain()`.
   - Every part gets light and dark previews.
   - Files: `ui/components/{StageButtons,TicketSnackbar,StageMenu,DotGrain}.kt`, `test/.../ui/components/KitSmokeTest.kt`.
   - Verify: `--tests '*KitSmokeTest*'`, then `:app:lintDebug`.
7. **Close-out.**
   - Comment on NAM-15 that only `SegmentedListItem` still needs material3 1.5.
   - Run the full verify, then the emulator smoke test (AC1, AC7).

## Out of scope
- Restyling or rewiring any screen. That includes using the kit or `nameFontFamily` at call sites. This is S2–S6.
- Screenshot tests (S8).
- Dropping the material3 pin (after S2).
- Peek, squash, deal and sheet springs (S4–S6).
- Haptics firing in screens.

## Verification
- Machine: `./gradlew --no-watch-fs :app:assembleDebug :shared:allTests :app:testDebugUnitTest :app:lintDebug`
- Outcome:
  - Install the debug build on `niah_debug_api36` (never `api36_niah`) with a non-indigo wallpaper.
  - In light and dark, the Lists page and cards match the AC1 colours and the body text is Bricolage.
  - Run list → Edit list → add names → Draw → reveal → reset → Undo, and delete list → Undo. Everything works as before.
  - Check the kit through its previews and `KitSmokeTest`.
