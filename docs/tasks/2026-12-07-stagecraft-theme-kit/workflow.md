---
task: stagecraft-theme-kit
title: Bespoke S1 — Stagecraft theme and component kit
ticket: NAM-15 — Bespoke S1: Stagecraft theme and component kit
ticket-id: NAM-15
tracker-synced: In Engineering
mode: full
platforms: 
phase: implementation
branch: flow/stagecraft-theme-kit
worktree: 
created: 2026-12-07
updated: 2026-12-09
---

## Next action
Implementation: Task 5 (haptics).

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
- [ ] 5. Haptics
- [ ] 6. Kit
- [ ] 7. Close-out

## Deviations
<!-- record at the moment they happen, never reconstructed later -->
- 2026-12-09 Task 2: StagecraftColors also carries the extra pairs from contrast.py (onAccent, dockHint=hint, paneSoft, table, tableSoft, sheet, link, fieldHint) so later tickets use the checked values; plan named only the §Colour table
- 2026-12-09 Task 3: name rule checks letters, digits and combining marks only (spec SD11 says "letter"); whitespace, punctuation and symbols incl. emoji are ignored — plan assumption had said emoji → system serif
