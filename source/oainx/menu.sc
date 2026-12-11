// OAINX menu shell — mirrors the lspdnx/mg-menu shell exactly (input
// capture, 280/70ms navigation repeat, sounds, scroll model, drawing
// primitives). Content is the interior browser: home (12 categories +
// Unload All) -> subcategory list -> interior toggle pages.
// Pages themselves are generated (menu_pages.sc); this file is the shell.

// ---- Menu open combo ----
// GTA V INPUT_* constants use Xbox button naming; on Switch the labels are
// swapped (Xbox Y = top button). INPUT_FRONTEND_X is the Switch-labeled Y.
// g_menu_combo: 0 = LB+Up, 1 = RB+Y (default), 2 = LB+Y.
FUNC BOOL OAINX_MENU_COMBO_PRESSED()
    IF g_menu_combo = 0
        IF IS_CONTROL_PRESSED(FRONTEND_CONTROL, INPUT_FRONTEND_LB) AND IS_CONTROL_JUST_PRESSED(FRONTEND_CONTROL, INPUT_FRONTEND_UP) RETURN TRUE ENDIF
    ELIF g_menu_combo = 1
        IF IS_CONTROL_PRESSED(FRONTEND_CONTROL, INPUT_FRONTEND_RB) AND IS_CONTROL_JUST_PRESSED(FRONTEND_CONTROL, INPUT_FRONTEND_X) RETURN TRUE ENDIF
    ELSE
        IF IS_CONTROL_PRESSED(FRONTEND_CONTROL, INPUT_FRONTEND_LB) AND IS_CONTROL_JUST_PRESSED(FRONTEND_CONTROL, INPUT_FRONTEND_X) RETURN TRUE ENDIF
    ENDIF
    RETURN FALSE
ENDFUNC

// ---- Navigation ----
PROC OAINX_MOVE_MENU_CURSOR(INT direction)
    g_item = g_item + direction
    IF g_item < 0 g_item = OAINX_ACTIVE_ITEM_COUNT() - 1 ENDIF
    IF g_item >= OAINX_ACTIVE_ITEM_COUNT() g_item = 0 ENDIF
ENDPROC

// ---- Settings: accent colour (ported from lspdnx) ----
PROC OAINX_SET_ACCENT_RGB()
    SWITCH g_accent_choice
        CASE 0 g_accent_r = 31 g_accent_g = 100 g_accent_b = 190 BREAK
        CASE 1 g_accent_r = 185 g_accent_g = 35 g_accent_b = 48 BREAK
        CASE 2 g_accent_r = 205 g_accent_g = 145 g_accent_b = 28 BREAK
        CASE 3 g_accent_r = 125 g_accent_g = 62 g_accent_b = 188 BREAK
        CASE 4 g_accent_r = 20 g_accent_g = 150 g_accent_b = 105 BREAK
        CASE 5 g_accent_r = 0 g_accent_g = 170 g_accent_b = 210 BREAK
        CASE 6 g_accent_r = 235 g_accent_g = 110 g_accent_b = 25 BREAK
        CASE 7 g_accent_r = 220 g_accent_g = 55 g_accent_b = 130 BREAK
        CASE 8 g_accent_r = 100 g_accent_g = 116 g_accent_b = 139 BREAK
        CASE 9 g_accent_r = 140 g_accent_g = 200 g_accent_b = 60 BREAK
        CASE 10 g_accent_r = 235 g_accent_g = 235 g_accent_b = 240 BREAK
        CASE 11 g_accent_r = 180 g_accent_g = 85 g_accent_b = 20 BREAK
        CASE 12 g_accent_r = 45 g_accent_g = 48 g_accent_b = 55 BREAK
        CASE 13 g_accent_r = 90 g_accent_g = 160 g_accent_b = 230 BREAK
        CASE 14
            g_accent_rgb_on = TRUE
            g_accent_rgb_phase = 0
            g_accent_rgb_next = 0
        BREAK
    ENDSWITCH
ENDPROC

PROC OAINX_APPLY_ACCENT()
    IF g_accent_choice = 14
        g_accent_rgb_on = TRUE
        g_accent_rgb_phase = 0
        g_accent_rgb_next = 0
    ELSE
        g_accent_rgb_on = FALSE
        OAINX_SET_ACCENT_RGB()
    ENDIF
ENDPROC

