// Open All Interiors NX - Menu (mgmenu architecture)
// Central input handling (PROCESS_MENU_DIRECTION_INPUT pattern), per-page
// item counts, wrap-around cursor, scroll window, DRAW_OPTION-style rows.
// No per-page input polling - accept/adjust are single decision points,
// which eliminates the page-skip bug of the old menu.

// ---------- Text helpers (mgmenu MENU_TEXT pattern) ----------
PROC OAI_MTEXT(FLOAT x, FLOAT y, FLOAT scale, INT r, INT g, INT b, STRING value)
    SET_TEXT_FONT(FONT_STANDARD)
    SET_TEXT_SCALE(scale, scale)
    SET_TEXT_COLOUR(r, g, b, 255)
    SET_TEXT_WRAP(0.0, 1.0)
    SET_TEXT_DROPSHADOW(1, 0, 0, 0, 190)
    BEGIN_TEXT_COMMAND_DISPLAY_TEXT("STRING")
    ADD_TEXT_COMPONENT_SUBSTRING_PLAYER_NAME(value)
    END_TEXT_COMMAND_DISPLAY_TEXT(x, y)
ENDPROC

PROC OAI_MTEXT_R(FLOAT x, FLOAT y, FLOAT scale, INT r, INT g, INT b, STRING value)
    SET_TEXT_FONT(FONT_STANDARD)
    SET_TEXT_SCALE(scale, scale)
    SET_TEXT_COLOUR(r, g, b, 255)
    SET_TEXT_DROPSHADOW(1, 0, 0, 0, 190)
    SET_TEXT_WRAP(0.0, x)
    SET_TEXT_RIGHT_JUSTIFY(TRUE)
    BEGIN_TEXT_COMMAND_DISPLAY_TEXT("STRING")
    ADD_TEXT_COMPONENT_SUBSTRING_PLAYER_NAME(value)
    END_TEXT_COMMAND_DISPLAY_TEXT(x, y)
    SET_TEXT_RIGHT_JUSTIFY(FALSE)
ENDPROC

// ---------- Rendering (mgmenu DRAW_OPTION pattern) ----------
// state: 0 = OFF (red value), 1 = ON (green value), 2 = neutral, 3 = selector
PROC OAI_MENU_ROW2(INT idx, STRING label, STRING value, INT state)
    INT rel = idx - OAI_MENU_SCROLL
    FLOAT y = 0.0
    IF rel < 0
        EXIT
    ENDIF
    IF rel > 9
        EXIT
    ENDIF
    y = 0.205 + (TO_FLOAT(rel) * 0.036)
    IF idx = OAI_MENU_SEL
        IF state = 0
            DRAW_RECT(0.815, y + 0.018, 0.258, 0.034, 162, 50, 55, 238)
        ENDIF
        IF state = 1
            DRAW_RECT(0.815, y + 0.018, 0.258, 0.034, 27, 142, 82, 238)
        ENDIF
        IF state = 2
            DRAW_RECT(0.815, y + 0.018, 0.258, 0.034, 31, 100, 190, 238)
        ENDIF
        IF state = 3
            DRAW_RECT(0.815, y + 0.018, 0.258, 0.034, 31, 100, 190, 238)
        ENDIF
    ELSE
        DRAW_RECT(0.815, y + 0.018, 0.258, 0.034, 20, 22, 26, 238)
    ENDIF
    OAI_MTEXT(0.695, y + 0.005, 0.315, 255, 255, 255, label)
    IF state = 0
        OAI_MTEXT_R(0.932, y + 0.005, 0.290, 255, 100, 100, value)
    ENDIF
    IF state = 1
        OAI_MTEXT_R(0.932, y + 0.005, 0.290, 95, 245, 150, value)
    ENDIF
    IF state = 2
        OAI_MTEXT_R(0.932, y + 0.005, 0.290, 210, 230, 255, value)
    ENDIF
    IF state = 3
        OAI_MTEXT_R(0.932, y + 0.005, 0.290, 210, 230, 255, value)
    ENDIF
ENDPROC

PROC OAI_MENU_PANEL2(STRING title, INT count)
    INT visible = count
    FLOAT h = 0.0
    FLOAT cy = 0.0
    IF visible > 10
        visible = 10
    ENDIF
    h = 0.075 + (TO_FLOAT(visible) * 0.036) + 0.045
    cy = 0.145 + (h / 2.0)
    DRAW_RECT(0.815, cy, 0.27, h, 8, 9, 12, 220)
    DRAW_RECT(0.815, 0.165, 0.27, 0.05, 31, 100, 190, 255)
    OAI_MTEXT(0.695, 0.148, 0.42, 255, 255, 255, title)
    OAI_MTEXT(0.695, cy + (h / 2.0) - 0.04, 0.23, 160, 170, 185, "A Select    B Back    L/R Adjust")
ENDPROC

// ---------- Page model ----------
FUNC INT OAI_PAGE_COUNT()
    INT c = 5
    IF OAI_MENU_PAGE = 1
        c = 13
    ENDIF
    IF OAI_MENU_PAGE = 2
        c = 6
    ENDIF
    IF OAI_MENU_PAGE = 3
        c = 4
    ENDIF
    IF OAI_MENU_PAGE = 4
        c = 5
    ENDIF
    IF OAI_MENU_PAGE = 5
        c = 3
    ENDIF
    IF OAI_MENU_PAGE = 6
        c = 6
    ENDIF
    IF OAI_MENU_PAGE = 7
        c = 3
    ENDIF
    IF OAI_MENU_PAGE = 8
        c = 3
    ENDIF
    IF OAI_MENU_PAGE = 9
        c = 4
    ENDIF
    IF OAI_MENU_PAGE = 10
        c = 14
    ENDIF
    RETURN c
