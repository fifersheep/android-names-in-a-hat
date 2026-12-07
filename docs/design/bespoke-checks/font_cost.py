"""Download cost and script coverage of the bespoke ("Stagecraft") fonts.

Needs fontTools (pip install fonttools) and the four OFL font files from google/fonts:
  ofl/dmserifdisplay/DMSerifDisplay-Regular.ttf
  ofl/dmmono/DMMono-Regular.ttf, ofl/dmmono/DMMono-Medium.ttf
  ofl/bricolagegrotesque/BricolageGrotesque[opsz,wdth,wght].ttf
Run: python3 docs/design/bespoke-checks/font_cost.py <dir with those files> <scratch dir>
Prints the tables that bespoke-spec.md#fonts quotes. "Deflated" approximates the cost in the APK/AAB,
which stores .ttf compressed. The scratch dir receives the instanced Bricolage files; the one named
wght_only.ttf is the file to bundle.
"""
import io
import os
import sys
import zipfile

from fontTools.ttLib import TTFont
from fontTools.varLib import instancer

BLOCKS = {
    'Latin-1': (0x00C0, 0x00FF), 'Latin Ext-A': (0x0100, 0x017F), 'Latin Ext-B': (0x0180, 0x024F),
    'Vietnamese': (0x1EA0, 0x1EF9), 'Greek': (0x0391, 0x03C9), 'Cyrillic': (0x0410, 0x044F),
}
# Letters common in European names; a missing one means a name could mix two fonts.
NAME_LETTERS = ('ĄąĆćĘęŁłŃńŚśŹźŻżČčĎďĚěŇňŘřŠšŤťŮůŽžŐőŰűĞğİıŞşĀāĒēĪīŪūŌōĢģĶķĻļŅņŒœĐđ'
                'ȘșȚțŢţÆæØøÅåÞþÐðßĽľĹĺŔŕ')


def deflated(path):
    buf = io.BytesIO()
    with zipfile.ZipFile(buf, 'w', zipfile.ZIP_DEFLATED, compresslevel=9) as z:
        z.write(path, 'f')
        return z.getinfo('f').compress_size


def kb(n):
    return f'{n / 1024:.0f} KB'


def coverage(cmap):
    out = []
    for name, (a, b) in BLOCKS.items():
        letters = [c for c in range(a, b + 1) if chr(c).isalpha()]
        have = sum(1 for c in letters if c in cmap)
        out.append(f'{name} {100 * have // len(letters)}%')
    return ', '.join(out)


def main(src, scratch):
    os.makedirs(scratch, exist_ok=True)
    files = sorted(f for f in os.listdir(src) if f.endswith('.ttf'))
    print('| File | On disk | Deflated | Coverage | Missing name letters |')
    print('|---|---|---|---|---|')
    for f in files:
        p = os.path.join(src, f)
        cmap = TTFont(p).getBestCmap()
        missing = ''.join(c for c in NAME_LETTERS if ord(c) not in cmap) or '—'
        print(f'| {f} | {kb(os.path.getsize(p))} | {kb(deflated(p))} | {coverage(cmap)} | {missing} |')

    vf = os.path.join(src, next(f for f in files if f.startswith('Bricolage')))
    print('\n| Bricolage Grotesque option | Deflated |\n|---|---|')
    for label, name, pins in [
        ('As shipped (opsz, wdth, wght)', None, None),
        ('Width pinned (opsz + wght)', 'opsz_wght.ttf', dict(wdth=100)),
        ('Width + optical size pinned (wght only) — bundle this', 'wght_only.ttf', dict(wdth=100, opsz=14)),
    ]:
        if pins is None:
            print(f'| {label} | {kb(deflated(vf))} |')
            continue
        o = os.path.join(scratch, name)
        instancer.instantiateVariableFont(TTFont(vf), pins).save(o)
        print(f'| {label} | {kb(deflated(o))} |')


if __name__ == '__main__':
    main(sys.argv[1], sys.argv[2])