// RGB cycle tick — call every frame from the main loop.
PROC OAINX_RGB_TICK()
    IF NOT g_accent_rgb_on EXIT ENDIF
    INT now = GET_GAME_TIMER()
    IF now < g_accent_rgb_next EXIT ENDIF
    g_accent_rgb_next = now + 50
    SWITCH g_accent_rgb_phase
        CASE 0 g_accent_r = 235 g_accent_g = 60 g_accent_b = 60 BREAK
        CASE 1 g_accent_r = 235 g_accent_g = 150 g_accent_b = 60 BREAK
        CASE 2 g_accent_r = 235 g_accent_g = 225 g_accent_b = 60 BREAK
        CASE 3 g_accent_r = 120 g_accent_g = 220 g_accent_b = 60 BREAK
        CASE 4 g_accent_r = 60 g_accent_g = 220 g_accent_b = 120 BREAK
        CASE 5 g_accent_r = 60 g_accent_g = 200 g_accent_b = 235 BREAK
        CASE 6 g_accent_r = 90 g_accent_g = 120 g_accent_b = 235 BREAK
        CASE 7 g_accent_r = 180 g_accent_g = 80 g_accent_b = 235 BREAK
    ENDSWITCH
    g_accent_rgb_phase = g_accent_rgb_phase + 1
    IF g_accent_rgb_phase > 7 g_accent_rgb_phase = 0 ENDIF
ENDPROC

// ---- Settings: selector rows ----
FUNC BOOL OAINX_IS_SELECTOR_ROW()
    IF g_oainx_level != 4 RETURN FALSE ENDIF
    IF g_oainx_credits_open RETURN FALSE ENDIF
    IF g_item >= 0 AND g_item <= 3 RETURN TRUE ENDIF
    RETURN FALSE
ENDFUNC

PROC OAINX_ADJUST_SELECTOR(INT direction)
    IF g_oainx_level != 4 EXIT ENDIF
    SWITCH g_item
        CASE 0
            g_accent_choice = g_accent_choice + direction
            IF g_accent_choice < 0 g_accent_choice = 14 ENDIF
            IF g_accent_choice > 14 g_accent_choice = 0 ENDIF
            OAINX_APPLY_ACCENT()
        BREAK
        CASE 1
            g_menu_x = g_menu_x + (TO_FLOAT(direction) * 0.005)
            IF g_menu_x < 0.100 g_menu_x = 0.100 ENDIF
            IF g_menu_x > 0.850 g_menu_x = 0.850 ENDIF
        BREAK
        CASE 2
            g_menu_y = g_menu_y + (TO_FLOAT(direction) * 0.005)
            IF g_menu_y < -0.080 g_menu_y = -0.080 ENDIF
            IF g_menu_y > 0.120 g_menu_y = 0.120 ENDIF
        BREAK
        CASE 3
            g_menu_combo = g_menu_combo + direction
            IF g_menu_combo < 0 g_menu_combo = 2 ENDIF
            IF g_menu_combo > 2 g_menu_combo = 0 ENDIF
        BREAK
    ENDSWITCH
ENDPROC

// ---- Settings page ----
PROC OAINX_DRAW_ACCENT_ROW(FLOAT y, BOOL selected)
    SWITCH g_accent_choice
        CASE 0 OAINX_ROW(y, "Accent Colour", "< Blue >", selected, 3) BREAK
        CASE 1 OAINX_ROW(y, "Accent Colour", "< Crimson >", selected, 3) BREAK
        CASE 2 OAINX_ROW(y, "Accent Colour", "< Gold >", selected, 3) BREAK
        CASE 3 OAINX_ROW(y, "Accent Colour", "< Purple >", selected, 3) BREAK
        CASE 4 OAINX_ROW(y, "Accent Colour", "< Emerald >", selected, 3) BREAK
        CASE 5 OAINX_ROW(y, "Accent Colour", "< Cyan >", selected, 3) BREAK
        CASE 6 OAINX_ROW(y, "Accent Colour", "< Orange >", selected, 3) BREAK
        CASE 7 OAINX_ROW(y, "Accent Colour", "< Pink >", selected, 3) BREAK
        CASE 8 OAINX_ROW(y, "Accent Colour", "< Slate >", selected, 3) BREAK
        CASE 9 OAINX_ROW(y, "Accent Colour", "< Lime >", selected, 3) BREAK
        CASE 10 OAINX_ROW(y, "Accent Colour", "< White >", selected, 3) BREAK
        CASE 11 OAINX_ROW(y, "Accent Colour", "< Burnt Orange >", selected, 3) BREAK
        CASE 12 OAINX_ROW(y, "Accent Colour", "< Charcoal >", selected, 3) BREAK
        CASE 13 OAINX_ROW(y, "Accent Colour", "< Sky Blue >", selected, 3) BREAK
        CASE 14 OAINX_ROW(y, "Accent Colour", "< RGB >", selected, 3) BREAK
    ENDSWITCH
ENDPROC