ENDFUNC

PROC OAI_MENU_GOTO(INT page)
    OAI_MENU_PAGE = page
    OAI_MENU_SEL = 0
    OAI_MENU_SCROLL = 0
ENDPROC

PROC OAI_MENU_BACK()
    IF OAI_MENU_PAGE = 0
        OAI_MENU_OPEN = FALSE
    ENDIF
    IF OAI_MENU_PAGE = 1
        OAI_MENU_GOTO(0)
    ENDIF
    IF OAI_MENU_PAGE = 2
        OAI_MENU_GOTO(0)
    ENDIF
    IF OAI_MENU_PAGE = 3
        OAI_MENU_GOTO(0)
    ENDIF
    IF OAI_MENU_PAGE = 4
        OAI_MENU_GOTO(0)
    ENDIF
    IF OAI_MENU_PAGE = 5
        OAI_MENU_GOTO(4)
    ENDIF
    IF OAI_MENU_PAGE = 6
        OAI_MENU_GOTO(4)
    ENDIF
    IF OAI_MENU_PAGE = 7
        OAI_MENU_GOTO(4)
    ENDIF
    IF OAI_MENU_PAGE = 8
        OAI_MENU_GOTO(4)
    ENDIF
    IF OAI_MENU_PAGE = 9
        OAI_MENU_GOTO(4)
    ENDIF
    IF OAI_MENU_PAGE = 10
        OAI_MENU_GOTO(0)
    ENDIF
ENDPROC

// ---------- Accept actions (single decision point) ----------
PROC OAI_ACCEPT_MAIN()
    IF OAI_MENU_SEL = 0
        OAI_MENU_GOTO(1)
    ENDIF
    IF OAI_MENU_SEL = 1
        OAI_MENU_GOTO(2)
    ENDIF
    IF OAI_MENU_SEL = 2
        OAI_MENU_GOTO(3)
    ENDIF
    IF OAI_MENU_SEL = 3
        OAI_MENU_GOTO(4)
    ENDIF
    IF OAI_MENU_SEL = 4
        OAI_MENU_GOTO(10)
    ENDIF
ENDPROC

PROC OAI_ACCEPT_INTERIORS()
    IF OAI_MENU_SEL = 0
        IF OAI_TGL_CLUBHOUSE1 = TRUE
            OAI_TGL_CLUBHOUSE1 = FALSE
        ELSE
            OAI_TGL_CLUBHOUSE1 = TRUE
        ENDIF
    ENDIF
    IF OAI_MENU_SEL = 1
        IF OAI_TGL_CLUBHOUSE2 = TRUE
            OAI_TGL_CLUBHOUSE2 = FALSE
        ELSE
            OAI_TGL_CLUBHOUSE2 = TRUE
        ENDIF
    ENDIF
    IF OAI_MENU_SEL = 2
        IF OAI_TGL_METH = TRUE
            OAI_TGL_METH = FALSE
        ELSE
            OAI_TGL_METH = TRUE
        ENDIF
    ENDIF
    IF OAI_MENU_SEL = 3
        IF OAI_TGL_WEED = TRUE
            OAI_TGL_WEED = FALSE
        ELSE
            OAI_TGL_WEED = TRUE
        ENDIF
    ENDIF
    IF OAI_MENU_SEL = 4
        IF OAI_TGL_COKE = TRUE
            OAI_TGL_COKE = FALSE
        ELSE
            OAI_TGL_COKE = TRUE
        ENDIF
    ENDIF
    IF OAI_MENU_SEL = 5
        IF OAI_TGL_CASH = TRUE
            OAI_TGL_CASH = FALSE
        ELSE
            OAI_TGL_CASH = TRUE
        ENDIF
    ENDIF
    IF OAI_MENU_SEL = 6
        IF OAI_TGL_DOCS = TRUE
            OAI_TGL_DOCS = FALSE
        ELSE
            OAI_TGL_DOCS = TRUE
        ENDIF
    ENDIF
    IF OAI_MENU_SEL = 7
        IF OAI_TGL_HANGAR = TRUE
            OAI_TGL_HANGAR = FALSE
        ELSE
            OAI_TGL_HANGAR = TRUE
        ENDIF
    ENDIF
    IF OAI_MENU_SEL = 8
        IF OAI_TGL_BUNKER = TRUE
            OAI_TGL_BUNKER = FALSE
        ELSE
            OAI_TGL_BUNKER = TRUE
        ENDIF
    ENDIF
    IF OAI_MENU_SEL = 9
        IF OAI_TGL_ARCADE = TRUE
            OAI_TGL_ARCADE = FALSE
        ELSE
            OAI_TGL_ARCADE = TRUE
        ENDIF
    ENDIF
    IF OAI_MENU_SEL = 10
        IF OAI_TGL_FACILITY = TRUE
            OAI_TGL_FACILITY = FALSE
        ELSE
            OAI_TGL_FACILITY = TRUE
        ENDIF
    ENDIF
    IF OAI_MENU_SEL = 11
        IF OAI_TGL_NIGHTCLUB = TRUE
            OAI_TGL_NIGHTCLUB = FALSE
        ELSE
            OAI_TGL_NIGHTCLUB = TRUE
        ENDIF
    ENDIF
    IF OAI_MENU_SEL = 12
        IF OAI_TGL_CASINO = TRUE
            OAI_TGL_CASINO = FALSE
        ELSE
            OAI_TGL_CASINO = TRUE
        ENDIF
    ENDIF
