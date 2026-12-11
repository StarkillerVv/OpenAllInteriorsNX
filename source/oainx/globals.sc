// OAINX mod state — 3 statics. Interior toggle state is NOT stored here:
// it is read live from the game via IS_IPL_ACTIVE (see interiors_data.sc),
// so it can never desync and costs zero statics.
INT g_oainx_level = 0  // 0 = home (categories), 1 = subcategory list, 2 = interior toggles, 3 = teleport
INT g_oainx_cat = 0    // category index 0-12 (see CAT_ORDER in tools/gen_interiors.py)
INT g_oainx_sub = 0    // subcategory index within the category (big-5 categories only)
FLOAT g_oainx_body_bottom = 0.0  // set by OAINX_PANEL_FRAME; anchors the info bar
// ---- Settings state (ported from lspdnx) ----
// NOTE: g_accent_choice and g_accent_r/g/b already live in menu_globals.sc
// (copied from lspdnx) — do NOT redeclare them here.
INT g_menu_combo = 1       // 0 = LB+Up, 1 = RB+Y (default), 2 = LB+Y
BOOL g_accent_rgb_on = FALSE
INT g_accent_rgb_phase = 0
INT g_accent_rgb_next = 0
BOOL g_oainx_credits_open = FALSE
// Pending far teleport (load-scene): destination, request time, in-flight flag.
VECTOR g_oainx_tp_dest = <<0.0, 0.0, 0.0>>
INT g_oainx_tp_time = 0
BOOL g_oainx_tp_pending = FALSE

// Grabs all frontend/menu inputs exclusively while the menu is open and
// disables the game's own bindings for them, so driving, camera and phone
// don't react to menu navigation. Called once per frame from the main loop
// whenever g_open is TRUE. (Mirrors lspdnx's wrapper.)
PROC OAINX_MENU_CAPTURE_INPUT()
    SET_INPUT_EXCLUSIVE(FRONTEND_CONTROL, INPUT_FRONTEND_ACCEPT)
    SET_INPUT_EXCLUSIVE(FRONTEND_CONTROL, INPUT_FRONTEND_CANCEL)
    SET_INPUT_EXCLUSIVE(FRONTEND_CONTROL, INPUT_FRONTEND_UP)
    SET_INPUT_EXCLUSIVE(FRONTEND_CONTROL, INPUT_FRONTEND_DOWN)
    SET_INPUT_EXCLUSIVE(FRONTEND_CONTROL, INPUT_FRONTEND_LEFT)
    SET_INPUT_EXCLUSIVE(FRONTEND_CONTROL, INPUT_FRONTEND_RIGHT)
    DISABLE_CONTROL_ACTION(PLAYER_CONTROL, INPUT_FRONTEND_ACCEPT, TRUE)
    DISABLE_CONTROL_ACTION(CAMERA_CONTROL, INPUT_FRONTEND_ACCEPT, TRUE)
    DISABLE_CONTROL_ACTION(PLAYER_CONTROL, INPUT_FRONTEND_CANCEL, TRUE)
    DISABLE_CONTROL_ACTION(PLAYER_CONTROL, INPUT_FRONTEND_UP, TRUE)
    DISABLE_CONTROL_ACTION(PLAYER_CONTROL, INPUT_FRONTEND_DOWN, TRUE)
    DISABLE_CONTROL_ACTION(PLAYER_CONTROL, INPUT_FRONTEND_LEFT, TRUE)
    DISABLE_CONTROL_ACTION(PLAYER_CONTROL, INPUT_FRONTEND_RIGHT, TRUE)
    DISABLE_CONTROL_ACTION(PLAYER_CONTROL, INPUT_LOOK_BEHIND, TRUE)
    DISABLE_CONTROL_ACTION(CAMERA_CONTROL, INPUT_LOOK_BEHIND, TRUE)
    DISABLE_CONTROL_ACTION(PLAYER_CONTROL, INPUT_VEH_LOOK_BEHIND, TRUE)
    DISABLE_CONTROL_ACTION(CAMERA_CONTROL, INPUT_VEH_LOOK_BEHIND, TRUE)
    DISABLE_CONTROL_ACTION(PLAYER_CONTROL, INPUT_REPLAY_START_STOP_RECORDING, TRUE)
    DISABLE_CONTROL_ACTION(PLAYER_CONTROL, INPUT_REPLAY_START_STOP_RECORDING_SECONDARY, TRUE)
    DISABLE_CONTROL_ACTION(PLAYER_CONTROL, INPUT_REPLAY_RECORD, TRUE)
    DISABLE_CONTROL_ACTION(FRONTEND_CONTROL, INPUT_REPLAY_START_STOP_RECORDING, TRUE)
    DISABLE_CONTROL_ACTION(FRONTEND_CONTROL, INPUT_REPLAY_START_STOP_RECORDING_SECONDARY, TRUE)
    DISABLE_CONTROL_ACTION(FRONTEND_CONTROL, INPUT_REPLAY_RECORD, TRUE)
    DISABLE_CONTROL_ACTION(CAMERA_CONTROL, INPUT_REPLAY_START_STOP_RECORDING, TRUE)
    DISABLE_CONTROL_ACTION(PLAYER_CONTROL, INPUT_PHONE, TRUE)
    DISABLE_CONTROL_ACTION(PLAYER_CONTROL, INPUT_JUMP, TRUE)
ENDPROC
