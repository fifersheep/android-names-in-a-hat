# Review — NAM-15 Stagecraft theme and component kit

One `flow-reviewer` pass over `main...9e22a8b` against plan.md. Fixes follow at 7e86f4b, 9a028e2 and 8899975.

## Blocking
| # | Finding | Action |
|---|---|---|
| B1 | `StageButtons.kt` `PressableButton`: the outer `Box` didn't pass min constraints to the face. With `fillMaxWidth`, `weight` or a fixed height, the edge filled the space but the face stayed content-sized (reproduced: face 67 dp in a 320 dp parent). | **Fixed** 7e86f4b: `propagateMinConstraints = true`. New test `a fill-width button stretches its face not just its edge`, red first, then green. Seen in `screens/kit-{light,dark}.png` (full-width and weighted rows). |

## Advisory
| # | Finding | Action |
|---|---|---|
| A1 | AC6's literal grep matched a KDoc line in `Motion.kt` that mentions `MotionScheme.expressive()`. | **Fixed** 8899975: reworded. The grep is now empty. |
| A2 | Three new `InlinedApi` lint warnings in `hapticFor` (SEGMENT_TICK, CONFIRM, REJECT). The constants are gated by the `sdkInt` parameter, which lint can't see. | **Fixed** 8899975: `@SuppressLint("InlinedApi")` with a reason. The lint report now has 0 InlinedApi warnings. |
| A3 | The snackbar's Undo semantics read "UNDO": TTS may spell it out, and S2–S6 tests would need the capitals. | **Fixed** 9a028e2: capitals are visual only; content description = label as written. KitSmokeTest asserts it. |
| A4 | Motion's fast and slow spatial specs also change damping (0.6 and 0.65), not only stiffness as the plan said. It wasn't in Deviations. | **Recorded** in Deviations and documented in KDoc (8899975). |
| A5 | The interim `defaultSpatialSpec` (0.55, 700) is bouncier than 3.0's (0.8, 380). It feeds `animateContentSize` (DrawComponents) and the reveal cards. | **Follow-up** for S4/S6 (noted in the KDoc). The plan accepted it. |
| A6 | Bricolage's instanced fvar defaults to `wght` 800. Any path that drops variation settings would draw ExtraBold. | **Checked**: a native-graphics Robolectric capture shows 400, 500, 600 and 700 as distinct (`screens/kit-light.png`), and the emulator shows regular body text. No change. |

## Deviations judged by the reviewer
All four are sound: the extra contrast.py tokens, the letters-only name rule, the compliance doc's per-upload bullet only, and `StagePreviews.kt`.

## Acceptance criteria
| AC | Status | Evidence |
|---|---|---|
| AC1 fixed tokens, no dynamic colour | MET | The grep is empty. Pixel picks on niah_debug_api36 (API 36): light page `#F3EFFA`, card `#FFFFFF`; dark page `#131318`, card `#1F1F25` (`screens/lists-{light,dark}.png`). |
| AC2 fonts ≤ 180 KB | MET | The release APK grew +139,448 B (≈136 KB). Bricolage fvar is `wght` only. OFL texts are added. |
| AC3 whole-name fallback | MET | NameFontTest 8/8 runs against the generated coverage. The reviewer regenerated the coverage from the cmap independently, and it matched exactly. The render shows the Cyrillic, Greek and Vietnamese names entirely in the system serif and "Łukasz Zoë" in DM Serif. |
| AC4 kit and previews | MET | Six parts, each with `@StagePreviews`. KitSmokeTest 3/3 (light, dark, fill width). Renders in `screens/kit-*.png`. |
| AC5 haptics | MET | HapticsTest 2/2: every moment at API 26, 29, 30 and 34, plus the edges at 28, 29 and 33. Shake = 3 × CLOCK_TICK. |
| AC6 Expressive gone | MET (after A1) | `grep -rn "MaterialExpressiveTheme\|MotionScheme.expressive" app/src` is empty. |
| AC7 3.0 screens work | MET | Verify passes at 8899975 (178 app tests, 0 failures). Emulator: chip toggle, Draw 1 → reveal → Done, reset → Undo, delete list → Undo, and Edit list all work. |

## Checked (reviewer)
The reviewer checked conformance for every commit, plus:
- every colour value against the spec, the stubs and the grain alphas;
- the font axes;
- the name-rule internals: NFC, code points, binary search and the synchronised LRU;
- the API gating in haptics;
- the generic MotionScheme;
- the kit's modifier order and semantics;
- every consumer of the changed colour roles.

No CI, Gradle or lint config was changed.

## Re-verification
- `./gradlew --no-watch-fs :app:assembleDebug :shared:allTests :app:testDebugUnitTest :app:lintDebug`: exit 0 at 8899975, 178 app unit tests, 0 failures, 0 skipped.
- `verify-app`: none is configured. The kit isn't wired into screens, so it was driven through a temporary native-graphics Robolectric capture (not committed), and the screenshots were checked. The screens were checked on the emulator in Task 7. The review fixes don't touch screen code.