ENDPROC

PROC OAI_ACCEPT_CUSTOMIZE()
    IF OAI_MENU_SEL = 0
        OAI_CUST_WALLS = 1 - OAI_CUST_WALLS
    ENDIF
    IF OAI_MENU_SEL = 1
        OAI_CUST_FURN = 1 - OAI_CUST_FURN
    ENDIF
    IF OAI_MENU_SEL = 2
        OAI_CUST_DECOR = 1 - OAI_CUST_DECOR
    ENDIF
    IF OAI_MENU_SEL = 3
        OAI_CUST_MURAL = OAI_CUST_MURAL + 1
        IF OAI_CUST_MURAL > 8
            OAI_CUST_MURAL = 0
        ENDIF
    ENDIF
    IF OAI_MENU_SEL = 4
        OAI_CUST_GUNLOCKER = 1 - OAI_CUST_GUNLOCKER
    ENDIF
    IF OAI_MENU_SEL = 5
        OAI_CUST_MODBOOTH = 1 - OAI_CUST_MODBOOTH
    ENDIF
    OAI_CH1_DONE = FALSE
    OAI_CH2_DONE = FALSE
ENDPROC

PROC OAI_ACCEPT_FACILITY()
    IF OAI_MENU_SEL = 0
        OAI_FAC_DECAL = OAI_FAC_DECAL + 1
        IF OAI_FAC_DECAL > 8
            OAI_FAC_DECAL = 0
        ENDIF
    ENDIF
    IF OAI_MENU_SEL = 1
        OAI_FAC_CANNON = 1 - OAI_FAC_CANNON
    ENDIF
    IF OAI_MENU_SEL = 2
        OAI_FAC_LOUNGE = OAI_FAC_LOUNGE + 1
        IF OAI_FAC_LOUNGE > 2
            OAI_FAC_LOUNGE = 0
        ENDIF
    ENDIF
    IF OAI_MENU_SEL = 3
        OAI_FAC_SLEEP = OAI_FAC_SLEEP + 1
        IF OAI_FAC_SLEEP > 2
            OAI_FAC_SLEEP = 0
        ENDIF
    ENDIF
ENDPROC

PROC OAI_ACCEPT_BIZ()
    IF OAI_MENU_SEL = 0
        OAI_MENU_GOTO(5)
    ENDIF
    IF OAI_MENU_SEL = 1
        OAI_MENU_GOTO(6)
    ENDIF
    IF OAI_MENU_SEL = 2
        OAI_MENU_GOTO(7)
    ENDIF
    IF OAI_MENU_SEL = 3
        OAI_MENU_GOTO(8)
    ENDIF
    IF OAI_MENU_SEL = 4
        OAI_MENU_GOTO(9)
    ENDIF
ENDPROC

PROC OAI_ACCEPT_METH()
    IF OAI_MENU_SEL = 0
        OAI_BIZ_METH_EQUIP = 1 - OAI_BIZ_METH_EQUIP
    ENDIF
    IF OAI_MENU_SEL = 1
        OAI_BIZ_METH_SEC = 1 - OAI_BIZ_METH_SEC
    ENDIF
    IF OAI_MENU_SEL = 2
        OAI_BIZ_METH_PROD = 1 - OAI_BIZ_METH_PROD
    ENDIF
    OAI_BIZ_DIRTY = 1
ENDPROC

PROC OAI_ACCEPT_WEED()
    IF OAI_MENU_SEL = 0
        OAI_BIZ_WEED_EQUIP = 1 - OAI_BIZ_WEED_EQUIP
    ENDIF
    IF OAI_MENU_SEL = 1
        OAI_BIZ_WEED_SEC = 1 - OAI_BIZ_WEED_SEC
    ENDIF
    IF OAI_MENU_SEL = 2
        OAI_BIZ_WEED_PROD = 1 - OAI_BIZ_WEED_PROD
    ENDIF
    IF OAI_MENU_SEL = 3
        OAI_BIZ_WEED_STAGE = OAI_BIZ_WEED_STAGE + 1
        IF OAI_BIZ_WEED_STAGE > 2
            OAI_BIZ_WEED_STAGE = 0
        ENDIF
    ENDIF
    IF OAI_MENU_SEL = 4
        OAI_BIZ_WEED_LIGHT = 1 - OAI_BIZ_WEED_LIGHT
    ENDIF
    IF OAI_MENU_SEL = 5
        OAI_BIZ_WEED_HOSE = 1 - OAI_BIZ_WEED_HOSE
    ENDIF
    OAI_BIZ_DIRTY = 1
ENDPROC

PROC OAI_ACCEPT_COKE()
    IF OAI_MENU_SEL = 0
        OAI_BIZ_COKE_EQUIP = 1 - OAI_BIZ_COKE_EQUIP
    ENDIF
    IF OAI_MENU_SEL = 1
        OAI_BIZ_COKE_SEC = 1 - OAI_BIZ_COKE_SEC
    ENDIF
    IF OAI_MENU_SEL = 2
        OAI_BIZ_COKE_CUT = OAI_BIZ_COKE_CUT + 1
        IF OAI_BIZ_COKE_CUT > 4
            OAI_BIZ_COKE_CUT = 0
        ENDIF
    ENDIF
    OAI_BIZ_DIRTY = 1
ENDPROC