PROC OAINX_DRAW_COMBO_ROW(FLOAT y, BOOL selected)
    SWITCH g_menu_combo
        CASE 0 OAINX_ROW(y, "Menu Combo", "< LB + Up >", selected, 3) BREAK
        CASE 1 OAINX_ROW(y, "Menu Combo", "< RB + Y >", selected, 3) BREAK
        CASE 2 OAINX_ROW(y, "Menu Combo", "< LB + Y >", selected, 3) BREAK
    ENDSWITCH
ENDPROC

PROC OAINX_CREDIT_ROW(FLOAT y, STRING text)
    SET_TEXT_FONT(FONT_STANDARD)
    SET_TEXT_SCALE(0.28, 0.28)
    SET_TEXT_COLOUR(255, 255, 255, 255)
    BEGIN_TEXT_COMMAND_DISPLAY_TEXT("STRING")
    ADD_TEXT_COMPONENT_SUBSTRING_PLAYER_NAME(text)
    END_TEXT_COMMAND_DISPLAY_TEXT(g_menu_x - 0.12, y - 0.012 + g_menu_y)
ENDPROC

PROC OAINX_DRAW_CREDITS()
    OAINX_PANEL_FRAME("OPEN INTERIORS", 0.396)
    MENU_TEXT(g_menu_x - 0.12, 0.198, 0.340, 255, 255, 255, "Credits")
    OAINX_CREDIT_ROW(0.268, "Open All Interiors NX")
    OAINX_CREDIT_ROW(0.300, "for GTA 5 Switch.")
    OAINX_CREDIT_ROW(0.348, "Thank you @Geekmaxxer.")
    OAINX_CREDIT_ROW(0.380, "Built on the MG-Menu SDK.")
ENDPROC

PROC OAINX_DRAW_SETTINGS()
    IF g_oainx_credits_open
        OAINX_DRAW_CREDITS()
        EXIT
    ENDIF
    OAINX_PANEL_FRAME("OPEN INTERIORS", 0.420)
    MENU_TEXT(g_menu_x - 0.12, 0.198, 0.340, 255, 255, 255, "Settings")
    OAINX_DRAW_ACCENT_ROW(0.268, g_item = 0)
    OAINX_ROW(0.306, "Menu X", "< >", g_item = 1, 3)
    OAINX_ROW(0.344, "Menu Y", "< >", g_item = 2, 3)
    OAINX_DRAW_COMBO_ROW(0.382, g_item = 3)
    OAINX_ROW(0.420, "Credits", ">>>", g_item = 4, 2)
ENDPROC

// ---- Input (runs every frame the menu is open) ----
// Up/down use a 280ms initial delay then 70ms repeat, same as mg-menu.
PROC OAINX_PROCESS_MENU_INPUT()
    INT now = GET_GAME_TIMER()
    IF IS_DISABLED_CONTROL_JUST_PRESSED(PLAYER_CONTROL, INPUT_FRONTEND_UP)
        OAINX_MOVE_MENU_CURSOR(-1)
        MENU_PLAY_SOUND("NAV_UP_DOWN")
        g_next_up_repeat = now + 280
    ELIF IS_DISABLED_CONTROL_PRESSED(PLAYER_CONTROL, INPUT_FRONTEND_UP) AND now >= g_next_up_repeat
        OAINX_MOVE_MENU_CURSOR(-1)
        MENU_PLAY_SOUND("NAV_UP_DOWN")
        g_next_up_repeat = now + 70
    ENDIF
    IF IS_DISABLED_CONTROL_JUST_PRESSED(PLAYER_CONTROL, INPUT_FRONTEND_DOWN)
        OAINX_MOVE_MENU_CURSOR(1)
        MENU_PLAY_SOUND("NAV_UP_DOWN")
        g_next_down_repeat = now + 280
    ELIF IS_DISABLED_CONTROL_PRESSED(PLAYER_CONTROL, INPUT_FRONTEND_DOWN) AND now >= g_next_down_repeat
        OAINX_MOVE_MENU_CURSOR(1)
        MENU_PLAY_SOUND("NAV_UP_DOWN")
        g_next_down_repeat = now + 70
    ENDIF
    // Left/right adjust selector rows on the settings page.
    IF OAINX_IS_SELECTOR_ROW()
        IF IS_DISABLED_CONTROL_JUST_PRESSED(PLAYER_CONTROL, INPUT_FRONTEND_LEFT)
            OAINX_ADJUST_SELECTOR(-1)
            MENU_PLAY_SOUND("NAV_LEFT_RIGHT")
            g_next_left_repeat = now + 280
        ELIF IS_DISABLED_CONTROL_PRESSED(PLAYER_CONTROL, INPUT_FRONTEND_LEFT) AND now >= g_next_left_repeat
            OAINX_ADJUST_SELECTOR(-1)
            MENU_PLAY_SOUND("NAV_LEFT_RIGHT")
            g_next_left_repeat = now + 70
        ENDIF
        IF IS_DISABLED_CONTROL_JUST_PRESSED(PLAYER_CONTROL, INPUT_FRONTEND_RIGHT)
            OAINX_ADJUST_SELECTOR(1)
            MENU_PLAY_SOUND("NAV_LEFT_RIGHT")
            g_next_right_repeat = now + 280
        ELIF IS_DISABLED_CONTROL_PRESSED(PLAYER_CONTROL, INPUT_FRONTEND_RIGHT) AND now >= g_next_right_repeat
            OAINX_ADJUST_SELECTOR(1)
            MENU_PLAY_SOUND("NAV_LEFT_RIGHT")
            g_next_right_repeat = now + 70
        ENDIF
    ENDIF
