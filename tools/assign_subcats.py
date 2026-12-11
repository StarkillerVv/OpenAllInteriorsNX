#!/usr/bin/env python3
"""Assign subcategory ('sub') to every interior in ipl_database.json.

Scheme approved 2026-10-12: the 5 big categories split by DLC pack;
Cayo Perico splits by island area; the other 7 stay flat (sub = '').
Run: python3 tools/assign_subcats.py   (from the project root)
"""
import json, os
from collections import Counter

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
DB = os.path.join(ROOT, 'ipl_database.json')

PACK = {
    'mpheist': 'Heists', 'mpheist3': 'Heists', 'mpheist4': 'Heists',
    'mpapartment': 'Apartments', 'mpexecutive': 'Offices', 'mpbiker': 'Bikers',
    'mpbattle': 'Arena & Nightlife', 'mpvinewood': 'Casino', 'mptuners': 'Tuners',
    'mpsecurity': 'Agencies', 'mpdrugwars': 'Drug Wars', 'mpgunrunning': 'Gunrunning',
    'mpimportexport': 'Import/Export', 'mplowrider': 'Lowriders',
    'mpsmuggler': "Smuggler's Run",
    'basegame': 'Story', 'patchday1ng': 'Story', 'patchday2ng': 'Story',
    'patchday3ng': 'Story',
}
BIG = ['West LS', 'East LS', 'Downtown', 'Sandy Shores / Blaine County']

# subcategory display order: Story, Heists, rest by size, Other last
SUB_ORDER = ['Story', 'Heists']

def cayo_sub(type_name):
    n = type_name.replace('_ungrouped:', '').lower()
    if 'mansion' in n:
        return 'Compound'
    if 'airstrip' in n:
        return 'Airstrip'
    if 'maindock' in n or (n.startswith('h4_') and 'dock' in n):
        return 'Docks'
    if n.startswith('h4_ne_') or n.startswith('h4_nw_') or \
       n.startswith('h4_se_') or n.startswith('h4_sw_'):
        return 'Island Sectors'
    if 'terrain' in n or 'placement' in n or 'dlc_island' in n or n in (
            'h4_islandx',):
        return 'Island Base'
    return 'Props & Details'

CAYO_ORDER = ['Island Base', 'Island Sectors', 'Compound', 'Airstrip',
              'Docks', 'Props & Details']

def main():
    d = json.load(open(DB))
    db = d['interiors']
    for e in db:
        cat = e['category']
        if cat in BIG:
            dlcs = Counter(i['dlc'] or 'basegame' for i in e['ipls'])
            top, _ = dlcs.most_common(1)[0]
            e['sub'] = PACK.get(top, 'Other')
        elif cat == 'Cayo Perico':
            e['sub'] = cayo_sub(e['typeName'])
        else:
            e['sub'] = ''
    # report
    for cat in BIG + ['Cayo Perico']:
        items = [e for e in db if e['category'] == cat]
        print(f'== {cat} ==')
        for s, c in Counter(e['sub'] for e in items).most_common():
            print(f'   {c:3d}  {s}')
    json.dump(d, open(DB, 'w'), indent=1)
    print('subcategories written to', DB)

if __name__ == '__main__':
    main()
