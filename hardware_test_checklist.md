# oainx_10121100 — evening hardware checklist (2026-10-12)

Build verified before ship: the 9 zip files are byte-identical to source,
and the exact shipped source passes both pre-compile linters (3,002 PROCs,
74 globals, 13,999 symbol uses — zero undefined symbols, zero forward
references for single-pass sc.exe; sc.exe quirk patterns clean). Linters are
not the compiler, but a parse failure is unlikely to come from a bad reference.

Load via mgmenu Custom NSC Loader (5050 stack), 78 statics total.

## 1. Load (do this first — it tells you where a failure lives)
- Healthy: camera/player freeze → rotating loading circle bottom-right →
  brief "entering online" notice → control returns (~10s total). That freeze
  is MP map streaming, not a crash.
- Crash *before* the circle appears = script died at load (bad native/call
  at boot), not the transition.

## 2. Open the menu — RB + Y (Switch labels)
- Banner reads OPEN INTERIORS, subtitle shows "Categories".
- Home page renders: Teleport >>>, 13 categories with counts, Settings >>>,
  ~g~Load All~s~ APPLY, ~r~Unload All~s~ APPLY.

## 3. Browse a big-5 category — West LS (180)
- Subcategory list: Story 72, Heists 47, Apartments 22, Arena & Nightlife 16,
  Other 7.
- Cancel backs out to the subcategory list, then to home.

## 4. Browse a flat category — Paleto Bay (64)
- Rows show friendly names (167 from InteriorsV ExtraData, rest cleaned
  labels, dups tagged).
- Hover any row: bottom info panel shows the real IPL name(s).
- Toggle a row ON, then OFF. Toggle state is live via IS_IPL_ACTIVE.
- Teleport to a known interior door and confirm the space loads.

## 5. Request / Remove (IPLs that don't load in SP freeroam)
- Pick an IPL in the Request section, Request it, verify, then Remove it.

## 6. Cayo Perico (122)
- Toggling the island sequence: first-on enables, last-off (or Unload All)
  tears it down.
- Confirm no stuck island state after Unload All.

## 7. Teleport tab
- MG's 35 locations; pick a far one and confirm the teleport finishes once
  the load scene is ready (OAINX_TP_TICK handles the finish).

## 8. North Yankton (1)
- Single toggle; minimap behavior matches MG's SET_MINIMAP_IN_PROLOGUE wrap.

## 9. Load All / Unload All (home page)
- Sanity check both apply across categories.

## Report back per item
- Pass/fail + one screenshot on failures (placement/clipping). Hardware
  verdict on toggle behavior is the only signal that settles rows whose
  intent isn't fully specified.
