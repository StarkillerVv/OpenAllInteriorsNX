// OAINX drawing primitives. Included BEFORE interiors_data.sc /
// menu_pages.sc / teleport.sc: single-pass sc.exe requires every PROC
// to be defined before its call site, and the generated pages call
// these. (This was the oainx_10120927 compile error: menu_pages.sc
// calling OAINX_PANEL_FRAME defined later in menu.sc.)

// ---- Drawing primitives (copied from lspdnx menu.sc, renamed) ----
PROC OAINX_PANEL_FRAME(STRING title, FLOAT lastRowY)
    DRAW_RECT(g_menu_x, 0.145 + g_menu_y, 0.26, 0.07, g_accent_r, g_accent_g, g_accent_b, 255)
    SET_TEXT_FONT(FONT_CURSIVE)
    SET_TEXT_SCALE(0.90, 0.90)
    SET_TEXT_COLOUR(255, 255, 255, 255)
    SET_TEXT_CENTRE(TRUE)
    BEGIN_TEXT_COMMAND_DISPLAY_TEXT("STRING")
    ADD_TEXT_COMPONENT_SUBSTRING_PLAYER_NAME(title)
    END_TEXT_COMMAND_DISPLAY_TEXT(g_menu_x, 0.112 + g_menu_y)
    SET_TEXT_CENTRE(FALSE)
    FLOAT bodyTop = 0.18
    FLOAT bodyBottom = lastRowY + 0.030
    FLOAT bodyH = bodyBottom - bodyTop
    DRAW_RECT(g_menu_x, bodyTop + bodyH / 2.0 + g_menu_y, 0.26, bodyH, 12, 16, 22, 220)
    // layout coords (no g_menu_y); the info panel adds it back
    g_oainx_body_bottom = bodyBottom
ENDPROC

// One menu row: label left, value right. Selected row inverts to
// black-on-white; value shows ">>>", "ON"/"OFF" or "< n >".
PROC OAINX_ROW(FLOAT y, STRING label, STRING value, BOOL selected, INT state)
    IF selected
        DRAW_RECT(g_menu_x, y + g_menu_y, 0.26, 0.036, 255, 255, 255, 230)
        SET_TEXT_COLOUR(0, 0, 0, 255)
    ELSE
        SET_TEXT_COLOUR(230, 230, 230, 255)
    ENDIF
    SET_TEXT_FONT(FONT_STANDARD)
    SET_TEXT_SCALE(0.30, 0.30)
    SET_TEXT_CENTRE(FALSE)
    BEGIN_TEXT_COMMAND_DISPLAY_TEXT("STRING")
    ADD_TEXT_COMPONENT_SUBSTRING_PLAYER_NAME(label)
    END_TEXT_COMMAND_DISPLAY_TEXT(g_menu_x - 0.12, y - 0.012 + g_menu_y)
    IF selected
        SET_TEXT_COLOUR(0, 0, 0, 255)
    ELSE
        SET_TEXT_COLOUR(180, 200, 220, 255)
    ENDIF
    SET_TEXT_FONT(FONT_STANDARD)
    SET_TEXT_SCALE(0.30, 0.30)
    BEGIN_TEXT_COMMAND_DISPLAY_TEXT("STRING")
    ADD_TEXT_COMPONENT_SUBSTRING_PLAYER_NAME(value)
    END_TEXT_COMMAND_DISPLAY_TEXT(g_menu_x + 0.07, y - 0.012 + g_menu_y)
ENDPROC

// Description panel: our own version that does NOT call MG's
// SELECTED_DESCRIPTION_TEXT() (that 400-line PROC overwrites
// g_selected_description with MG's text every time the panel draws).
// Bottom info text. Copy of MG's MENU_DESCRIPTION_TEXT with a wider wrap
// so long IPL names fit.
PROC OAINX_DESCRIPTION_TEXT_AT(STRING value, FLOAT y)
    SET_TEXT_FONT(FONT_STANDARD)
    SET_TEXT_SCALE(0.3, 0.3)
    SET_TEXT_COLOUR(205, 212, 220, 255)
    SET_TEXT_WRAP(g_menu_x - 0.12, g_menu_x + 0.12)
    SET_TEXT_DROPSHADOW(1, 0, 0, 0, 150)
    BEGIN_TEXT_COMMAND_DISPLAY_TEXT("STRING")
        ADD_TEXT_COMPONENT_SUBSTRING_KEYBOARD_DISPLAY(value)
    END_TEXT_COMMAND_DISPLAY_TEXT(g_menu_x - 0.12, y + g_menu_y)
ENDPROC

// Info bar anchored directly under the menu body (no floating gap on
// short pages): its top follows g_oainx_body_bottom from the panel frame.
PROC OAINX_DRAW_DESCRIPTION_PANEL()
    FLOAT panelHeight = DESCRIPTION_PANEL_HEIGHT(g_selected_description)
    FLOAT top = g_oainx_body_bottom + 0.008
    DRAW_RECT(g_menu_x, top + g_menu_y, 0.26, 0.002, 100, 108, 118, 220)
    DRAW_RECT(g_menu_x, top + 0.004 + (panelHeight / 2.0) + g_menu_y, 0.26, panelHeight, 8, 9, 12, 205)
    OAINX_DESCRIPTION_TEXT_AT(g_selected_description, top + 0.006)
ENDPROC