PROC OAI_ACCEPT_CASH()
    IF OAI_MENU_SEL = 0
        OAI_BIZ_CASH_EQUIP = 1 - OAI_BIZ_CASH_EQUIP
    ENDIF
    IF OAI_MENU_SEL = 1
        OAI_BIZ_CASH_SEC = 1 - OAI_BIZ_CASH_SEC
    ENDIF
    IF OAI_MENU_SEL = 2
        OAI_BIZ_CASH_PILE = OAI_BIZ_CASH_PILE + 1
        IF OAI_BIZ_CASH_PILE > 2
            OAI_BIZ_CASH_PILE = 0
        ENDIF
    ENDIF
    OAI_BIZ_DIRTY = 1
ENDPROC

PROC OAI_ACCEPT_DOC()
    IF OAI_MENU_SEL = 0
        OAI_BIZ_DOC_EQUIP = 1 - OAI_BIZ_DOC_EQUIP
    ENDIF
    IF OAI_MENU_SEL = 1
        OAI_BIZ_DOC_SEC = 1 - OAI_BIZ_DOC_SEC
    ENDIF
    IF OAI_MENU_SEL = 2
        OAI_BIZ_DOC_PROD = 1 - OAI_BIZ_DOC_PROD
    ENDIF
    IF OAI_MENU_SEL = 3
        OAI_BIZ_DOC_INT = 1 - OAI_BIZ_DOC_INT
    ENDIF
    OAI_BIZ_DIRTY = 1
ENDPROC

PROC OAI_ACCEPT_BLIPS()
    IF OAI_MENU_SEL = 0
        IF OAI_BLIP_CASINO = TRUE
            OAI_BLIP_CASINO = FALSE
        ELSE
            OAI_BLIP_CASINO = TRUE
        ENDIF
    ENDIF
    IF OAI_MENU_SEL = 1
        IF OAI_BLIP_ARCADE = TRUE
            OAI_BLIP_ARCADE = FALSE
        ELSE
            OAI_BLIP_ARCADE = TRUE
        ENDIF
    ENDIF
    IF OAI_MENU_SEL = 2
        IF OAI_BLIP_FACILITY = TRUE
            OAI_BLIP_FACILITY = FALSE
        ELSE
            OAI_BLIP_FACILITY = TRUE
        ENDIF
    ENDIF
    IF OAI_MENU_SEL = 3
        IF OAI_BLIP_BUNKER = TRUE
            OAI_BLIP_BUNKER = FALSE
        ELSE
            OAI_BLIP_BUNKER = TRUE
        ENDIF
    ENDIF
    IF OAI_MENU_SEL = 4
        IF OAI_BLIP_NCLUB = TRUE
            OAI_BLIP_NCLUB = FALSE
        ELSE
            OAI_BLIP_NCLUB = TRUE
        ENDIF
    ENDIF
    IF OAI_MENU_SEL = 5
        IF OAI_BLIP_APARTMENT = TRUE
            OAI_BLIP_APARTMENT = FALSE
        ELSE
            OAI_BLIP_APARTMENT = TRUE
        ENDIF
    ENDIF
    IF OAI_MENU_SEL = 6
        IF OAI_BLIP_BIKER = TRUE
            OAI_BLIP_BIKER = FALSE
        ELSE
            OAI_BLIP_BIKER = TRUE
        ENDIF
    ENDIF
    IF OAI_MENU_SEL = 7
        IF OAI_BLIP_EXECUTIVE = TRUE
            OAI_BLIP_EXECUTIVE = FALSE
        ELSE
            OAI_BLIP_EXECUTIVE = TRUE
        ENDIF
    ENDIF
    IF OAI_MENU_SEL = 8
        IF OAI_BLIP_IMPORTEXPORT = TRUE
            OAI_BLIP_IMPORTEXPORT = FALSE
        ELSE
            OAI_BLIP_IMPORTEXPORT = TRUE
        ENDIF
    ENDIF
    IF OAI_MENU_SEL = 9
        IF OAI_BLIP_HEIST = TRUE
            OAI_BLIP_HEIST = FALSE
        ELSE
            OAI_BLIP_HEIST = TRUE
        ENDIF
    ENDIF
    IF OAI_MENU_SEL = 10
        IF OAI_BLIP_LOWRIDER = TRUE
            OAI_BLIP_LOWRIDER = FALSE
        ELSE
            OAI_BLIP_LOWRIDER = TRUE
        ENDIF
    ENDIF
    IF OAI_MENU_SEL = 11
        IF OAI_BLIP_SECURITY = TRUE
            OAI_BLIP_SECURITY = FALSE
        ELSE
            OAI_BLIP_SECURITY = TRUE
        ENDIF
    ENDIF
    IF OAI_MENU_SEL = 12
        IF OAI_BLIP_ARENA = TRUE
            OAI_BLIP_ARENA = FALSE
        ELSE
            OAI_BLIP_ARENA = TRUE
        ENDIF
    ENDIF
    IF OAI_MENU_SEL = 13
        IF OAI_BLIP_STORY = TRUE
            OAI_BLIP_STORY = FALSE
        ELSE
            OAI_BLIP_STORY = TRUE
        ENDIF
    ENDIF
ENDPROC

PROC OAI_PAGE_ACCEPT()
    SWITCH OAI_MENU_PAGE
        CASE 0
            OAI_ACCEPT_MAIN()
        BREAK
        CASE 1
            OAI_ACCEPT_INTERIORS()
        BREAK
        CASE 2
            OAI_ACCEPT_CUSTOMIZE()
        BREAK
        CASE 3
            OAI_ACCEPT_FACILITY()
        BREAK
        CASE 4
            OAI_ACCEPT_BIZ()
        BREAK
        CASE 5
            OAI_ACCEPT_METH()
        BREAK
        CASE 6
            OAI_ACCEPT_WEED()
        BREAK
        CASE 7
            OAI_ACCEPT_COKE()
        BREAK
        CASE 8
            OAI_ACCEPT_CASH()
        BREAK
        CASE 9
            OAI_ACCEPT_DOC()
        BREAK
        CASE 10
            OAI_ACCEPT_BLIPS()
        BREAK
    ENDSWITCH
