# Names in a Hat — bespoke design spec ("Stagecraft")

Status: **approved by the owner on 2026-12-07** (NAM-14). It builds on the [3.0 spec](3.0-spec.md) and replaces only what it says it replaces.
Mock-ups: the Claude Design canvas **Names in a Hat 3.1 — Bespoke** ([Links](#links)). The canvas is private and is the source of truth for visuals; this document is the source of truth for behaviour, values and scope.

The section anchors are **frozen** once approved: tickets will link to them.

<a id="summary"></a>
## Summary

Same palette, same vocabulary and the same draw rules as 3.0, with custom materials instead of stock Material 3:

- **Names are paper slips** (In, Out, Drawn) instead of chips.
- **The hat is the one big control.** A dock with a gold hat button replaces the stepper and the Draw button.
- **Lists are admission tickets** with a perforated, notched stub.
- **Edit list is a numbered register.**
- **The reveal is a stage:** curtains, a spotlight and slips flying out of the hat.
- **Foldables are designed for**, including book and tabletop postures. Google Play requires foldable screenshots from April 2027.

<a id="carry-over"></a>
## What carries over from 3.0

Everything in the 3.0 spec stands unless this table changes it.

| 3.0 | Status here | Where |
|---|---|---|
| D1 vocabulary, D2 "in the hat" | Kept | [3.0 Vocabulary](3.0-spec.md#vocabulary) |
| D3 destinations, D4 launch and active list | Kept | [3.0 Navigation](3.0-spec.md#navigation), [Launch](3.0-spec.md#launch) |
| D5 chips | **Replaced** by slips; behaviour kept | [Slip](#slip) |
| D6 stepper + Draw button | **Replaced** by the hat dock; behaviour kept | [Hat dock](#hat-dock) |
| D7 minimum 1, D8 draw from remaining, reset with undo | Kept | [3.0 Draw from remaining](3.0-spec.md#draw-from-remaining) |
| D9 chip states and put back | States kept. **Put back** moves from an anchored menu to a bottom sheet | [Slip](#slip), [Put-back sheet](#put-back) |
| D10 reveal takeover, D11 reduced motion | Kept, restyled and retimed | [Reveal stage](#reveal) |
| D12 delayed delete, D13 inline rename, D14 duplicates, D15 validation | Kept | [3.0 States](3.0-spec.md#states) |
| D16 list-detail at ≥ 840 dp | **Changed** to ≥ 720 dp, plus postures | [Adaptive](#adaptive) |
| D17 sort cycle, D18 tri-state select all | Kept; select all gets a strip | [Gauge](#gauge) |
| D19 About | Kept, restyled | [About](#about) |
| D20 dynamic colour | **Dropped**: always Top Hat | [Colour](#colour) |
| Draw overflow menu holding Edit list | **Replaced** by a pencil button | [Draw](#screen-draw) |
| Large / medium flexible top app bars, extended FAB, segmented list items | **Replaced** by custom headers, the gold New list button and tickets | [Components](#components) |
| `MaterialExpressiveTheme`, `MotionScheme.expressive()` | **Replaced** by custom springs | [Motion](#motion) |
| Copy deck | Kept; additions and changes listed | [Copy](#copy) |

<a id="decisions"></a>
## Decisions

| # | Decision | Date |
|---|---|---|
| SD1 | Direction "Stagecraft": paper slips, the hat as the main control, tickets, register, stage reveal | 2026-11-14 |
| SD2 | Shake to draw: **dropped** for now; could return in a later update | 2026-11-20 |
| SD3 | Draw reaches Edit list through a **pencil button**, not an overflow menu | 2026-11-20 |
| SD4 | The reveal is **capped at about 2 s**: gap between slips `min(180, 530 / (n − 1))` ms | 2026-11-20 |
| SD5 | **No dynamic colour**: always Top Hat (reverses 3.0 D20 for this design) | 2026-11-20 |
| SD6 | **Haptics** on every interaction in [Haptics](#haptics) | 2026-11-20 |
| SD7 | Two panes from **720 dp** wide and 480 dp tall | 2026-11-20 |
| SD8 | **Book posture** always splits at the hinge, even below 720 dp | 2026-11-20 |
| SD9 | **Tabletop**: content above the hinge, controls below | 2026-11-20 |
| SD10 | Folding or unfolding keeps the user's place ([Continuity](#continuity)) | 2026-11-20 |
| SD11 | If a name has any letter DM Serif Display lacks, the **whole name** uses the system serif | 2026-11-20 |
| SD12 | Foldable coverage is for this design only, not 3.0 | 2026-11-20 |
| SD13 | Don't build the decorative "List · No. 07" and "On stage" labels shown on the canvas (was Q1) | 2026-12-05 |
| SD14 | Don't build the "Backstage" label above "Your lists" in the Lists strip (was Q2) | 2026-12-05 |
| SD15 | **v3 waits for this design.** 3.0's Material look does not ship; NAM-13 (hardening and cutover) comes after S1–S8 (was Q6) | 2026-12-05 |

<a id="look"></a>
## Look

<a id="colour"></a>
### Colour

The Top Hat palette from 3.0 with new jobs. Fixed on every device (SD5). Light and dark follow the system.

| Token | Light | Dark | Job | Nearest 3.0 role |
|---|---|---|---|---|
| `bg` | `#F3EFFA` | `#131318` | Page, with the dot grain | surfaceContainer / surface |
| `bg2` | `#FCF8FF` | `#1F1F25` | Icon buttons, stamp fill, sheets | surface / surfaceContainer |
| `card` | `#FFFFFF` | `#1F1F25` | Tickets, register sheet | surfaceContainerLowest |
| `paper` | `#FFFFFF` | `#E2DFFF` | In slips, reveal slips | — |
| `slipInk` | `#1B1B21` | `#0B006B` | Text on `paper` | — |
| `ink` | `#1B1B21` | `#E4E1E9` | Body text | onSurface |
| `ink2` | `#47464F` | `#C8C5D0` | Secondary text, mono labels, placeholders | onSurfaceVariant |
| `line` | `#787680` | `#928F99` | Out slip edge, empty ring, field underline | outline |
| `hair` | `#C8C5D0` | `#47464F` | Dividers, ticket perforation | outlineVariant |
| `head` | `#1F1A86` | `#E2DFFF` | Titles, ink buttons, snackbar | — |
| `accent` | `#4D4BB3` | `#C3C0FF` | Checked box, focus | primary |
| `lilac` | `#E2DFFF` | `#35319A` | Sort pill, tonal box, count badge | primaryContainer |
| `gold` | `#F5BE48` | `#F5BE48` | The hat, In tick, gold buttons | tertiary (dark) |
| `onGold` | `#261900` | `#261900` | Text and glyphs on gold | onTertiaryContainer |
| `brass` | `#7A5900` | `#7A5900` | Button edge, stamp (light), "No. n" | tertiary (light) |
| `dock` | `#1F1A86` | `#35319A` | Hat dock, add bar | — |
| `dockOn` | `#E2DFFF` | `#E2DFFF` | Text on the dock | — |
| `dockKnob` | `#35319A` | `#4D4BB3` | − and + knobs | — |
| `reset` | `#E2DFFF` | `#E2DFFF` | Reset hat disc | — |
| `drawnBg` / `drawnFg` | `#E4E1E9` / `#47464F` | `#2A292F` / `#C8C5D0` | Drawn slips | surfaceContainerHigh / onSurfaceVariant |
| `stamp` | `#7A5900` | `#F5BE48` | DRAWN stamp | — |
| `stage` | `#1F1A86` | `#0B006B` | Reveal backdrop | — |
| `floor` | `#0B006B` | `#06003D` | Tabletop reveal, below the hinge | — |
| `velvet` | `#35319A` / `#2A2690` / `#403CAA` | `#2A2690` / `#1F1A86` / `#35319A` | Curtain stripes, pelmet | — |
| `pane` | `#1F1A86` | `#0E0E13` | Lists strip in two-pane layouts | — |
| `error` | `#BA1A1A` | `#FFB4AB` | Field errors | error |

- **Dot grain:** 1 dp dots every 16 dp on `bg`, in `rgba(77,75,179,.13)` light and `rgba(195,192,255,.07)` dark.
- **Stub colours** cycle by position: indigo `#4D4BB3`/white, gold `#F5BE48`/`#261900`, lilac, ink `#1F1A86`/`#FFDEA3` (dark: lilac → `#35319A`/`#E2DFFF`, ink → `#E2DFFF`/`#1F1A86`).

<a id="type"></a>
### Type

| Face | Use | Sizes on the canvas (sp) |
|---|---|---|
| **DM Serif Display** | Names everywhere, titles, counter numeral | Lists title 58; Draw title 42 (unfolded 56, large 60, outer 36, book 32, landscape 28); slips 21 (unfolded/large 25); tickets 26 (strip 22); register 23; reveal 64 / 40 / 28 by count (large 84 / 52) |
| **Bricolage Grotesque** (weights 400–700) | Interface text, buttons | Body 15–17; buttons 17 bold; labels 16 |
| **DM Mono** (400, 500), capitals, 0.12 em tracking | Counts, labels, the stamp | 10–12 |

- Text scales to 200%: slips and tickets wrap (slips up to 2 lines, as 3.0); nothing truncates names except register rows, which ellipsize and open the full name on tap.
- **Name fallback (SD11):** before drawing a name, check it against DM Serif Display's glyphs (`Paint.hasGlyph` with that typeface, cached per name). If any is missing, draw the whole name in `FontFamily.Serif`. Never mix fonts within one name.
- Font files and cost: [Fonts](#fonts).

<a id="shape"></a>
### Shape and material

| Element | Shape |
|---|---|
| Slip | 5 dp corners; In has a 12 dp folded corner (top end) |
| Ticket | 18 dp corners (16 in the strip and landscape); two **cut-out** notches, radius 9 dp (8 small), centred on the perforation at the stub's edge; perforation 2 dp dashed `hair`, 12 dp clear of the notches |
| Hat dock | 30 dp corners; side panel 28 dp. Hat disc 100 dp with a 6 dp `dock` ring, sitting 46 dp above the dock |
| Buttons | Full pills, 56–60 dp tall, with a 4 dp hard bottom edge (`brass` for gold, 35% black for ink) that presses down 3 dp |
| Register sheet, sheets | 22–28 dp corners |
| Snackbar, menus | 16 dp corners |

- **Ticket notches are real cut-outs** (a custom `Shape` built from a path). The shadow follows the shape on Android 11+; Android 8–10 cannot shadow concave outlines, so tickets there have no shadow. Accepted.

<a id="components"></a>
## Components

<a id="slip"></a>
### Slip (replaces the chip, D5/D9)

| State | Visual | Icon | Text |
|---|---|---|---|
| **In** (selected, not drawn) | `paper` fill, soft shadow, folded corner, tilt | Gold tick disc | normal |
| **Out** (not selected, not drawn) | No fill, 1.5 dp dashed `line` edge, flat (no tilt) | Empty dashed ring (keeps the width when toggled) | `ink2` |
| **Drawn** (either selection) | `drawnBg` fill | Punched hole, plus a **DRAWN** stamp at the top end | ~~strikethrough~~ |

- **Tilt** is per name, stable across sorts: from `[−2, 1.5, −1, 2, −1.5, 1, −0.5, 2.5, −2.5, 0.5, 1.8, −1.2]°` by name id. Out slips are flat.
- Minimum 46 dp tall (48 dp touch target), wraps to 2 lines.
- **Semantics are 3.0's**, unchanged: toggleable, state descriptions "in the hat" / "out of the hat" / "drawn", custom action **Put back in the hat** on drawn slips. The stamp is decorative (hidden from TalkBack). Drawn is never colour alone: hole + strike + stamp + state description.

<a id="gauge"></a>
### Gauge (select all, D18)

3.0's tri-state checkbox labelled by the counter, plus a strip.

- **Box:** 28 dp, 9 dp corners. All = `accent` fill + tick; Some = `lilac` fill + 2 dp `accent` border + dash; None = 2 dp `ink2` border; Disabled = 2 dp `hair` border.
- **Label:** the in-the-hat count as a DM Serif numeral, then "of 24 in the hat", then "· 4 drawn" in mono (copy unchanged from 3.0).
- **Strip:** 8 dp tall, 3 dp gaps, segment widths proportional to in the hat (`gold`), out (hatched `line`) and drawn (`head`). It re-flows with a spring. Hidden from TalkBack: it repeats the label.

<a id="hat-dock"></a>
### Hat dock (replaces the stepper and Draw button, D6)

| State | Disc | Label | Around it |
|---|---|---|---|
| **Ready** (in the hat ≥ 1) | `gold`, hat glyph, `min(n, 5)` slips peeking out at 15° steps | "Draw n" | − and + knobs (52 dp) |
| **Nothing in the hat** | `dock` fill with a `line` ring, grey hat; disabled | "Draw" | Help: "Tap names to put them in the hat". No knobs. The dock grows from 96 to 128 dp |
| **Everyone drawn** | `reset`, reset glyph | "Reset" (does the reset, with undo) | Help: "Everyone's been drawn". No knobs. 128 dp |

- **n** follows 3.0: starts at 1, clamped to 1..in the hat, kept per list; − disabled at 1, + at the maximum; the value is announced politely.
- **Layouts:**
  - **Bottom** (portrait, unfolded, large): floating, 16 dp margins, max width 440 dp, 20 dp above the navigation-bar inset.
  - **Side panel** (phone landscape): 188 dp wide on the trailing edge; hat on top, knobs below, help text under it.
  - **Table** (tabletop): the whole half below the hinge; "How many" [−] n [+] at the start, a 150 dp hat in the middle, the in-the-hat summary and Reset at the end.

<a id="ticket"></a>
### Ticket (list card)

- Whole ticket opens Draw; a 48 dp ⋮ button sits before the stub ("Options for Year 5 Maple"): **Edit list**, **Delete list** (not red: undo makes it safe).
- **Main part:** list name (DM Serif) and a mono meta line: "Fresh hat" (nothing drawn), "4 drawn · 20 left", or "Everyone drawn".
- **Stub:** the name count as a numeral over "names", in the cycling stub colour.
- **Selected** (two panes only): gold stub, a 3 dp inset gold ring, nudged 10–14 dp toward the detail pane and rotated −1°.

<a id="buttons"></a>
### Buttons, snackbar, menus

- **Gold** (`gold` / `onGold`, `brass` edge): New list, Add names, Put back in the hat, Draw n more.
- **Ink** (`head` / `bg2`): Done on Edit list.
- **Ghost** (2 dp outline in the text colour): Cancel; Done on the stage.
- **Snackbar:** a `head` ticket with `bg2` text and a gold mono **Undo** pill. Same messages and durations as 3.0.
- **Menus:** `bg2`, 16 dp corners, 48 dp items with icons.

<a id="put-back"></a>
### Put-back sheet

Tapping a drawn slip opens a bottom card: "Drawn earlier", the name (struck), **Cancel** and **Put back in the hat**. Putting back clears drawn and selects the name (3.0 D9). The custom TalkBack action stays.

<a id="register"></a>
### Register (Edit list names)

- A `card` sheet with 56 dp rows, a 2-digit mono number in a 52 dp margin and a brass margin rule.
- Tap a name to rename inline (✓ / ✕, as 3.0 D13). × deletes: an ink strike (250 ms), the row folds (300 ms), then "Ada deleted" with Undo (3.0 delayed delete).
- **List name field:** DM Serif 40 sp (32 in landscape) on a dashed `line` underline; solid `accent` when focused; `error` with "Enter a list name" on a blank commit. Placeholder in `ink2`.
- **Add bar:** a 68 dp `dock` pill docked above the keyboard; placeholder "e.g. Ada"; a 52 dp gold Add button. The label above it reads "Add a name", or "Name the list first" while disabled (55% opacity). A blank add shows a 3 dp `#FFB4AB` ring, "Enter a name" and a short shake. New rows slide in with a gold highlight; the count badge bumps.

<a id="reveal"></a>
### Reveal stage (D10)

Order is 3.0's: compute, persist, then animate; the animation never changes the outcome.

- **Set:** `stage` backdrop; a pelmet (30–34 dp `velvet` band, 3 dp gold edge, scalloped hem); striped velvet curtains that open to 6–12% at each side; a warm spotlight cone; a pool of light under the hat.
- **Slips:** `paper` cards, "No. n" (draw order) in brass mono over the name in DM Serif, tilted, with the folded corner.
- **Sparks:** 12 four-point stars burst from the hat mouth.
- **Buttons:** **Done** (ghost) and **Draw n more** (gold); "Everyone's been drawn" replaces Draw more when the hat is empty.
- **Layouts:** phone (title top, slips in a column or 2-column grid, hat low in the middle, buttons in a row); landscape (hat at the start, 2-column grid, buttons stacked at the end); large (covers both panes, up to 3 columns); tabletop (stage above the hinge, buttons below with "14 left in the hat").
- TalkBack, back, Escape and saved state: as 3.0.

<a id="about"></a>
### About sheet

A sheet with a handle, the app icon, "Names in a Hat", "Version x.y.z", a dashed rule, "Made by Northtrack Studio", "Previously published by Lobster Doodle" and the Privacy policy link (48 dp). Content as 3.0 D19.

<a id="screens"></a>
## Screens

Behaviour is 3.0's unless stated. Artboard names are in [Artboards](#artboards).

<a id="screen-lists"></a>
### Lists

- **Portrait:** small brand row (hat mark, "Names in a Hat", About button); "Your lists" in DM Serif 58 with "5 lists · 114 names"; tickets newest first, dealt in; a gold **New list** button bottom centre over a fade.
- **Empty:** a large hat with slips floating out of it, "No lists yet", the 3.0 body text, and a dotted arrow to New list.
- **Landscape:** title, summary, New list and About in a 236 dp start column; tickets in two columns.

<a id="screen-edit-list"></a>
### Edit list

- **Portrait:** back, "New list" / "Edit list" (mono), **Done** (ink; disabled until the list exists); the list name field; "The register" with the count badge; the register sheet; the add bar.
- **Landscape:** name field and add bar in a 320 dp start column, the register at the end.
- Creation flow, focus and back rules: 3.0.

<a id="screen-draw"></a>
### Draw

- **Portrait:** back; sort pill ("A–Z"), Reset (enabled once anything is drawn) and the **pencil** (Edit list, SD3); the list name; the gauge; slips in a wrapping flow (14 dp rows, 10 dp gaps); the hat dock over a fade.
- **Empty list:** a hat, "This hat is empty", the 3.0 body and a gold **Add names** button. No gauge, no dock.
- **Landscape:** the title moves into the top bar; the gauge sits in a 250 dp start column; slips in the middle; the dock becomes the side panel.
- Sorting re-deals the slips (a short staggered entrance). When the reveal closes, newly drawn slips get their stamp.

<a id="adaptive"></a>
## Adaptive layouts (SD7–SD10)

| Window | Layout |
|---|---|
| Height < 480 dp | Phone landscape, whatever the width |
| Width < 720 dp | One pane (portrait specs; 600–719 dp keeps content centred, max 840 dp) |
| **Width ≥ 720 dp and height ≥ 480 dp** | **Two panes:** Lists strip (320 dp below 840 dp wide, 360 dp, 400 dp from 1600 dp) + detail |
| **Book posture** (vertical hinge, half open) | Two panes **split exactly at the hinge**, at any width |
| **Tabletop** (horizontal hinge, half open) on Draw | Title, gauge and slips above the hinge; the dock as a **table** below |
| Tabletop on the reveal | Stage above the hinge; buttons and "n left in the hat" below |

- **No text or tap targets inside the hinge area** (the folding feature's bounds).
- **Lists strip** (two panes): `pane` background, white tickets, "Your lists" in white, gold New list at the bottom; the selected ticket is highlighted ([Ticket](#ticket)); its own empty state.
- **Nothing open:** the detail shows the floating-slips hat and "Pick a list to draw from" with a line of body text ([Copy](#copy)).
- **Implementation notes:**
  - 720 dp is not a standard window-size-class breakpoint (they jump 600 → 840), so `Layout.kt` measures the window width, and the two-pane scene needs its own directive.
  - Posture and hinge position come from the adaptive library's window posture.

<a id="continuity"></a>
### Continuity (SD10)

Folding or unfolding keeps: the open list, scroll position, the draw count, the sort, an open reveal (same names, **no replay**), a half-typed name or list name, and a pending undo. 3.0 already keeps most of these in saved state or ViewModels; [Tickets](#tickets) S7 tests each one.

<a id="motion"></a>
## Motion

Custom springs replace `MotionScheme.expressive()`. Durations below are targets; springs are tuned to them.

| Where | Motion |
|---|---|
| Slip toggle | Scale 0.86 → 1.07 → 1, tilt settles; spring damping ≈ 0.55, stiffness ≈ 700 (~380 ms) |
| Stamp | After the reveal closes: scale 2.6 → 1, rotate −42° → −16°, 500 ms |
| Put back | Stamp lifts off (200 ms), slip pops back In with the toggle spring |
| Count − / + | A slip peeks up out of the hat (420 ms spring); the hat squashes 1.08 × 0.9 (320 ms) |
| Deal (lists, sort) | From 36 dp below and −5°, 620 ms; stagger 70 ms (tickets) / 18 ms (slips, capped at 420 ms) |
| Strike & fold (delete) | Strike 250 ms, fold 300 ms, snackbar rises |
| Gauge strip | Segments re-flow with a spring |
| Dock state change | Height and disc morph with a spring |
| Sheets | Rise with a slight overshoot |

<a id="reveal-timing"></a>
### Reveal timing (SD4)

| t (ms) | Event |
|---|---|
| 100–800 | Curtains open |
| 400–1000 | Hat shakes, ±7° |
| 450–950 | Spotlight and pool fade in |
| 850 | First slip flies out (620 ms flight with overshoot); sparks burst |
| 850 + i × gap | Slip i, gap = `min(180, 530 / (n − 1))` ms |
| ≤ 2000 | Last slip settled |
| 1700 | Buttons fade in |

<a id="reduced-motion"></a>
### Reduced motion (D11)

When the animator duration scale is 0: curtains start open, no spotlight fade, no shake, fly or sparks; the stage content appears with one 350 ms crossfade (or at once if the platform suppresses it). Haptics still play.

<a id="haptics"></a>
## Haptics (SD6)

Through `View.performHapticFeedback`, so the system haptics setting is respected.

| Moment | Constant | Below its API level |
|---|---|---|
| Slip toggle, put back | `CLOCK_TICK` | — (API 21) |
| Count − / + | `SEGMENT_TICK` (API 34) | `CLOCK_TICK` |
| Draw: shake | 3 × `CLOCK_TICK` | — |
| First slip out | `CONFIRM` (API 30) | `LONG_PRESS` |
| Stamp lands | `VibrationEffect.EFFECT_HEAVY_CLICK` (API 29) | `LONG_PRESS` |
| Delete | `REJECT` (API 30) | none |

Fallbacks need checking on a real device ([Open questions](#open-questions)).

<a id="accessibility"></a>
## Accessibility

3.0's [Accessibility](3.0-spec.md#accessibility) applies in full. In addition:

- The slip, gauge, hat dock and ticket keep 3.0's roles, labels and state descriptions; decoration (stamp, strip, curtains, sparks, grain, notches, hinge band) is hidden from TalkBack.
- Touch targets are ≥ 48 dp, including the knobs, ⋮ and the Undo pill.
- Contrast: [below](#contrast).

<a id="contrast"></a>
## Contrast

WCAG AA: 4.5:1 for text, 3:1 for large text and UI parts. Output of [`bespoke-checks/contrast.py`](bespoke-checks/contrast.py), 2026-12-05: **50 pairings, 0 failures**. Two pairings failed in the first pass and were fixed: the dark Reset disc matched the dock (now `reset`), and the light list-name placeholder was 3.94:1 (now `ink2`).

Not counted, on purpose: disabled controls; decoration; the gauge strip, which repeats the counter (gold on `bg` is about 1.6:1).

| Use | Pair (fg / bg) | Min | Light | Dark |
|---|---|---|---|---|
| Body text | `ink` / `bg` | 4.5 | 15.13 | 14.33 |
| Secondary text, counts, mono labels | `ink2` / `bg` | 4.5 | 8.21 | 10.89 |
| Titles, counter numeral | `head` / `bg` | 4.5 | 11.96 | 14.31 |
| Slip In label | `slipInk` / `paper` | 4.5 | 17.14 | 13.23 |
| Slip Out label | `ink2` / `bg` | 4.5 | 8.21 | 10.89 |
| Slip Out dashed edge, empty ring (UI) | `line` / `bg` | 3.0 | 3.94 | 5.83 |
| Slip Drawn label (struck) | `drawnFg` / `drawnBg` | 4.5 | 7.20 | 8.48 |
| Drawn stamp ring vs drawn slip (UI) | `stamp` / `drawnBg` | 3.0 | 4.99 | 8.47 |
| In tick glyph on gold | `onGold` / `gold` | 4.5 | 10.10 | 10.10 |
| Select-all box: checked fill (UI) | `accent` / `bg` | 3.0 | 6.24 | 10.85 |
| Select-all box: tick on fill | `onAccent` / `accent` | 4.5 | 7.06 | 7.94 |
| Select-all box: dash on tonal fill | `accent` / `lilac` | 3.0 | 5.46 | 5.98 |
| Select-all box: unchecked border (UI) | `ink2` / `bg` | 3.0 | 8.21 | 10.89 |
| Sort pill label | `head` / `lilac` | 4.5 | 10.47 | 7.89 |
| Icon buttons | `head` / `bg2` | 3.0 | 12.91 | 12.67 |
| Dock label and help text | `dockOn` / `dock` | 4.5 | 10.47 | 7.89 |
| Dock knob icons | `dockOn` / `dockKnob` | 3.0 | 7.89 | 5.46 |
| Hat disc vs dock (UI) | `gold` / `dock` | 3.0 | 7.96 | 6.00 |
| Hat glyph on gold disc | `#1F1A86` / `gold` | 3.0 | 7.96 | 7.96 |
| Reset disc vs dock (UI) | `reset` / `dock` | 3.0 | 10.47 | 7.89 |
| Reset glyph on reset disc | `#1F1A86` / `reset` | 3.0 | 10.47 | 10.47 |
| Ticket title | `head` / `card` | 4.5 | 13.55 | 12.67 |
| Ticket meta | `ink2` / `card` | 4.5 | 9.30 | 9.64 |
| Stub: indigo | `#FFFFFF` / `#4D4BB3` | 4.5 | 7.06 | 7.06 |
| Stub: gold | `#261900` / `#F5BE48` | 4.5 | 10.10 | 10.10 |
| Stub: lilac | `head` / `lilac` | 4.5 | 10.47 | 7.89 |
| Stub: ink (light) | `#FFDEA3` / `#1F1A86` | 4.5 | 10.47 | 10.47 |
| Stub: lilac paper (dark) | `#1F1A86` / `#E2DFFF` | 4.5 | 10.47 | 10.47 |
| Gold button label, Undo | `onGold` / `gold` | 4.5 | 10.10 | 10.10 |
| Ink button label (Done), snackbar text | `bg2` / `head` | 4.5 | 12.91 | 12.67 |
| Ghost button label and outline | `head` / `bg` | 4.5 | 11.96 | 14.31 |
| Register numbers | `ink2` / `card` | 4.5 | 9.30 | 9.64 |
| Register names | `ink` / `card` | 4.5 | 17.14 | 12.68 |
| List-name placeholder | `fieldHint` / `bg` | 4.5 | 8.21 | 10.89 |
| Field error text | `error` / `bg` | 4.5 | 5.70 | 10.91 |
| Add bar text | `dockOn` / `dock` | 4.5 | 10.47 | 7.89 |
| Add bar placeholder | `hint` / `dock` | 4.5 | 7.94 | 5.98 |
| Reveal title, none-left line | `#FFDEA3` / `stage` | 4.5 | 10.47 | 13.23 |
| Reveal slip name | `#0B006B` / `paper` | 4.5 | 17.12 | 13.23 |
| Reveal slip "No. 1" | `#7A5900` / `paper` | 4.5 | 6.45 | 4.98 |
| Reveal Done (ghost) on stage | `dockOn` / `stage` | 4.5 | 10.47 | 13.23 |
| Reveal gold button vs stage (UI) | `gold` / `stage` | 3.0 | 7.96 | 10.06 |
| Tabletop reveal "14 left" on floor | `#C3C0FF` / `floor` | 4.5 | 10.03 | 11.44 |
| Lists strip: section label (not built, SD14) | `paneSoft` / `pane` | 4.5 | 7.94 | 11.28 |
| Lists strip: title | `#FFFFFF` / `pane` | 4.5 | 13.55 | 19.25 |
| Lists strip: empty-state body | `#E2DFFF` / `pane` | 4.5 | 10.47 | 14.88 |
| Tabletop table: small labels | `tableSoft` / `table` | 4.5 | 7.94 | 7.89 |
| Tabletop table: count numeral | `#FFDEA3` / `table` | 4.5 | 10.47 | 7.89 |
| About: secondary text | `ink2` / `sheet` | 4.5 | 8.87 | 9.64 |
| About: privacy link | `link` / `sheet` | 4.5 | 6.73 | 9.61 |

`paneSoft`, `table`, `tableSoft`, `hint`, `fieldHint`, `sheet` and `link` are defined in the script.

<a id="fonts"></a>
## Fonts

All OFL, from Google Fonts, **bundled** in `res/font` (classrooms are often offline, so no downloadable fonts). Output of [`bespoke-checks/font_cost.py`](bespoke-checks/font_cost.py), 2026-12-05:

| File | On disk | Deflated | Coverage | Missing name letters |
|---|---|---|---|---|
| BricolageGrotesque[opsz,wdth,wght].ttf | 399 KB | 246 KB | Latin-1 100%, Latin Ext-A 80%, Latin Ext-B 5%, Vietnamese 100%, Greek 1%, Cyrillic 0% | Ţţ |
| DMMono-Medium.ttf | 49 KB | 26 KB | Latin-1 100%, Latin Ext-A 83%, Latin Ext-B 3%, Vietnamese 6%, Greek 1%, Cyrillic 0% | — |
| DMMono-Regular.ttf | 49 KB | 26 KB | Latin-1 100%, Latin Ext-A 83%, Latin Ext-B 3%, Vietnamese 6%, Greek 1%, Cyrillic 0% | — |
| DMSerifDisplay-Regular.ttf | 75 KB | 40 KB | Latin-1 100%, Latin Ext-A 67%, Latin Ext-B 1%, Vietnamese 0%, Greek 0%, Cyrillic 0% | — |

| Bricolage Grotesque option | Deflated |
|---|---|
| As shipped (opsz, wdth, wght) | 246 KB |
| Width pinned (opsz + wght) | 155 KB |
| **Width + optical size pinned (wght only) — bundle this** | **80 KB** |

- **Bundle:** Bricolage (weight axis only, made with the script), DM Serif Display Regular, DM Mono Regular and Medium: **about 172 KB** compressed, against 3.0's 40 KB. Dropping DM Mono Medium saves 26 KB.
- Variable fonts work from API 26 (`FontVariation`), the app's minimum.
- "Missing name letters" checks 89 letters common in European names. Names in Greek, Cyrillic, Vietnamese and other scripts use the system serif (SD11).

<a id="copy"></a>
## Copy

3.0's [copy deck](3.0-spec.md#copy-deck) stands. Changes and additions:

| Key | Text | Plurals | Note |
|---|---|---|---|
| `lists_summary` | %1$d lists · %2$d names | ✓ both | Under "Your lists" |
| `lists_item_fresh` | Fresh hat | | Ticket meta when nothing is drawn. Replaces `lists_item_names` (the count moves to the stub) |
| `lists_item_progress` | %1$d drawn · %2$d left | ✓ | Ticket meta |
| `lists_item_all_drawn` | Everyone drawn | | Ticket meta |
| `lists_stub_names` | names | ✓ (name / names) | Under the stub numeral |
| `draw_edit_a11y` | Edit list | | The pencil button (SD3) |
| `draw_put_back_title` | Drawn earlier | | Put-back sheet |
| `draw_fewer_label`, `draw_more_label` | Fewer, More | | Visible knob labels on the large dock |
| `draw_how_many` | How many | | Tabletop table (also `draw_count_group`) |
| `draw_table_summary` | On the table | | Tabletop table heading |
| `edit_register` | The register | | Edit list section label |
| `edit_no_names` | No names yet | | Empty register |
| `reveal_slip_number` | No. %d | | Draw order on reveal slips |
| `reveal_left` | %d left in the hat | ✓ | Tabletop reveal |
| `large_pick_list_body` | Choose a list on the left and its names come out on stage. | | With `large_pick_list` |
| `large_no_lists_body` | Your lists will appear on the left. Start with New list. | | Two panes, no lists |
| `stamp_drawn` | DRAWN | | Decorative; not announced |

<a id="open-questions"></a>
## Open questions

| # | Question | Recommendation |
|---|---|---|
| Q3 | Haptic fallbacks below API 29/30/34 | The owner checks them on `niah_api26` and `niah_api30` after the foldable work (S7) |
| Q4 | Does 720 dp work on real foldables? | The `Pixel_10_Pro_Fold` AVD unfolds to about **852 × 883 dp** (2076 × 2152 px at 390 dpi; hinge down the middle) and folds to about 443 × 970 dp. It is above 840 dp, so it gets two panes under either rule, and it covers book, tabletop, fold/unfold and the outer screen. The **720–839 dp band** the rule exists for needs a narrower window: in S7, override the density on that AVD (`adb shell wm density <dpi>`, e.g. 456 → about 728 dp wide; `wm density reset` after) to sweep 700, 730 and 800 dp |
| Q5 | Play's foldable screenshot rules | Before store art (NAM-13), check in Play Console (Store presence → Main store listing → Graphics): (1) is there a foldable screenshot section for this app; (2) does the April 2027 rule apply to all apps or only games (Google's posts mention both); (3) how many are required (the blog says 3, plus 2 phone); (4) which sizes are accepted (the requirements page lists 1:1 unfolded, 4:3 unfolded, 4:3 folded) and the pixel limits |

<a id="handoffs"></a>
## Hand-offs ⇢

Code this spec asks for but does not change:

- ⇢ `navigation/Layout.kt`: two panes at ≥ 720 dp × 480 dp, book posture split at the hinge, tabletop detection; a custom pane directive for the list-detail scene.
- ⇢ Drop the `material3 1.5.0-rc01` pin (`gradle/libs.versions.toml`) once nothing uses Expressive-only APIs; return to the BOM's stable material3.
- ⇢ Remove `MaterialExpressiveTheme` / `MotionScheme.expressive()` and dynamic colour from `ui/theme`.
- ⇢ Add the fonts to `res/font` (Bricolage instanced with `font_cost.py`).
- ⇢ A name-font fallback helper (SD11) and a haptics helper (SD6).
- ⇢ Screenshot tests (Roborazzi on the existing Robolectric setup).

<a id="tickets"></a>
## Tickets

Reuse as they are: `:shared` (domain, Room, DataStore), all six screen ViewModels and their tests, navigation keys and back stack, delayed delete, launch routing. The UI layer (about 2,900 lines today) is rebuilt. Sizes are relative to 3.0's screen tickets (NAM-8, 9, 10, 12: 1,200–2,700 changed lines each).

| # | Linear | Ticket | Replaces | Size | Needs |
|---|---|---|---|---|---|
| S1 | NAM-15 | **Theme and kit:** tokens, fonts, type, name fallback, haptics helper, gold/ink/ghost buttons, ticket snackbar, menus | `ui/theme/*` | M | — |
| S2 | NAM-16 | **Lists:** ticket shape and card, header, New list, deal-in, options menu, About sheet, empty state, landscape | `ListsScreen`, `AboutSheet` | M | S1 |
| S3 | NAM-17 | **Edit list:** register, list name field, add bar, row animations, states, landscape | `EditListScreen`, `EditNamesSection` | M | S1 |
| S4 | NAM-20 | **Draw:** slips, gauge and strip, top bar with pencil, sort re-deal, put-back sheet, stamps after reveal, empty states, landscape | `DrawComponents`, `DrawScreen` | L | S1, S5 |
| S5 | NAM-18 | **Hat dock:** three states, bottom / side / table layouts, count peek, morphs, haptics | Stepper + Draw button | M–L | S1 |
| S6 | NAM-19 | **Reveal stage:** set, curtains, spotlight, sparks, fly-out, timing (SD4), four layouts, reduced motion | `Reveal.kt` | L | S1 |
| S7 | NAM-21 | **Adaptive:** 720 dp two panes, Lists strip, book and tabletop, continuity tests on the `Pixel_10_Pro_Fold` AVD plus the density sweep (Q4) | `Layout.kt`, list-detail setup | L | S2–S6 |
| S8 | NAM-22 | **Screenshot tests and Play foldable screenshots** | — | M | S2–S7 |

Riskiest: S6 (choreography across four layouts), S7 (postures and fold/unfold continuity are new ground; the `Pixel_10_Pro_Fold` AVD covers them, and the 720–839 dp band needs the density sweep) and visual drift across screens, layouts and themes (S8).

<a id="screenshots"></a>
## Play screenshots

| Play slot | Artboard |
|---|---|
| Foldable 1:1 unfolded | Unfolded, square |
| Foldable 4:3 unfolded | Unfolded, portrait |
| Foldable folded | Folded, outer screen |

<a id="artboards"></a>
## Artboards

All on the canvas, light and dark (each has a theme switch; most have a state switch).

| Row | Artboards |
|---|---|
| Direction | Stagecraft — direction & kit |
| Phone (clickable) | Lists, Draw (prototype), Reveal, Edit list |
| Large & motion | Large — backstage + stage; Motion kit |
| Dark | Lists, Draw, Reveal, Edit list in dark |
| Foldables | Unfolded square; unfolded portrait; folded outer screen; book; tabletop Draw; tabletop Reveal; the agreed rules note |
| Pane components | DrawPane, ListsPane, EditPane, RevealWide (the foldable, landscape and large boards are built from these) |
| States 3.0 covers | Draw states; Edit list states; Lists options & undo; About |
| Phone landscape | Lists, Draw, Edit list, Reveal |
| Large & unfolded states | Edit list in the detail pane; none open / no lists; Reveal over both panes; unfolded Edit list |

<a id="links"></a>
## Links

- Design canvas: https://claude.ai/artifact/FvUfd2xXhpxpe1G9q286zx (private until shared from its Share menu). It still shows the labels SD13 and SD14 drop.
- 3.0 spec: [3.0-spec.md](3.0-spec.md)
- Checks: [`bespoke-checks/`](bespoke-checks/)
- Linear: NAM-14 (this spec); NAM-15 to NAM-22 (S1–S8); NAM-13 (hardening and cutover) waits for them
