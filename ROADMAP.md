# openallinteriorsnx — roadmap

New mod: open-all-interiors for the GTA 5 Switch port (build 2699).
mg-menu interface with the options swapped out for interior browsing.
Every interior is a toggle; IPLs that don't load in SP freeroam get a
request/remove section. Switch memory can't hold everything at once, so
interiors are split into browse categories (see CATEGORIES.md).

## Phase 1 — IPL database (DONE, pending hardware verification)
- [x] `source/oainx/interiors_data.sc` GENERATED from the database
      (`tools/gen_interiors.py`, 930 interiors, 14k lines). This file IS
      the IPL database as SanScript — one ON/OFF/ACTIVE triple per interior.
      Toggle state is read live via IS_IPL_ACTIVE (zero statics, never
      desyncs); no IPL is shared between two interiors (verified), so
      REMOVE_IPL can't break a sibling. All native signatures verified in
      dev_ng 2026-10-12 (REQUEST_IPL/REMOVE_IPL/IS_IPL_ACTIVE,
      GET_INTERIOR_AT_COORDS/REFRESH_INTERIOR).
- [x] Extract all interiors/IPLs from InteriorsV `Docs/ipls.json`
      → `ipl_database.json`: 930 entries grouped by interior TypeName,
      each with IPL name(s), DLC, position, and a draft category.
- [x] Draft category layout → `CATEGORIES.md` (12 categories).
- [x] Resolved no-position entries: 79 `lts_` entries dropped (LOD shells,
      not real interiors); 58 heist-variant IPLs (`hei_*`, no coordinates,
      base interiors missing from the data) kept under
      "Unplaced (no position data)" — toggling them works without coords.
- [x] Cross-checked online_interiors `client/maps`: 28 newer-DLC interiors
      added (casino heist `ch_int_placement_*`, fixer `sf_int_placement_*`,
      tuner shops `tr_tuner_*`, drug wars `xm3_*`, casino `vw_*`
      — `_lod`/fix/prop entries skipped). North Yankton dropped: zero
      matches in either source.
- [ ] Verify IPL names against the Switch build: the enhanced-vs-legacy
      question (e.g. `hei_dt1_19_interior_0_heist_police_dlc_milo_` appears
      exactly once in the data, no `_enhanced` variants exist in the file —
      hardware test on Switch is the real verdict).
- [x] Naming resolved 2026-10-12: the IPL database as SanScript is
      `source/oainx/interiors_data.sc` (renamed from util_interiors per
      StarkillerVv).
- [ ] Add entity sets per interior where needed
      (ACTIVATE_INTERIOR_ENTITY_SET / DEACTIVATE_INTERIOR_ENTITY_SET).

## Phase 2 — Category layout sign-off
- [x] Approved 2026-10-12: 12 categories; the 5 big ones split into
      subcategories by DLC pack (Story/Heists/Apartments/…), Cayo Perico by
      island area. See SUBCATEGORIES.md.

## Phase 3 — mg-menu scaffold (BUILT 2026-10-12, awaiting his compile)
- [x] `source/oainx.sc` entry (same header list as lspdnx.sc; verified
      `commands_extrametadata.sch` spelling + `commands_script.sch` against
      his headers; `_LOAD_MP_DLC_MAPS()` by hash at boot for Cayo/carrier/
      heist interiors — ~10s freeze is I/O, not a crash).
- [x] `source/oainx/menu_globals.sc` (his lean globals, verbatim),
      `globals.sc` (3 statics: level/cat/sub — toggle state is live via
      IS_IPL_ACTIVE, zero statics; 78 total, budget guard is 900/1500).
- [x] `source/oainx/menu.sc` shell (his primitives/input/scroll, renamed;
      RB+Y Switch-labels combo; home = 12 categories + Unload All).
- [x] `source/oainx/menu_pages.sc` GENERATED (`tools/gen_menu.py`):
      48 pages, per-page draw + toggle PROCs, dispatchers, item counts,
      OAINX_UNLOAD_ALL. Cayo toggles wrap island enable/disable
      (SET_ISLAND_ENABLED etc., MG's sequence, dev_ng-verified); North
      Yankton toggle flips SET_MINIMAP_IN_PROLOGUE. Verified: blocks
      balanced, 2,915 unique PROCs/FUNCs, all refs resolve, all globals
      declared, home counts match DB.
- [x] `source/oainx/teleport.sc` (2026-10-12): Teleport tab on home with
      MG's 35 locations verbatim (names + coords from submenus_all.sch),
      same per-location handling — fast teleport, load-scene vehicle
      teleport with pending tick, IPL prep for trailer/hospital/casino/
      bunker, North Yankton via our toggle, Cayo spots via island-enable.
      All teleport natives verified in dev_ng (streaming:78/430/435/440/445,
      entity:881).
- [x] Friendly names + hover info (2026-10-12): rows show friendly names
      (`tools/add_friendly_names.py`: 167 real names from InteriorsV
      ExtraData.Name, 764 heuristic, dupes disambiguated with tags);
      bottom info panel shows the real IPL name(s) on hover (931 rows).
- [ ] His compile + hardware test.

## Phase 4 — Toggle mechanic
- Toggle ON:  REQUEST_IPL each IPL → REFRESH_INTERIOR(GET_INTERIOR_AT_COORDS)
  (+ PIN_INTERIOR_IN_MEMORY for heavy interiors, entity sets where needed).
- Toggle OFF: REMOVE_IPL (+ UNPIN / deactivate entity sets).
- "Unload all" option for memory safety.
- MP-map interiors (MRPD extra, aircraft carrier, Cayo Perico) need the MP
  changeset first — reuse the proven `_LOAD_MP_DLC_MAPS`
  (hash 0x0888C3502DBBEEF5) approach from lspdnx's LOADMP.

## Phase 5 — SP-freeroam IPL request/remove section
- Dedicated menu section listing IPLs that don't load in SP freeroam,
  request/remove on demand.

## Phase 6 — Hardware testing (Switch)
- Per-category memory limits: which interiors can stay loaded together.
- Confirm enhanced IPL names load; drop any that crash or no-op.

## Standing rules (carried over from lspdnx)
- Verify every native's full signature in dev_ng before it ships.
- Never include the standalone script in zips.
- StarkillerVv's working copy is the source of truth.