ENDPROC

// ---------- Left/Right adjust (mgmenu ADJUST_SELECTOR pattern) ----------
PROC OAI_PAGE_ADJUST(INT dir)
    IF OAI_MENU_PAGE = 2
        IF OAI_MENU_SEL = 3
            OAI_CUST_MURAL = OAI_CUST_MURAL + dir
            IF OAI_CUST_MURAL > 8
                OAI_CUST_MURAL = 0
            ENDIF
            IF OAI_CUST_MURAL < 0
                OAI_CUST_MURAL = 8
            ENDIF
            OAI_CH1_DONE = FALSE
            OAI_CH2_DONE = FALSE
        ENDIF
    ENDIF
    IF OAI_MENU_PAGE = 3
        IF OAI_MENU_SEL = 0
            OAI_FAC_DECAL = OAI_FAC_DECAL + dir
            IF OAI_FAC_DECAL > 8
                OAI_FAC_DECAL = 0
            ENDIF
            IF OAI_FAC_DECAL < 0
                OAI_FAC_DECAL = 8
            ENDIF
        ENDIF
        IF OAI_MENU_SEL = 2
            OAI_FAC_LOUNGE = OAI_FAC_LOUNGE + dir
            IF OAI_FAC_LOUNGE > 2
                OAI_FAC_LOUNGE = 0
            ENDIF
            IF OAI_FAC_LOUNGE < 0
                OAI_FAC_LOUNGE = 2
            ENDIF
        ENDIF
        IF OAI_MENU_SEL = 3
            OAI_FAC_SLEEP = OAI_FAC_SLEEP + dir
            IF OAI_FAC_SLEEP > 2
                OAI_FAC_SLEEP = 0
            ENDIF
            IF OAI_FAC_SLEEP < 0
                OAI_FAC_SLEEP = 2
            ENDIF
        ENDIF
    ENDIF
    IF OAI_MENU_PAGE = 6
        IF OAI_MENU_SEL = 3
            OAI_BIZ_WEED_STAGE = OAI_BIZ_WEED_STAGE + dir
            IF OAI_BIZ_WEED_STAGE > 2
                OAI_BIZ_WEED_STAGE = 0
            ENDIF
            IF OAI_BIZ_WEED_STAGE < 0
                OAI_BIZ_WEED_STAGE = 2
            ENDIF
            OAI_BIZ_DIRTY = 1
        ENDIF
    ENDIF
    IF OAI_MENU_PAGE = 7
        IF OAI_MENU_SEL = 2
            OAI_BIZ_COKE_CUT = OAI_BIZ_COKE_CUT + dir
            IF OAI_BIZ_COKE_CUT > 4
                OAI_BIZ_COKE_CUT = 0
            ENDIF
            IF OAI_BIZ_COKE_CUT < 0
                OAI_BIZ_COKE_CUT = 4
            ENDIF
            OAI_BIZ_DIRTY = 1
        ENDIF
    ENDIF
    IF OAI_MENU_PAGE = 8
        IF OAI_MENU_SEL = 2
            OAI_BIZ_CASH_PILE = OAI_BIZ_CASH_PILE + dir
            IF OAI_BIZ_CASH_PILE > 2
                OAI_BIZ_CASH_PILE = 0
            ENDIF
            IF OAI_BIZ_CASH_PILE < 0
                OAI_BIZ_CASH_PILE = 2
            ENDIF
            OAI_BIZ_DIRTY = 1
        ENDIF
    ENDIF
ENDPROC

// ---------- Row helpers ----------
PROC OAI_ROW_NAV(INT idx, STRING label)
    OAI_MENU_ROW2(idx, label, ">", 2)
ENDPROC

PROC OAI_ROW_TOGGLE(INT idx, STRING label, BOOL on)
    IF on = TRUE
        OAI_MENU_ROW2(idx, label, "ON", 1)
    ELSE
        OAI_MENU_ROW2(idx, label, "OFF", 0)
    ENDIF
ENDPROC

PROC OAI_ROW_BIN(INT idx, STRING label, STRING offText, STRING onText, INT val)
    IF val = 1
        OAI_MENU_ROW2(idx, label, onText, 3)
    ELSE
        OAI_MENU_ROW2(idx, label, offText, 3)
    ENDIF
ENDPROC

// ---------- Page drawing ----------
PROC OAI_DRAW_MAIN()
    OAI_MENU_PANEL2("Open All Interiors", 5)
    OAI_ROW_NAV(0, "Interiors")
    OAI_ROW_NAV(1, "Clubhouse Style")
    OAI_ROW_NAV(2, "Facility Style")
    OAI_ROW_NAV(3, "MC Businesses")
    OAI_ROW_NAV(4, "Blips")
ENDPROC

