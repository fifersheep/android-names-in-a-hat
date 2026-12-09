---
task: stagecraft-theme-kit
title: Bespoke S1 — Stagecraft theme and component kit
ticket: NAM-15 — Bespoke S1: Stagecraft theme and component kit
ticket-id: NAM-15
tracker-synced: In Engineering
mode: full
platforms: 
phase: reporting
branch: flow/stagecraft-theme-kit
worktree: 
created: 2026-12-07
updated: 2026-12-09
---

## Next action
Review done (review.md): 1 blocking fixed (button min constraints), 3 advisories fixed, 1 recorded, 1 follow-up for S4/S6. Verify — scope: none (no platforms configured) — PASS at 8899975 (178 app tests). Next: reporting — report.md with evidence (screens/), open PR, move NAM-15 to In Review, hold at gate 2.

## Decision log
- 2026-12-07 mode: full (confirmed by user) — tokens, 4 fonts, name fallback, haptics, motion, buttons across many files; open questions (which components still need material3 1.5)
- 2026-12-07 Q: stamp haptic EFFECT_HEAVY_CLICK needs VIBRATE (first app permission) — add it or stay permission-free? A: add VIBRATE; Vibrator for the stamp on API 29+, gated on the system touch-feedback setting, LONG_PRESS below 29
- 2026-12-09 plan-review: critic found 2 blocking (Paint.hasGlyph checks the fallback chain → switch to generated DM Serif code-point set; VIBRATE conflicts with docs/play-store-compliance.md:87,96) + advisories; plan revised
- 2026-12-09 Q: keep VIBRATE given the compliance doc says no <uses-permission>? A: keep VIBRATE, update the compliance doc
- 2026-12-09 gate 1: plan approved by user

## Progress
- [x] 1. Fonts and coverage — release APK 15,053,459 → 15,192,907 B (+139,448 B ≈ 136 KB, AC2 ≤ 180 KB; assembleRelease, signed locally); DM Serif coverage 43 ranges / 333 code points
- [x] 2. Tokens and theme
- [x] 3. Type and name fallback — NameFontTest 8/8, DrawChipSemanticsTest 4/4
- [x] 4. Motion — compiles; on-device spring check folded into Task 7 smoke
- [x] 5. Haptics — HapticsTest 2/2 (every moment at API 26/29/30/34 + edges); lintDebug clean
- [x] 6. Kit — KitSmokeTest 2/2 (light + dark: ≥56 dp buttons, ≥48 dp Undo and menu item, actions fire, disabled not clickable); lintDebug clean
- [x] 7. Close-out — NAM-15 comment posted (only SegmentedListItem holds the 1.5 pin); full verify exit 0 (177 app unit tests, 0 failures); emulator smoke on niah_debug_api36 (API 36): light page #F3EFFA / card #FFFFFF, dark page #131318 / card #1F1F25 (pixel-picked); Bricolage + DM Serif visible; chip toggle, Draw 1 → reveal → Done, reset → Undo (restored "1 drawn"), delete Beta → Undo (restored), Edit list opens — all as before

## Deviations
<!-- record at the moment they happen, never reconstructed later -->
- 2026-12-09 Task 2: StagecraftColors also carries the extra pairs from contrast.py (onAccent, dockHint=hint, paneSoft, table, tableSoft, sheet, link, fieldHint) so later tickets use the checked values; plan named only the §Colour table
- 2026-12-09 Task 3: name rule checks letters, digits and combining marks only (spec SD11 says "letter"); whitespace, punctuation and symbols incl. emoji are ignored — plan assumption had said emoji → system serif
- 2026-12-09 Task 5: play-store-compliance.md — only the "verify before each upload" check was changed to allow VIBRATE; the line-87 bullet describes the shipped v2.6.1 and stays historical. HapticMoment splits the spec's "slip toggle, put back" row into SlipToggle + PutBack
- 2026-12-09 Task 6: added ui/components/StagePreviews.kt (light+dark multipreview annotation) — not in plan file list; PressableButton is private behind Gold/Ink/GhostButton
- 2026-12-09 Task 4 (found in review): StagecraftMotionScheme fast/slow spatial also change damping (0.6/1400, 0.65/300), not only stiffness as plan said — documented in KDoc
- 2026-12-09 reporting → implementation (backward): report re-verify showed 1 new lint warning from this branch (UseOfNonLambdaOffsetOverload, StageButtons.kt press offset); fixing before the PR
- 2026-12-09 code-review: offset fix is a no-logic modifier swap — prior reviewer pass stands; KitSmokeTest 3/3, lint 18 warnings (all pre-existing version/target notices)
