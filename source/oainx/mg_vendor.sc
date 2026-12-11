// OAINX vendored menu-core helpers.
// These four routines are taken from Geekmaxxer's MG-Menu SDK
// (source/core/core_menu.sch, GPL-2.0) and vendored here so oainx
// compiles from its own source tree only — no MG USINGs needed.
// MENU_PLAY_SOUND is simplified: MG's version wraps the call with
// profiling globals (g_prof_*) we don't ship; the audible behaviour
// (PLAY_SOUND_FRONTEND with the HUD_FRONTEND_DEFAULT_SOUNDSET) is
// identical.

// ---- Text helper: subtitle/label text with dropshadow ----
PROC MENU_TEXT(FLOAT x, FLOAT y, FLOAT scale, INT r, INT g, INT b, STRING value)
    SET_TEXT_FONT(FONT_STANDARD)
    SET_TEXT_SCALE(scale, scale)
    SET_TEXT_COLOUR(r, g, b, 255)
    SET_TEXT_WRAP(0.0, 1.0)
    SET_TEXT_DROPSHADOW(1, 0, 0, 0, 190)
    BEGIN_TEXT_COMMAND_DISPLAY_TEXT("STRING")
        ADD_TEXT_COMPONENT_SUBSTRING_KEYBOARD_DISPLAY(value)
    END_TEXT_COMMAND_DISPLAY_TEXT(x, y + g_menu_y)
ENDPROC

// ---- UI sound ----
PROC MENU_PLAY_SOUND(STRING soundName)
    PLAY_SOUND_FRONTEND(-1, soundName, "HUD_FRONTEND_DEFAULT_SOUNDSET", TRUE)
ENDPROC

// ---- Bottom info-panel sizing ----
FUNC INT DESCRIPTION_WRAPPED_LINES(STRING value)
    INT textLength = GET_LENGTH_OF_LITERAL_STRING(value)
    IF textLength <= 51 RETURN 1 ENDIF
    IF textLength <= 92 RETURN 2 ENDIF
    IF textLength <= 133 RETURN 3 ENDIF
    IF textLength <= 174 RETURN 4 ENDIF
    RETURN 5
ENDFUNC

FUNC FLOAT DESCRIPTION_PANEL_HEIGHT(STRING value)
    INT lines = DESCRIPTION_WRAPPED_LINES(value)
    IF lines <= 1 RETURN 0.034 ENDIF
    IF lines = 2 RETURN 0.054 ENDIF
    IF lines = 3 RETURN 0.078 ENDIF
    IF lines = 4 RETURN 0.102 ENDIF
    RETURN 0.126
ENDFUNC
