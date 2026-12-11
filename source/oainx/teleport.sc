// OAINX teleport tab — the same 35 locations as MG-Menu's teleport menu
// (submenus_all.sch DRAW_TP_LOCATION_ROW), same per-location handling:
// fast teleport, vehicle teleport with load-scene, IPL prep for special
// spots, North Yankton and Cayo Perico via our own toggles + island state.
// Teleport natives verified in dev_ng 2026-10-12 (streaming:78/430/435/
// 440/445, entity:881).

// ---- Teleport mechanics (mirror MG's util_teleport.sch) ----
PROC OAINX_TP_FAST(VECTOR destination)
    PED_INDEX playerPed = PLAYER_PED_ID()
    IF IS_PED_IN_ANY_VEHICLE(playerPed)
        SET_ENTITY_COORDS(GET_VEHICLE_PED_IS_IN(playerPed), destination, TRUE, TRUE, TRUE, TRUE)
    ELSE
        SET_ENTITY_COORDS(playerPed, destination, TRUE, TRUE, TRUE, TRUE)
    ENDIF
    REQUEST_COLLISION_AT_COORD(destination)
ENDPROC

// Far teleport: starts a load scene, finishes when it's loaded (or after
// 6s). Takes the player's vehicle along.
PROC OAINX_TP_LOAD(VECTOR destination, FLOAT radius)
    g_oainx_tp_dest = destination
    g_oainx_tp_time = GET_GAME_TIMER()
    g_oainx_tp_pending = TRUE
    REQUEST_COLLISION_AT_COORD(destination)
    NEW_LOAD_SCENE_START_SPHERE(destination, radius, NEWLOADSCENE_FLAG_REQUIRE_COLLISION | NEWLOADSCENE_FLAG_INTERIOR_AND_EXTERIOR)
ENDPROC

PROC OAINX_TP_TICK()
    IF NOT g_oainx_tp_pending EXIT ENDIF
    REQUEST_COLLISION_AT_COORD(g_oainx_tp_dest)
    IF IS_NEW_LOAD_SCENE_LOADED() OR GET_GAME_TIMER() > g_oainx_tp_time + 6000
        PED_INDEX playerPed = PLAYER_PED_ID()
        IF IS_PED_IN_ANY_VEHICLE(playerPed)
            SET_ENTITY_COORDS(GET_VEHICLE_PED_IS_IN(playerPed), g_oainx_tp_dest, TRUE, TRUE, TRUE, TRUE)
        ELSE
            SET_ENTITY_COORDS(playerPed, g_oainx_tp_dest, TRUE, TRUE, TRUE, TRUE)
        ENDIF
        REQUEST_COLLISION_AT_COORD(g_oainx_tp_dest)
        IF IS_NEW_LOAD_SCENE_ACTIVE()
            NEW_LOAD_SCENE_STOP()
        ENDIF
        g_oainx_tp_pending = FALSE
    ENDIF
ENDPROC

