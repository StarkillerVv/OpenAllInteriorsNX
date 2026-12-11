// OAINX — open-all-interiors for GTA 5 Switch (build 2699).
// Entry script. Menu shell mirrors mg-menu/lspdnx exactly (input capture,
// navigation, sounds, scroll); content is the interior browser.
// Pure natives, no ScriptHook.
// Build: tools/Build-Any.ps1 -Source source/oainx.sc (output oainx.nsc;
// the JOAAT name at header offset 0x58 must stay "oainx" — never rename
// the built file).
//
// Include order matters: later files can call earlier PROCs, never the reverse.
// interiors_data.sc before menu_pages.sc before menu.sc (single-pass sc.exe).
USING "rage_builtins.sch"
USING "commands_pad.sch"
USING "commands_graphics.sch"
USING "commands_hud.sch"
USING "commands_player.sch"
USING "commands_entity.sch"
USING "commands_object.sch"
USING "commands_ped.sch"
USING "commands_weapon.sch"
USING "commands_law.sch"
USING "commands_vehicle.sch"
USING "commands_audio.sch"
USING "commands_clock.sch"
USING "commands_misc.sch"
USING "commands_camera.sch"
USING "commands_streaming.sch"
USING "commands_water.sch"
USING "commands_dlc.sch"
USING "commands_path.sch"
USING "commands_extrametadata.sch"
USING "commands_task.sch"
USING "commands_stats.sch"
USING "commands_cutscene.sch"
USING "commands_interiors.sch"
USING "commands_script.sch"
USING "stats_enums.sch"
USING "oainx/menu_globals.sc"
USING "oainx/mg_vendor.sc"
USING "oainx/globals.sc"
USING "oainx/draw.sc"
USING "oainx/interiors_data.sc"
USING "oainx/menu_pages.sc"
USING "oainx/teleport.sc"
USING "oainx/menu.sc"

// MP changeset: enables MP map content (Cayo Perico, aircraft carrier,
// heist interiors like the MRPD extra). Called by name — sc.exe resolves
// ON_ENTER_MP via commands_dlc.sch (dev_ng hash 0xfa1496e29f396739), exactly
// like the working lspdnx baseline. Do NOT declare this by hash: the old
// 0x0888C3502DBBEEF5 hash crashed the game ~1s after load (oainx_10120931).
// Blocks ~10 seconds at load while the game streams MP map data; that
// freeze is I/O, not a crash.

// ---- Main script loop ----
SCRIPT
    ON_ENTER_MP()
    WHILE TRUE
        // Menu open/close: default RB + Y (Switch labels), changeable in Settings.
        IF OAINX_MENU_COMBO_PRESSED()
            g_open = NOT g_open
            IF g_open
                g_oainx_level = 0
                g_item = 0
                g_scroll = 0
                MENU_PLAY_SOUND("SELECT")
            ELSE
                MENU_PLAY_SOUND("BACK")
            ENDIF
        ENDIF
        IF g_open
            OAINX_MENU_CAPTURE_INPUT()
            OAINX_PROCESS_MENU_INPUT()
            // Accept: run the highlighted row.
            IF IS_DISABLED_CONTROL_JUST_RELEASED(PLAYER_CONTROL, INPUT_FRONTEND_ACCEPT)
                MENU_PLAY_SOUND("SELECT")
                OAINX_APPLY_SELECTED()
            ENDIF
            // Cancel: backs out one level; on home, closes the menu.
            IF IS_DISABLED_CONTROL_JUST_RELEASED(PLAYER_CONTROL, INPUT_FRONTEND_CANCEL)
                MENU_PLAY_SOUND("BACK")
                IF g_oainx_level = 4 AND g_oainx_credits_open
                    g_oainx_credits_open = FALSE
                ELIF g_oainx_level = 4
                    g_oainx_level = 0
                    g_item = 0
                    g_scroll = 0
                ELIF g_oainx_level = 3
                    g_oainx_level = 0
                    g_item = 0
                    g_scroll = 0
                ELIF g_oainx_level = 2
                    // Flat categories (5+) go straight home; big-5
                    // categories return to their subcategory list.
                    IF g_oainx_cat <= 4
                        g_oainx_level = 1
                    ELSE
                        g_oainx_level = 0
                    ENDIF
                    g_item = 0
                    g_scroll = 0
                ELIF g_oainx_level = 1
                    g_oainx_level = 0
                    g_item = 0
                    g_scroll = 0
                ELSE
                    g_open = FALSE
                ENDIF
            ENDIF
            OAINX_UPDATE_SCROLL()
            OAINX_DRAW_MENU()
        ENDIF
        // Finishes far teleports once their load scene is ready.
        OAINX_TP_TICK()
        // RGB accent cycle.
        OAINX_RGB_TICK()
        // Cooperative yield: hands the frame back to the game. Never remove —
        // a script loop without WAIT hangs the game.
        WAIT(0)
    ENDWHILE
ENDSCRIPT
