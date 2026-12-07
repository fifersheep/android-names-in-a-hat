"""WCAG 2.x contrast for every colour pairing in the bespoke ("Stagecraft") design.

Run: python3 docs/design/bespoke-checks/contrast.py
Prints the Markdown table that bespoke-spec.md#contrast quotes, then the failure count.

Rows: (use, fg, bg, min). min 4.5 = text, 3.0 = large text and UI parts.
A colour is a role name (looked up in LIGHT / DARK) or a literal #RRGGBB used in both themes.
Not listed, on purpose: disabled controls; decoration (curtains, dot grain, hinge band,
register margin rule); the in/out/drawn strip, which repeats the counter's text.
"""

LIGHT = dict(
    bg='#F3EFFA', bg2='#FCF8FF', card='#FFFFFF', paper='#FFFFFF', slipInk='#1B1B21', ink='#1B1B21',
    ink2='#47464F', line='#787680', head='#1F1A86', accent='#4D4BB3', onAccent='#FFFFFF', lilac='#E2DFFF',
    gold='#F5BE48', onGold='#261900', dock='#1F1A86', dockOn='#E2DFFF', dockKnob='#35319A',
    drawnBg='#E4E1E9', drawnFg='#47464F', stamp='#7A5900', error='#BA1A1A', hint='#C3C0FF',
    stage='#1F1A86', floor='#0B006B', pane='#1F1A86', paneSoft='#C3C0FF', table='#1F1A86',
    tableSoft='#C3C0FF', reset='#E2DFFF', link='#4D4BB3', sheet='#FCF8FF', fieldHint='#47464F',
)
DARK = dict(
    bg='#131318', bg2='#1F1F25', card='#1F1F25', paper='#E2DFFF', slipInk='#0B006B', ink='#E4E1E9',
    ink2='#C8C5D0', line='#928F99', head='#E2DFFF', accent='#C3C0FF', onAccent='#1F1A86', lilac='#35319A',
    gold='#F5BE48', onGold='#261900', dock='#35319A', dockOn='#E2DFFF', dockKnob='#4D4BB3',
    drawnBg='#2A292F', drawnFg='#C8C5D0', stamp='#F5BE48', error='#FFB4AB', hint='#C3C0FF',
    stage='#0B006B', floor='#06003D', pane='#0E0E13', paneSoft='#C3C0FF', table='#35319A',
    tableSoft='#E2DFFF', reset='#E2DFFF', link='#C3C0FF', sheet='#1F1F25', fieldHint='#C8C5D0',
)