PROC OAI_DRAW_INTERIORS()
    OAI_MENU_PANEL2("Interiors", 13)
    OAI_ROW_TOGGLE(0, "Clubhouse 1", OAI_TGL_CLUBHOUSE1)
    OAI_ROW_TOGGLE(1, "Clubhouse 2", OAI_TGL_CLUBHOUSE2)
    OAI_ROW_TOGGLE(2, "Meth Lab", OAI_TGL_METH)
    OAI_ROW_TOGGLE(3, "Weed Farm", OAI_TGL_WEED)
    OAI_ROW_TOGGLE(4, "Cocaine Lockup", OAI_TGL_COKE)
    OAI_ROW_TOGGLE(5, "Counterfeit Cash", OAI_TGL_CASH)
    OAI_ROW_TOGGLE(6, "Document Forgery", OAI_TGL_DOCS)
    OAI_ROW_TOGGLE(7, "Hangar", OAI_TGL_HANGAR)
    OAI_ROW_TOGGLE(8, "Bunker", OAI_TGL_BUNKER)
    OAI_ROW_TOGGLE(9, "Arcade", OAI_TGL_ARCADE)
    OAI_ROW_TOGGLE(10, "Facility", OAI_TGL_FACILITY)
    OAI_ROW_TOGGLE(11, "Nightclub", OAI_TGL_NIGHTCLUB)
    OAI_ROW_TOGGLE(12, "Casino", OAI_TGL_CASINO)
ENDPROC

PROC OAI_DRAW_CUSTOMIZE()
    STRING TXT_MURAL = "mural_01"
    OAI_MENU_PANEL2("Clubhouse Style", 6)
    IF OAI_CUST_MURAL = 1
        TXT_MURAL = "mural_02"
    ENDIF
    IF OAI_CUST_MURAL = 2
        TXT_MURAL = "mural_03"
    ENDIF
    IF OAI_CUST_MURAL = 3
        TXT_MURAL = "mural_04"
    ENDIF
    IF OAI_CUST_MURAL = 4
        TXT_MURAL = "mural_05"
    ENDIF
    IF OAI_CUST_MURAL = 5
        TXT_MURAL = "mural_06"
    ENDIF
    IF OAI_CUST_MURAL = 6
        TXT_MURAL = "mural_07"
    ENDIF
    IF OAI_CUST_MURAL = 7
        TXT_MURAL = "mural_08"
    ENDIF
    IF OAI_CUST_MURAL = 8
        TXT_MURAL = "mural_09"
    ENDIF
    OAI_ROW_BIN(0, "Walls", "walls_01", "walls_02", OAI_CUST_WALLS)
    OAI_ROW_BIN(1, "Furnishings", "furnishings_01", "furnishings_02", OAI_CUST_FURN)
    OAI_ROW_BIN(2, "Decorative", "decorative_01", "decorative_02", OAI_CUST_DECOR)
    OAI_MENU_ROW2(3, "Mural", TXT_MURAL, 3)
    OAI_ROW_BIN(4, "Gun Locker", "OFF", "ON", OAI_CUST_GUNLOCKER)
    OAI_ROW_BIN(5, "Mod Booth", "OFF", "ON", OAI_CUST_MODBOOTH)
ENDPROC

PROC OAI_DRAW_FACILITY()
    STRING TXT_DECAL = "decal_01"
    STRING TXT_LOUNGE = "lounge_1"
    STRING TXT_SLEEP = "sleep_1"
    OAI_MENU_PANEL2("Facility Style", 4)
    IF OAI_FAC_DECAL = 1
        TXT_DECAL = "decal_02"
    ENDIF
    IF OAI_FAC_DECAL = 2
        TXT_DECAL = "decal_03"
    ENDIF
    IF OAI_FAC_DECAL = 3
        TXT_DECAL = "decal_04"
    ENDIF
    IF OAI_FAC_DECAL = 4
        TXT_DECAL = "decal_05"
    ENDIF
    IF OAI_FAC_DECAL = 5
        TXT_DECAL = "decal_06"
    ENDIF
    IF OAI_FAC_DECAL = 6
        TXT_DECAL = "decal_07"
    ENDIF
    IF OAI_FAC_DECAL = 7
        TXT_DECAL = "decal_08"
    ENDIF
    IF OAI_FAC_DECAL = 8
        TXT_DECAL = "decal_09"
    ENDIF
    IF OAI_FAC_LOUNGE = 1
        TXT_LOUNGE = "lounge_2"
    ENDIF
    IF OAI_FAC_LOUNGE = 2
        TXT_LOUNGE = "lounge_3"
    ENDIF
    IF OAI_FAC_SLEEP = 1
        TXT_SLEEP = "sleep_2"
    ENDIF
    IF OAI_FAC_SLEEP = 2
        TXT_SLEEP = "sleep_3"
    ENDIF
    OAI_MENU_ROW2(0, "Decal", TXT_DECAL, 3)
    OAI_ROW_BIN(1, "Orbital Cannon", "OFF", "ON", OAI_FAC_CANNON)
    OAI_MENU_ROW2(2, "Lounge", TXT_LOUNGE, 3)
    OAI_MENU_ROW2(3, "Sleeping", TXT_SLEEP, 3)
ENDPROC

PROC OAI_DRAW_BIZ()
    OAI_MENU_PANEL2("MC Businesses", 5)
    OAI_ROW_NAV(0, "Meth Lab")
    OAI_ROW_NAV(1, "Weed Farm")
    OAI_ROW_NAV(2, "Cocaine Lockup")
    OAI_ROW_NAV(3, "Counterfeit Cash")
    OAI_ROW_NAV(4, "Document Forgery")
ENDPROC

PROC OAI_DRAW_METH()
    OAI_MENU_PANEL2("Meth Lab", 3)
    OAI_ROW_BIN(0, "Equipment", "OFF", "ON", OAI_BIZ_METH_EQUIP)
    OAI_ROW_BIN(1, "Security", "OFF", "ON", OAI_BIZ_METH_SEC)
    OAI_ROW_BIN(2, "Production", "OFF", "ON", OAI_BIZ_METH_PROD)
