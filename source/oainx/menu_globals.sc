// LSPDNX lean menu globals — Phase 2 crash fix.
//
// mg-menu's full core_globals.sch declares ~3,400 statics (500-slot attacker,
// vehicle, bodyguard and spooner arrays, etc.). On the Switch port a script
// carrying that many statics fails to start when loaded at runtime: the
// thread dies within ~1ms and takes mg-menu with it (verified on hardware:
// 74 and 766 statics load fine, 1,461 and 3,372 do not).
//
// This file declares ONLY the globals referenced by core_menu.sch (the draw
// library, whose code is unchanged so the menu looks exactly like mg-menu)
// plus the few extra our own code needs. Types and initial values are copied
// verbatim from mg-menu v1.0's core_globals.sch. ~60 statics total.

// ---- Core menu-shell state (read/written by core_menu.sch every frame) ----
BOOL g_open = FALSE              // menu open or closed
BOOL g_home = TRUE               // TRUE = home screen, FALSE = inside a tab
INT g_tab = 0                  // active tab index when not on home
INT g_item = 0                 // highlighted row on the current page
INT g_scroll = 0               // scroll offset for long pages
INT g_home_item = 0            // remembered home cursor (restored on back-out)
INT g_home_scroll = 0          // remembered home scroll
INT g_page_item[8]             // per-tab cursor memory, one slot per tab
INT g_page_scroll[8]           // per-tab scroll memory
BOOL g_keyboard_active = FALSE // on-screen keyboard open (lookup uses this)
// Input repeat timers: next game-time a held direction may fire again.
INT g_next_up_repeat = 0
INT g_next_down_repeat = 0
INT g_next_left_repeat = 0
INT g_next_right_repeat = 0
FLOAT g_menu_x = 0.180         // menu panel X (user-adjustable in Settings)
FLOAT g_menu_y = 0.000         // menu panel Y
// Accent colour: choice 0-13 are presets, 14 cycles RGB.
INT g_accent_choice = 0
INT g_accent_r = 31
INT g_accent_g = 100
INT g_accent_b = 190
STRING g_menu_version = "v1.0"
STRING g_selected_description = "Select an option." // bottom-panel text
SCALEFORM_INDEX g_instructional_scaleform = NULL    // button prompts scaleform

// ---- Profiling leftovers from mg-menu (unused by us, kept for compat) ----
INT g_prof_t1 = 0
INT g_prof_sound_t0 = 0
INT g_prof_sound_count = 0
INT g_prof_worst_sound = 0

// ---- mg-menu sub-screen flags ----
// core_menu.sch references these; most are never opened by LSPDNX but the
// declarations must exist or the framework code won't compile.
BOOL g_attacker_open = FALSE
BOOL g_attacker_ped_open = FALSE
BOOL g_auto_save = FALSE
INT g_auto_save_interval = 10
BOOL g_bennys_open = FALSE
BOOL g_bodyguard_open = FALSE
BOOL g_chauffeur_open = FALSE
BOOL g_chauffeur_ped_open = FALSE
BOOL g_chauffeur_vehicle_open = FALSE
BOOL g_chauffeur_armed_open = FALSE
BOOL g_guard_ped_open = FALSE
BOOL g_hydro_open = FALSE
BOOL g_interior_open = FALSE
BOOL g_lsc_extras_open = FALSE
BOOL g_lsc_open = FALSE
BOOL g_neon_anim_open = FALSE
INT g_neon_mode = 0
INT g_next_auto_save_time = 0
INT g_nsc_discovered_count = 0
BOOL g_nsc_loader_open = FALSE
BOOL g_outfit_open = FALSE
BOOL g_ped_open = FALSE
BOOL g_persist_open = FALSE
BOOL g_radio_open = FALSE
BOOL g_spawner_open = FALSE
BOOL g_spooner_open = FALSE
BOOL g_support_open = FALSE
BOOL g_timeweather_open = FALSE
BOOL g_tp_locs_open = FALSE
BOOL g_tp_stores_open = FALSE
BOOL g_vehicle_control_open = FALSE
INT g_vehicle_speed_unit = 0
BOOL g_vehicle_speedometer = FALSE
BOOL g_weapon_upgrades_open = FALSE
BOOL g_wheeltyre_open = FALSE