ROWS = [
    ('Body text', 'ink', 'bg', 4.5),
    ('Secondary text, counts, mono labels', 'ink2', 'bg', 4.5),
    ('Titles, counter numeral', 'head', 'bg', 4.5),
    ('Slip In label', 'slipInk', 'paper', 4.5),
    ('Slip Out label', 'ink2', 'bg', 4.5),
    ('Slip Out dashed edge, empty ring (UI)', 'line', 'bg', 3.0),
    ('Slip Drawn label (struck)', 'drawnFg', 'drawnBg', 4.5),
    ('Drawn stamp ring vs drawn slip (UI)', 'stamp', 'drawnBg', 3.0),
    ('In tick glyph on gold', 'onGold', 'gold', 4.5),
    ('Select-all box: checked fill (UI)', 'accent', 'bg', 3.0),
    ('Select-all box: tick on fill', 'onAccent', 'accent', 4.5),
    ('Select-all box: dash on tonal fill', 'accent', 'lilac', 3.0),
    ('Select-all box: unchecked border (UI)', 'ink2', 'bg', 3.0),
    ('Sort pill label', 'head', 'lilac', 4.5),
    ('Icon buttons', 'head', 'bg2', 3.0),
    ('Dock label and help text', 'dockOn', 'dock', 4.5),
    ('Dock knob icons', 'dockOn', 'dockKnob', 3.0),
    ('Hat disc vs dock (UI)', 'gold', 'dock', 3.0),
    ('Hat glyph on gold disc', '#1F1A86', 'gold', 3.0),
    ('Reset disc vs dock (UI)', 'reset', 'dock', 3.0),
    ('Reset glyph on reset disc', '#1F1A86', 'reset', 3.0),
    ('Ticket title', 'head', 'card', 4.5),
    ('Ticket meta', 'ink2', 'card', 4.5),
    ('Stub: indigo', '#FFFFFF', '#4D4BB3', 4.5),
    ('Stub: gold', '#261900', '#F5BE48', 4.5),
    ('Stub: lilac', 'head', 'lilac', 4.5),
    ('Stub: ink (light)', '#FFDEA3', '#1F1A86', 4.5),
    ('Stub: lilac paper (dark)', '#1F1A86', '#E2DFFF', 4.5),
    ('Gold button label, Undo', 'onGold', 'gold', 4.5),
    ('Ink button label (Done), snackbar text', 'bg2', 'head', 4.5),
    ('Ghost button label and outline', 'head', 'bg', 4.5),
    ('Register numbers', 'ink2', 'card', 4.5),
    ('Register names', 'ink', 'card', 4.5),
    ('List-name placeholder', 'fieldHint', 'bg', 4.5),
    ('Field error text', 'error', 'bg', 4.5),
    ('Add bar text', 'dockOn', 'dock', 4.5),
    ('Add bar placeholder', 'hint', 'dock', 4.5),
    ('Reveal title, none-left line', '#FFDEA3', 'stage', 4.5),
    ('Reveal slip name', '#0B006B', 'paper', 4.5),
    ('Reveal slip "No. 1"', '#7A5900', 'paper', 4.5),
    ('Reveal Done (ghost) on stage', 'dockOn', 'stage', 4.5),
    ('Reveal gold button vs stage (UI)', 'gold', 'stage', 3.0),
    ('Tabletop reveal "14 left" on floor', '#C3C0FF', 'floor', 4.5),
    ('Lists strip: section label', 'paneSoft', 'pane', 4.5),
    ('Lists strip: title', '#FFFFFF', 'pane', 4.5),
    ('Lists strip: empty-state body', '#E2DFFF', 'pane', 4.5),
    ('Tabletop table: small labels', 'tableSoft', 'table', 4.5),
    ('Tabletop table: count numeral', '#FFDEA3', 'table', 4.5),
    ('About: secondary text', 'ink2', 'sheet', 4.5),
    ('About: privacy link', 'link', 'sheet', 4.5),
]


def luminance(hex_colour):
    h = hex_colour.lstrip('#')
    channels = [int(h[i:i + 2], 16) / 255 for i in (0, 2, 4)]
    lin = [c / 12.92 if c <= 0.03928 else ((c + 0.055) / 1.055) ** 2.4 for c in channels]
    return 0.2126 * lin[0] + 0.7152 * lin[1] + 0.0722 * lin[2]


def ratio(a, b):
    hi, lo = sorted((luminance(a), luminance(b)), reverse=True)
    return (hi + 0.05) / (lo + 0.05)


def colour(scheme, value):
    return value if value.startswith('#') else scheme[value]


def main():
    failures = 0
    print('| Use | Pair (fg / bg) | Min | Light | Dark |')
    print('|---|---|---|---|---|')
    for use, fg, bg, minimum in ROWS:
        cells = []
        for scheme in (LIGHT, DARK):
            r = ratio(colour(scheme, fg), colour(scheme, bg))
            if r < minimum:
                failures += 1
            cells.append(f'{r:.2f}' + ('' if r >= minimum else ' **FAIL**'))
        print(f'| {use} | `{fg}` / `{bg}` | {minimum} | {cells[0]} | {cells[1]} |')
    print(f'\n{len(ROWS)} pairings, {failures} failures')
    return failures


if __name__ == '__main__':
    raise SystemExit(1 if main() else 0)