ENDPROC

// Keeps the cursor inside the 8 visible rows. g_scroll is the first visible row.
PROC OAINX_UPDATE_SCROLL()
    INT activeCount = OAINX_ACTIVE_ITEM_COUNT()
    INT maxScroll = activeCount - 8
    IF activeCount < 1
        g_item = 0
        g_scroll = 0
        EXIT
    ENDIF
    IF maxScroll < 0 maxScroll = 0 ENDIF
    IF g_item < 0 g_item = 0 ENDIF
    IF g_item >= activeCount g_item = activeCount - 1 ENDIF
    IF g_scroll < 0 g_scroll = 0 ENDIF
    IF g_item < g_scroll g_scroll = g_item ENDIF
    IF g_item > g_scroll + 7 g_scroll = g_item - 7 ENDIF
    IF g_scroll > maxScroll g_scroll = maxScroll ENDIF
ENDPROC

// ---- Selection: A-button ----
PROC OAINX_APPLY_SELECTED()
    IF g_oainx_level = 0
        IF g_item = 0
            g_oainx_level = 3
            g_item = 0
            g_scroll = 0
        ELIF g_item = 14
            g_oainx_level = 4
            g_oainx_credits_open = FALSE
            g_item = 0
            g_scroll = 0
        ELIF g_item = 15
            OAINX_LOAD_ALL()
            MENU_PLAY_SOUND("SELECT")
        ELIF g_item = 16
            OAINX_UNLOAD_ALL()
            MENU_PLAY_SOUND("SELECT")
        ELSE
            g_oainx_cat = g_item - 1
            g_oainx_sub = 0
            // Categories 0-4 (West LS, East LS, Downtown, Sandy Shores,
            // Cayo Perico) have subcategory lists; the rest dive straight
            // to their interior page.
            IF g_oainx_cat <= 4
                g_oainx_level = 1
            ELSE
                g_oainx_level = 2
            ENDIF
            g_item = 0
            g_scroll = 0
        ENDIF
        EXIT
    ENDIF
    IF g_oainx_level = 1
        OAINX_ACT_LEVEL1()
        EXIT
    ENDIF
    IF g_oainx_level = 3
        OAINX_ACT_TELEPORT()
        EXIT
    ENDIF
    IF g_oainx_level = 4
        IF g_oainx_credits_open
            EXIT
        ENDIF
        IF g_item = 4
            g_oainx_credits_open = TRUE
            MENU_PLAY_SOUND("SELECT")
        ELSE
            // selector rows (accent / X / Y / combo) use left/right
            MENU_PLAY_SOUND("BACK")
        ENDIF
        EXIT
    ENDIF
    OAINX_ACT_LEVEL2()
ENDPROC

// ---- Draw dispatcher ----
PROC OAINX_DRAW_MENU()
    IF g_oainx_level = 0
        g_selected_description = "Pick a category to browse its interiors."
        OAINX_DRAW_HOME()
    ELIF g_oainx_level = 1
        g_selected_description = "Pick a group."
        OAINX_DRAW_LEVEL1()
    ELIF g_oainx_level = 3
        g_selected_description = "Select a location to teleport to."
        OAINX_DRAW_TELEPORT_PAGE()
    ELIF g_oainx_level = 4
        IF g_oainx_credits_open
            g_selected_description = "B goes back."
        ELSE
            SWITCH g_item
                CASE 0 g_selected_description = "Menu accent colour. RGB cycles the palette." BREAK
                CASE 1 g_selected_description = "Move the menu left and right." BREAK
                CASE 2 g_selected_description = "Move the menu up and down." BREAK
                CASE 3 g_selected_description = "Buttons that open the menu." BREAK
                CASE 4 g_selected_description = "About this mod." BREAK
            ENDSWITCH
        ENDIF
        OAINX_DRAW_SETTINGS()
    ELSE
        g_selected_description = "A toggles the interior. B goes back."
        OAINX_DRAW_LEVEL2()
    ENDIF
    OAINX_DRAW_DESCRIPTION_PANEL()
ENDPROC