ENDPROC

PROC OAI_DRAW_WEED()
    STRING TXT_STAGE = "Small"
    OAI_MENU_PANEL2("Weed Farm", 6)
    IF OAI_BIZ_WEED_STAGE = 1
        TXT_STAGE = "Medium"
    ENDIF
    IF OAI_BIZ_WEED_STAGE = 2
        TXT_STAGE = "Full"
    ENDIF
    OAI_ROW_BIN(0, "Equipment", "OFF", "ON", OAI_BIZ_WEED_EQUIP)
    OAI_ROW_BIN(1, "Security", "OFF", "ON", OAI_BIZ_WEED_SEC)
    OAI_ROW_BIN(2, "Production", "OFF", "ON", OAI_BIZ_WEED_PROD)
    OAI_MENU_ROW2(3, "Plant Stage", TXT_STAGE, 3)
    OAI_ROW_BIN(4, "Lights", "OFF", "ON", OAI_BIZ_WEED_LIGHT)
    OAI_ROW_BIN(5, "Hose", "OFF", "ON", OAI_BIZ_WEED_HOSE)
ENDPROC

PROC OAI_DRAW_COKE()
    STRING TXT_CUT = "Cut 1"
    OAI_MENU_PANEL2("Cocaine Lockup", 3)
    IF OAI_BIZ_COKE_CUT = 1
        TXT_CUT = "Cut 2"
    ENDIF
    IF OAI_BIZ_COKE_CUT = 2
        TXT_CUT = "Cut 3"
    ENDIF
    IF OAI_BIZ_COKE_CUT = 3
        TXT_CUT = "Cut 4"
    ENDIF
    IF OAI_BIZ_COKE_CUT = 4
        TXT_CUT = "Cut 5"
    ENDIF
    OAI_ROW_BIN(0, "Equipment", "OFF", "ON", OAI_BIZ_COKE_EQUIP)
    OAI_ROW_BIN(1, "Security", "OFF", "ON", OAI_BIZ_COKE_SEC)
    OAI_MENU_ROW2(2, "Coke Cut", TXT_CUT, 3)
ENDPROC

PROC OAI_DRAW_CASH()
    STRING TXT_PILE = "10s"
    OAI_MENU_PANEL2("Counterfeit Cash", 3)
    IF OAI_BIZ_CASH_PILE = 1
        TXT_PILE = "20s"
    ENDIF
    IF OAI_BIZ_CASH_PILE = 2
        TXT_PILE = "100s"
    ENDIF
    OAI_ROW_BIN(0, "Equipment", "OFF", "ON", OAI_BIZ_CASH_EQUIP)
    OAI_ROW_BIN(1, "Security", "OFF", "ON", OAI_BIZ_CASH_SEC)
    OAI_MENU_ROW2(2, "Cash Piles", TXT_PILE, 3)
ENDPROC

PROC OAI_DRAW_DOC()
    OAI_MENU_PANEL2("Document Forgery", 4)
    OAI_ROW_BIN(0, "Equipment", "OFF", "ON", OAI_BIZ_DOC_EQUIP)
    OAI_ROW_BIN(1, "Security", "OFF", "ON", OAI_BIZ_DOC_SEC)
    OAI_ROW_BIN(2, "Production", "OFF", "ON", OAI_BIZ_DOC_PROD)
    OAI_ROW_BIN(3, "Interior", "Basic", "Upgrade", OAI_BIZ_DOC_INT)
ENDPROC

PROC OAI_DRAW_BLIPS()
    OAI_MENU_PANEL2("Blips", 14)
    OAI_ROW_TOGGLE(0, "Casino Blips", OAI_BLIP_CASINO)
    OAI_ROW_TOGGLE(1, "Arcade Blips", OAI_BLIP_ARCADE)
    OAI_ROW_TOGGLE(2, "Facility Blips", OAI_BLIP_FACILITY)
    OAI_ROW_TOGGLE(3, "Bunker Blips", OAI_BLIP_BUNKER)
    OAI_ROW_TOGGLE(4, "Nightclub Blips", OAI_BLIP_NCLUB)
    OAI_ROW_TOGGLE(5, "Apartment Blips", OAI_BLIP_APARTMENT)
    OAI_ROW_TOGGLE(6, "Biker Blips", OAI_BLIP_BIKER)
    OAI_ROW_TOGGLE(7, "Executive Blips", OAI_BLIP_EXECUTIVE)
    OAI_ROW_TOGGLE(8, "Import/Export Blips", OAI_BLIP_IMPORTEXPORT)
    OAI_ROW_TOGGLE(9, "Heist Blips", OAI_BLIP_HEIST)
    OAI_ROW_TOGGLE(10, "Lowrider Blips", OAI_BLIP_LOWRIDER)
    OAI_ROW_TOGGLE(11, "Security Blips", OAI_BLIP_SECURITY)
    OAI_ROW_TOGGLE(12, "Arena Blips", OAI_BLIP_ARENA)
    OAI_ROW_TOGGLE(13, "Story Blips", OAI_BLIP_STORY)
ENDPROC

PROC OAI_MENU_DRAW()
    SWITCH OAI_MENU_PAGE
        CASE 0
            OAI_DRAW_MAIN()
        BREAK
        CASE 1
            OAI_DRAW_INTERIORS()
        BREAK
        CASE 2
            OAI_DRAW_CUSTOMIZE()
        BREAK
        CASE 3
            OAI_DRAW_FACILITY()
        BREAK
        CASE 4
            OAI_DRAW_BIZ()
        BREAK
        CASE 5
            OAI_DRAW_METH()
        BREAK
        CASE 6
            OAI_DRAW_WEED()
        BREAK
        CASE 7
            OAI_DRAW_COKE()
        BREAK
        CASE 8
            OAI_DRAW_CASH()
        BREAK
        CASE 9
            OAI_DRAW_DOC()
        BREAK
        CASE 10
            OAI_DRAW_BLIPS()
        BREAK
    ENDSWITCH
