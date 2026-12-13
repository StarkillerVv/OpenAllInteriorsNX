# OAINX on ScriptHookV-NX

The ScriptHookV-NX (C++) port of Open All Interiors NX — a single
`oainx.nro` plugin, no `.nsc` layer. Built slice by slice, each slice
transliterated 1:1 from the SanScript source in `../source/`.

**Slice 1 (current):** the story-interior engine — all 39 InteriorsV
handlers from `interiors.sc` (same native calls, order, coords, IPLs,
door hashes and entity sets; fire-once per approach; mission guards),
boot with `ON_ENTER_MP()` and the version feed ticker.

Not yet ported: DLC interiors, blips, teleports, the door lock system
and the menu — those are the `.nsc` build's for now.

Build: `./build.sh` (devkitPro + the ScriptHookV-NX SDK, same flags
as LSPDNX-on-SHVNX). Output: `build/oainx.nro` (45,056 B,
SHA256 d5a18c1170a5ae2d8d6b0c5811a94b9f7b6dc96ed3c66186fb03fd068851204b).
Compiled clean, **not hardware-tested yet**.
