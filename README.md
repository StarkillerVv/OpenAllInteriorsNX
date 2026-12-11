# Open All Interiors NX (OAI)

> **Disclaimer:** This is a fan-made mod, made for fun and shared
> as-is, with no warranty of any kind. It is **not** affiliated with,
> endorsed by, or connected to Rockstar Games, Take-Two Interactive
> or Nintendo. *Grand Theft Auto* and *GTA* are trademarks of
> Take-Two Interactive. You need a modded Nintendo Switch and your
> own copy of the game — no game files are included in this repo.
> Use it at your own risk: back up your saves before installing any
> mod.

Open All Interiors for the **GTA V Switch port (GTA5NX)**. A SanScript
(`.sc` / `.nsc`) port of the InteriorsV logic: interiors across the map
load, unlock and dress themselves as you play, with an in-game menu for
toggles and customization.

Current version: **v0.1.5**

> **Status: works, but unfinished.** The mod runs and most interiors
> work, but it is not done — expect bugs, rough edges and occasional
> problems. Development is slow, and it is shared as-is. See
> **Known problems** below.

## What it does

- **InteriorsV logic, per frame** — 39 interior handlers with 300 m
  proximity load/unload, IPL swaps, conflict and mission guards, door
  unlocks, entity sets and scenario groups.
- **Doors** — proximity lock system over a 746-model door catalog.
  White marker at a door: sphere = locked, ring = unlocked.
  Right D-pad toggles the lock.
- **Menu (LB + RB + Y)** — mgmenu-style menu: per-interior toggles,
  Clubhouse and Facility styling, MC business options (equipment,
  security, production), and a Blips page. B on the main page closes it.
- **Blips and teleports** — 65 map blips, every one behind a menu
  toggle, plus ground teleport markers.
- **DLC interiors, gated** — DLC packs are detected continuously while
  you play (proximity-based), and their interiors, blips and teleports
  only appear when the pack is actually present: Casino, Arcade,
  Facility, Bunker, Nightclub, Apartments, Executive, Import/Export,
  Lowrider (Benny's), Security (Agency), Biker, Heist, Arena.

## Install

1. Put `oai.nsc` where your other `.nsc` scripts live (it also ships
   pre-injected in a `script_rel.rpf` build).
2. Load `oai` with the MG Menu NSC loader.
3. The script runs the MP transition once at boot (about 10 s), then
   everything is automatic.

## Build from source

Source is in `source/` (`oai.sc` + the `oai/` modules). It compiles
with the GTA5NX-MG-Menu SDK toolchain (sc.exe) against the dev_ng
headers. `oai.nsc` in this repo is the current compiled build.

## Casino status

The Diamond Casino content comes from 2 DLC packs: **mpvinewood**
(The Diamond Casino & Resort) and **mpheist3** (The Diamond Casino
Heist).

What loads on Switch: the casino exterior, the Carpark
(`vw_casino_carpark`), the Penthouse (`vw_casino_penthouse`), and all
mpheist3 interiors — the Heist main floor, Vault, Vault Lobby, Loading
Bay Garage, Arcade and Arcade Basement.

What does not load: only the normal casino main floor
(`vw_casino_main`). That IPL never activates on this port — requested
through OAI and directly with the MG Menu IPL loader, with a valid
trimmed content.xml and after the MP transition, `IS_IPL_ACTIVE` never
turns true, while every other IPL from both packs loads normally.

## Known problems

- **Casino main floor never loads** (`vw_casino_main`) — see Casino
  status above. The full mpvinewood pack also crashes the game; use
  the trimmed content.xml.
- **Benny's blip position is approximate** — placed from map knowledge,
  not from bob74 data, and not yet confirmed on hardware.
- **Apartment teleport markers are untested** — they sit at the
  interior coordinates (no exterior entrance data in bob74).
- **Vangelico's one-time unlock is untested on hardware.**
- **Partial fire-once conversion** — 10 of the 39 InteriorsV location
  handlers use the newer fire-once logic; the rest still run the
  original always-on behaviour.

## Credits

- InteriorsV logic, ported from the PC mod.
- Interior coordinates and IPL sets: bob74_ipl.
- Built on the GTA5NX-MG-Menu SDK by Geekmaxxer.