// ---- Teleport page (35 locations, MG's list verbatim) ----
PROC OAINX_DRAW_TELEPORT_PAGE()
    OAINX_PANEL_FRAME("OPEN INTERIORS", 0.534)
    MENU_TEXT(g_menu_x - 0.12, 0.198, 0.340, 255, 255, 255, "Teleport")
    INT i = 0
    WHILE i < 35
        IF i >= g_scroll AND i < g_scroll + 8
            FLOAT y = 0.268 + (TO_FLOAT(i - g_scroll) * 0.038)
            IF i = 0 OAINX_ROW(y, "Mount Chiliad", ">>", g_item = 0, 2) ENDIF
            IF i = 1 OAINX_ROW(y, "Maze Bank Tower", ">>", g_item = 1, 2) ENDIF
            IF i = 2 OAINX_ROW(y, "Los Santos Airport", ">>", g_item = 2, 2) ENDIF
            IF i = 3 OAINX_ROW(y, "Vinewood Sign", ">>", g_item = 3, 2) ENDIF
            IF i = 4 OAINX_ROW(y, "Fort Zancudo", ">>", g_item = 4, 2) ENDIF
            IF i = 5 OAINX_ROW(y, "Grove Street", ">>", g_item = 5, 2) ENDIF
            IF i = 6 OAINX_ROW(y, "Franklin's House", ">>", g_item = 6, 2) ENDIF
            IF i = 7 OAINX_ROW(y, "Michael's House", ">>", g_item = 7, 2) ENDIF
            IF i = 8 OAINX_ROW(y, "Trevor's Trailer", ">>", g_item = 8, 2) ENDIF
            IF i = 9 OAINX_ROW(y, "Lester's Warehouse", ">>", g_item = 9, 2) ENDIF
            IF i = 10 OAINX_ROW(y, "Simeon's Dealership", ">>", g_item = 10, 2) ENDIF
            IF i = 11 OAINX_ROW(y, "Hospital", ">>", g_item = 11, 2) ENDIF
            IF i = 12 OAINX_ROW(y, "Police Station", ">>", g_item = 12, 2) ENDIF
            IF i = 13 OAINX_ROW(y, "Ammu-Nation", ">>", g_item = 13, 2) ENDIF
            IF i = 14 OAINX_ROW(y, "Los Santos Customs", ">>", g_item = 14, 2) ENDIF
            IF i = 15 OAINX_ROW(y, "North Yankton", ">>", g_item = 15, 2) ENDIF
            IF i = 16 OAINX_ROW(y, "Cayo Perico", ">>", g_item = 16, 2) ENDIF
            IF i = 17 OAINX_ROW(y, "Sandy Shores Airfield", ">>", g_item = 17, 2) ENDIF
            IF i = 18 OAINX_ROW(y, "IAA Building", ">>", g_item = 18, 2) ENDIF
            IF i = 19 OAINX_ROW(y, "Mount Gordo", ">>", g_item = 19, 2) ENDIF
            IF i = 20 OAINX_ROW(y, "Diamond Casino", ">>", g_item = 20, 2) ENDIF
            IF i = 21 OAINX_ROW(y, "Humane Labs", ">>", g_item = 21, 2) ENDIF
            IF i = 22 OAINX_ROW(y, "Bolingbroke Prison", ">>", g_item = 22, 2) ENDIF
            IF i = 23 OAINX_ROW(y, "Paleto Bay", ">>", g_item = 23, 2) ENDIF
            IF i = 24 OAINX_ROW(y, "Cayo Airstrip", ">>", g_item = 24, 2) ENDIF
            IF i = 25 OAINX_ROW(y, "Cayo Main Dock", ">>", g_item = 25, 2) ENDIF
            IF i = 26 OAINX_ROW(y, "Cayo North Dock", ">>", g_item = 26, 2) ENDIF
            IF i = 27 OAINX_ROW(y, "Cayo Mansion", ">>", g_item = 27, 2) ENDIF
            IF i = 28 OAINX_ROW(y, "Cayo Beach Party", ">>", g_item = 28, 2) ENDIF
            IF i = 29 OAINX_ROW(y, "Cayo Control Tower", ">>", g_item = 29, 2) ENDIF
            IF i = 30 OAINX_ROW(y, "Salvage Yard", ">>", g_item = 30, 2) ENDIF
            IF i = 31 OAINX_ROW(y, "Darnell Bros. Chop Shop", ">>", g_item = 31, 2) ENDIF
            IF i = 32 OAINX_ROW(y, "Gunrunning Bunker", ">>", g_item = 32, 2) ENDIF
            IF i = 33 OAINX_ROW(y, "Doomsday Facility", ">>", g_item = 33, 2) ENDIF
            IF i = 34 OAINX_ROW(y, "Dignity Party Yacht", ">>", g_item = 34, 2) ENDIF
        ENDIF
        i = i + 1
    ENDWHILE
ENDPROC

