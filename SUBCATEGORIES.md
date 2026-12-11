# openallinteriorsnx — subcategory proposal (draft)

Top level stays geographic. Subcategories split by DLC pack (Heists,
Apartments, Bikers…) — that's how players think about this content, and it
distributes the counts well. Leftover single-DLC stragglers fold into Other.

## West LS (164)
Story 72, Heists 47, Apartments 22, Arena & Nightlife 16, Other 7

## East LS (148)
Story 57, Heists 34, Bikers 20, Arena & Nightlife 12, Apartments 7,
Casino 5, Other 13

## Downtown (131)
Story 54, Heists 47, Arena & Nightlife 12, Offices 9, Other 9

## Sandy Shores / Blaine County (126)
Story 57, Heists 19, Apartments 14, Drug Wars 9, Gunrunning 8,
Lowriders 8, Other 11

## Cayo Perico (118)
Island Sectors 40, Island Base 30, Compound (Mansion) 10, Airstrip 7,
Docks 7, Props & Details 24

## Left flat (no subcategories)
Paleto Bay 64, Unplaced 58, South LS 49, Vinewood 42, Vinewood Hills 15,
Aircraft Carrier 8, Special / Other 7, North Yankton 1

## Added 2026-10-12 (from MG-Menu util_world.sch)
- **North Yankton**: new 13th category, single "North Yankton" toggle with
  all 24 prologue IPLs + SET_MINIMAP_IN_PROLOGUE(TRUE/FALSE). IPL names
  taken from MG's PREPARE_NORTH_YANKTON (my InteriorsV data had none).
- **Cayo Perico island state**: MG wraps its Cayo IPL requests with
  SET_ISLAND_ENABLED / SET_ALLOW_STREAM_HEIST_ISLAND_NODES /
  SET_USE_ISLAND_MAP / LOAD_GLOBAL_WATER_FILE / SET_DEEP_OCEAN_SCALER —
  REQUEST_IPL alone doesn't stream the island. All 7 natives verified in
  dev_ng. Cayo toggles now enable the island when the first interior turns
  on and disable it when the last turns off (live IS_IPL_ACTIVE checks, no
  statics); Unload All also disables the island.

Notes:
- "Story" = basegame + patchday NG re-releases (SP interiors).
- Menu becomes 3 levels: Home (12 categories) → Subcategory → interior
  toggles. Fits the existing submenu pattern.
- Largest single page after split: West LS Story (72) — still a lot of
  scrolling, but workable for v1.
