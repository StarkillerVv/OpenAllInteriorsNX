#!/usr/bin/env python3
"""Add a `friendly` display name to every entry in ipl_database.json.

Source priority:
  1. InteriorsV Docs/ipls.json -> ExtraData.Name (real names: "FIB Lobby",
     "Destroyed Pillbox Hospital", ...), matched by IPL name.
  2. Heuristic cleanup of the entry label (DLC-code prefixes stripped,
     number/word splits, title case).

Run from the project root:  python3 tools/add_friendly_names.py
Idempotent: recomputes `friendly` for every entry.
"""
import json, os, re

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
DB = os.path.join(ROOT, 'ipl_database.json')
IV = '/tmp/ivcheck/InteriorsV-ScriptHookV-main/Docs/ipls.json'

# DLC-code first tokens: stripped, they carry no meaning for the user.
PREFIX = {
    'h4', 'hei', 'v', 'ba', 'apa', 'xm', 'xm3', 'vb', 'vbca', 'dt1', 'gr',
    'vw', 'sc1', 'ch', 'ch1', 'ch2', 'ch3', 'ex', 'cs1', 'cs2', 'cs3',
    'cs4', 'cs5', 'cs6', 'bkr', 'id1', 'id2', 'bh1', 'sf', 'imp', 'xs',
    'ap1', 'po1', 'tr', 'trv1', 'sm', 'sm20', 'kt1', 'lr', 'hw1',
    'rc12b', 'occl', 'des', 'prop', 'ie', 'dlc', 'mp', 'sp', 'lts',
    'mh', 'st', 'pr', 'ct', 'bl', 'lg', 'hr', 'md', 'np', 'ar', 'br',
    'fr', 'sr', 'tb', 'wc', 'x18',
}
ACRONYM = {'ipl': 'IPL', 'fib': 'FIB', 'lsc': 'LSC', 'iaa': 'IAA',
           'lspd': 'LSPD', 'fbi': 'FBI', 'dlc': 'DLC', 'hc': 'HC'}
TYPO = {'pannel': 'panel', 'islandx': 'island', 'islandxdock': 'island dock',
        'road sdint': 'roads int'}
TRAILING = re.compile(r'(_milo_|_milo|__dlc|_dlc)$')


def label_of(e):
    t = e['typeName']
    return t[len('_ungrouped:'):] if t.startswith('_ungrouped:') else t


def heuristic(label):
    """Returns (friendly_name, tag) where tag is the first stripped token
    (DLC code or area number), used to disambiguate duplicate names."""
    s = TRAILING.sub('', label)
    toks = [t for t in s.split('_') if t]
    tag = ''
    while toks and toks[0] in PREFIX:
        tag = toks.pop(0)  # keep the last (= most specific) stripped token
    if toks and toks[0] == 'int':
        toks.pop(0)
    # strip leading area-code numbers: 03_bbrd_dcl -> Bbrd Dcl
    while len(toks) > 1 and re.fullmatch(r'\d+', toks[0]):
        tag = toks.pop(0)
    # drop trailing generic filler when something meaningful remains
    while len(toks) > 1 and toks[-1] in ('int', 'ext', 'placement'):
        toks.pop()
    if not toks:
        toks = [t for t in s.split('_') if t]
    out = []
    for t in toks:
        tl = t.lower()
        if tl in TYPO:
            out.append(TYPO[tl].title())
            continue
        if tl in ACRONYM:
            out.append(ACRONYM[tl])
            continue
        m = re.match(r'^(\d+)([a-z])$', tl)
        if m:
            out.append(m.group(1) + m.group(2).upper())
            continue
        # split letter->digit inside a token: tunnel2 -> tunnel 2
        # (but keep short codes like x18 intact)
        m2 = re.match(r'^([a-z]{2,})(\d+)$', tl)
        if m2:
            out.append(m2.group(1).capitalize())
            out.append(m2.group(2))
            continue
        out.append(tl.capitalize())
    name = ' '.join(out)
    name = re.sub(r'\s+', ' ', name).strip()
    return name.replace('"', ''), tag.upper()


def main():
    db = json.load(open(DB))
    extra = {}
    if os.path.exists(IV):
        iv = json.load(open(IV))
        for e in iv:
            n = (e.get('ExtraData') or {}).get('Name', '')
            if n:
                extra[e['Name']] = n
    n_extra = n_heur = 0
    pending = []  # (entry, fname, tag, is_extra)
    for e in db['interiors']:
        fname, tag, is_extra = None, '', False
        for i in e['ipls']:
            if i['name'] in extra:
                fname = extra[i['name']]
                is_extra = True
                break
        if fname:
            n_extra += 1
        else:
            fname, tag = heuristic(label_of(e))
            n_heur += 1
        pending.append((e, fname.replace('"', ''), tag, is_extra))
    # disambiguate heuristic duplicates with their stripped tag:
    # "Carpark" x3 -> "Carpark (02)", "Carpark (03)", "Carpark (05)".
    # ExtraData duplicates are the same place via several IPLs: keep.
    groups = {}
    for p in pending:
        groups.setdefault(p[1], []).append(p)
    for fname, ps in groups.items():
        if len(ps) > 1 and not any(p[3] for p in ps):
            for p in ps:
                p[0]['friendly'] = f"{fname} ({p[2]})" if p[2] else fname
        else:
            for p in ps:
                p[0]['friendly'] = p[1]
    json.dump(db, open(DB, 'w'), indent=1)
    final = {}
    for e in db['interiors']:
        final.setdefault(e['friendly'], []).append(label_of(e))
    dupes = {k: v for k, v in final.items() if len(v) > 1}
    print(f'friendly names: {n_extra} from InteriorsV, {n_heur} heuristic, '
          f'{len(dupes)} duplicates')
    for k, v in list(dupes.items())[:10]:
        print(f'  DUP "{k}": {v[:3]}')


if __name__ == '__main__':
    main()