ENDPROC

// ---------- Central input (mgmenu PROCESS_MENU_DIRECTION_INPUT pattern) ----------
PROC OAI_MENU_INPUT()
    INT now = GET_GAME_TIMER()
    INT count = OAI_PAGE_COUNT()
    // Up - just pressed, then held-repeat (280ms initial, 70ms repeat)
    IF IS_CONTROL_JUST_PRESSED(FRONTEND_CONTROL, INPUT_FRONTEND_UP)
        OAI_MENU_SEL = OAI_MENU_SEL - 1
        IF OAI_MENU_SEL < 0
            OAI_MENU_SEL = count - 1
        ENDIF
        OAI_MENU_REP_UP = now + 280
    ENDIF
    IF IS_CONTROL_PRESSED(FRONTEND_CONTROL, INPUT_FRONTEND_UP) AND now >= OAI_MENU_REP_UP
        OAI_MENU_SEL = OAI_MENU_SEL - 1
        IF OAI_MENU_SEL < 0
            OAI_MENU_SEL = count - 1
        ENDIF
        OAI_MENU_REP_UP = now + 70
    ENDIF
    // Down
    IF IS_CONTROL_JUST_PRESSED(FRONTEND_CONTROL, INPUT_FRONTEND_DOWN)
        OAI_MENU_SEL = OAI_MENU_SEL + 1
        IF OAI_MENU_SEL >= count
            OAI_MENU_SEL = 0
        ENDIF
        OAI_MENU_REP_DOWN = now + 280
    ENDIF
    IF IS_CONTROL_PRESSED(FRONTEND_CONTROL, INPUT_FRONTEND_DOWN) AND now >= OAI_MENU_REP_DOWN
        OAI_MENU_SEL = OAI_MENU_SEL + 1
        IF OAI_MENU_SEL >= count
            OAI_MENU_SEL = 0
        ENDIF
        OAI_MENU_REP_DOWN = now + 70
    ENDIF
    // Left - adjust selector rows
    IF IS_CONTROL_JUST_PRESSED(FRONTEND_CONTROL, INPUT_FRONTEND_LEFT)
        OAI_PAGE_ADJUST(-1)
        OAI_MENU_REP_L = now + 280
    ENDIF
    IF IS_CONTROL_PRESSED(FRONTEND_CONTROL, INPUT_FRONTEND_LEFT) AND now >= OAI_MENU_REP_L
        OAI_PAGE_ADJUST(-1)
        OAI_MENU_REP_L = now + 70
    ENDIF
    // Right
    IF IS_CONTROL_JUST_PRESSED(FRONTEND_CONTROL, INPUT_FRONTEND_RIGHT)
        OAI_PAGE_ADJUST(1)
        OAI_MENU_REP_R = now + 280
    ENDIF
    IF IS_CONTROL_PRESSED(FRONTEND_CONTROL, INPUT_FRONTEND_RIGHT) AND now >= OAI_MENU_REP_R
        OAI_PAGE_ADJUST(1)
        OAI_MENU_REP_R = now + 70
    ENDIF
    // Accept - the ONLY accept decision point in the menu
    IF IS_CONTROL_JUST_PRESSED(FRONTEND_CONTROL, INPUT_FRONTEND_ACCEPT)
        OAI_PAGE_ACCEPT()
    ENDIF
    // Back
    IF IS_CONTROL_JUST_PRESSED(FRONTEND_CONTROL, INPUT_FRONTEND_CANCEL)
        OAI_MENU_BACK()
    ENDIF
    // Scroll window follows the cursor (10 visible rows)
    IF OAI_MENU_SEL < OAI_MENU_SCROLL
        OAI_MENU_SCROLL = OAI_MENU_SEL
    ENDIF
    IF OAI_MENU_SEL > OAI_MENU_SCROLL + 9
        OAI_MENU_SCROLL = OAI_MENU_SEL - 9
    ENDIF
ENDPROC

// ---------- Menu tick ----------
PROC OAI_MENU_TICK()
    IF IS_CONTROL_PRESSED(FRONTEND_CONTROL, INPUT_FRONTEND_LB) AND IS_CONTROL_PRESSED(FRONTEND_CONTROL, INPUT_FRONTEND_RB) AND IS_CONTROL_JUST_PRESSED(FRONTEND_CONTROL, INPUT_FRONTEND_Y)
        IF GET_GAME_TIMER() > OAI_MENU_TOGGLE_CD
            OAI_MENU_TOGGLE_CD = GET_GAME_TIMER() + 500
            IF OAI_MENU_OPEN = TRUE
                OAI_MENU_OPEN = FALSE
            ELSE
                OAI_MENU_OPEN = TRUE
                OAI_MENU_GOTO(0)
            ENDIF
        ENDIF
    ENDIF
    IF OAI_MENU_OPEN = FALSE
        EXIT
    ENDIF
    DISABLE_CONTROL_ACTION(PLAYER_CONTROL, INPUT_PHONE, TRUE)
    DISABLE_CONTROL_ACTION(PLAYER_CONTROL, INPUT_CELLPHONE_UP, TRUE)
    OAI_MENU_INPUT()
    OAI_MENU_DRAW()
ENDPROC