// Activation mirrors MG's per-location handling (PREPARE_TELEPORT_IPL
// cases + PREPARE_CAYO_PERICO), routed through our own toggles/island
// state where we own the content.
PROC OAINX_ACT_TELEPORT()
    IF g_item = 0 OAINX_TP_FAST(<<501.7, 5604.4, 797.9>>) ENDIF
    IF g_item = 1 OAINX_TP_FAST(<<-75.0, -818.9, 326.2>>) ENDIF
    IF g_item = 2 OAINX_TP_FAST(<<-1034.6, -2733.6, 20.2>>) ENDIF
    IF g_item = 3 OAINX_TP_FAST(<<711.7, 1198.8, 348.5>>) ENDIF
    IF g_item = 4 OAINX_TP_FAST(<<-2047.4, 3132.1, 32.8>>) ENDIF
    IF g_item = 5 OAINX_TP_FAST(<<102.9, -1939.7, 20.8>>) ENDIF
    IF g_item = 6 OAINX_TP_FAST(<<-14.4, -1438.0, 31.1>>) ENDIF
    IF g_item = 7 OAINX_TP_FAST(<<-852.4, 160.0, 65.6>>) ENDIF
    IF g_item = 8
        REQUEST_IPL("TrevorsTrailer")
        OAINX_TP_LOAD(<<1975.5, 3819.6, 33.4>>, 250.0)
    ENDIF
    IF g_item = 9 OAINX_TP_FAST(<<1274.8, -1710.0, 54.8>>) ENDIF
    IF g_item = 10 OAINX_TP_FAST(<<-47.1, -1112.3, 26.4>>) ENDIF
    IF g_item = 11
        REQUEST_IPL("rc12b_hospitalinterior")
        REMOVE_IPL("rc12b_default")
        OAINX_TP_LOAD(<<-449.7, -340.7, 34.5>>, 250.0)
    ENDIF
    IF g_item = 12 OAINX_TP_FAST(<<425.1, -979.5, 30.7>>) ENDIF
    IF g_item = 13 OAINX_TP_FAST(<<-662.1, -948.5, 21.5>>) ENDIF
    IF g_item = 14 OAINX_TP_FAST(<<-365.4, -131.4, 37.9>>) ENDIF
    IF g_item = 15
        OAINX_YANKTON_ON()
        OAINX_TP_LOAD(<<5311.0, -5206.0, 83.0>>, 1200.0)
    ENDIF
    IF g_item = 16
        OAINX_CAYO_ENABLE()
        OAINX_TP_LOAD(<<5014.21, -5134.19, 2.5>>, 1400.0)
    ENDIF
    IF g_item = 17 OAINX_TP_FAST(<<1692.0, 3291.0, 41.0>>) ENDIF
    IF g_item = 18 OAINX_TP_FAST(<<-438.0, 1076.0, 327.0>>) ENDIF
    IF g_item = 19 OAINX_TP_FAST(<<-1170.0, 4927.0, 224.0>>) ENDIF
    IF g_item = 20
        REQUEST_IPL("vw_dlc_casino_door")
        OAINX_TP_FAST(<<1110.0, 220.0, -49.0>>)
    ENDIF
    IF g_item = 21 OAINX_TP_FAST(<<3615.2, 3744.7, 28.7>>) ENDIF
    IF g_item = 22 OAINX_TP_FAST(<<1690.0, 2565.0, 45.6>>) ENDIF
    IF g_item = 23 OAINX_TP_FAST(<<-119.0, 6455.0, 31.4>>) ENDIF
    IF g_item = 24
        OAINX_CAYO_ENABLE()
        OAINX_TP_LOAD(<<4439.0, -4458.0, 4.2>>, 1400.0)
    ENDIF
    IF g_item = 25
        OAINX_CAYO_ENABLE()
        OAINX_TP_LOAD(<<4964.0, -5164.0, 0.2>>, 1400.0)
    ENDIF
    IF g_item = 26
        OAINX_CAYO_ENABLE()
        OAINX_TP_LOAD(<<5040.0, -5784.0, 17.8>>, 1400.0)
    ENDIF
    IF g_item = 27
        OAINX_CAYO_ENABLE()
        OAINX_TP_LOAD(<<4990.0, -5710.0, 19.9>>, 1400.0)
    ENDIF
    IF g_item = 28
        OAINX_CAYO_ENABLE()
        OAINX_TP_LOAD(<<4902.0, -4929.0, 3.3>>, 1400.0)
    ENDIF
    IF g_item = 29
        OAINX_CAYO_ENABLE()
        OAINX_TP_LOAD(<<4441.0, -4440.0, 8.2>>, 1400.0)
    ENDIF
    IF g_item = 30 OAINX_TP_FAST(<<-424.2, -1685.8, 19.0>>) ENDIF
    IF g_item = 31 OAINX_TP_FAST(<<-81.1, -1395.3, 29.3>>) ENDIF
    IF g_item = 32
        REQUEST_IPL("xm_bunkerentrance_door")
        REQUEST_IPL("xm_hatches_terrain")
        OAINX_TP_LOAD(<<848.7, 3004.0, 45.6>>, 250.0)
    ENDIF
    IF g_item = 33 OAINX_TP_FAST(<<-1163.2, -2866.0, 13.9>>) ENDIF
    IF g_item = 34 OAINX_TP_LOAD(<<-2023.0, -1038.0, 5.0>>, 250.0) ENDIF
ENDPROC
