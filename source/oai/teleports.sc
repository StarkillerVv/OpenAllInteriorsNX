// OAI teleports -- port of InteriorsV's Teleport() helper (functions.cpp)
// as used in interiors.cpp. Walk into a marker to teleport (3s cooldown
// prevents bounce-back). Ped must be on foot.
// Ground scan: before every teleport, request collision at the destination
// and poll GET_GROUND_Z_FOR_3D_COORD until ground exists (3s timeout).
// If the destination never loads, abort instead of dropping the player
// into the void. Cooldown also applies on abort so the scan doesn't spam.
INT OAI_TP_COOLDOWN

PROC OAI_TELEPORT_DO(PED_INDEX ped, VECTOR dest, FLOAT heading)
    VECTOR qv = <<0.0, 0.0, 0.0>>
    FLOAT gz = 0.0
    INT endTime = 0
    BOOL found = FALSE
    REQUEST_COLLISION_AT_COORD(dest)
    BEGIN_TEXT_COMMAND_DISPLAY_HELP("STRING")
    ADD_TEXT_COMPONENT_SUBSTRING_PLAYER_NAME("Loading destination...")
    END_TEXT_COMMAND_DISPLAY_HELP(HELP_TEXT_SLOT_STANDARD, FALSE, TRUE, 1500)
    qv.x = dest.x
    qv.y = dest.y
    qv.z = dest.z + 5.0
    endTime = GET_GAME_TIMER() + 3000
    WHILE GET_GAME_TIMER() < endTime AND found = FALSE
        IF GET_GROUND_Z_FOR_3D_COORD(qv, gz, FALSE, FALSE)
            found = TRUE
        ENDIF
        WAIT(0)
    ENDWHILE
    IF found = FALSE
        BEGIN_TEXT_COMMAND_DISPLAY_HELP("STRING")
        ADD_TEXT_COMPONENT_SUBSTRING_PLAYER_NAME("Destination not loaded yet")
        END_TEXT_COMMAND_DISPLAY_HELP(HELP_TEXT_SLOT_STANDARD, FALSE, TRUE, 2500)
        OAI_TP_COOLDOWN = GET_GAME_TIMER() + 3000
        EXIT
    ENDIF
    DO_SCREEN_FADE_OUT(300)
    WHILE NOT IS_SCREEN_FADED_OUT()
        WAIT(0)
    ENDWHILE
    SET_ENTITY_COORDS_NO_OFFSET(ped, dest + <<0.0, 0.0, 1.0>>, FALSE, FALSE, FALSE)
    SET_ENTITY_HEADING(ped, heading)
    DO_SCREEN_FADE_IN(300)
    OAI_TP_COOLDOWN = GET_GAME_TIMER() + 3000
ENDPROC

PROC OAI_TELEPORT_POINT(VECTOR pp, PED_INDEX ped, VECTOR dest, FLOAT heading, VECTOR marker, FLOAT headingBack)
    IF VDIST(pp, marker) < 300.0
        DRAW_MARKER(MARKER_CYLINDER, marker, <<0.0, 0.0, 0.0>>, <<0.0, 0.0, 0.0>>, <<0.75, 0.75, 0.65>>, 0, 147, 255, 150, FALSE, FALSE)
    ENDIF
    IF VDIST(pp, dest) < 300.0
        DRAW_MARKER(MARKER_CYLINDER, dest, <<0.0, 0.0, 0.0>>, <<0.0, 0.0, 0.0>>, <<0.75, 0.75, 0.65>>, 0, 147, 255, 150, FALSE, FALSE)
    ENDIF
    IF GET_GAME_TIMER() < OAI_TP_COOLDOWN
        EXIT
    ENDIF
    IF VDIST(pp, marker) < 1.5 AND IS_PED_ON_FOOT(ped)
        OAI_TELEPORT_DO(ped, dest, heading)
        EXIT
    ENDIF
    IF VDIST(pp, dest) < 1.5 AND IS_PED_ON_FOOT(ped)
        OAI_TELEPORT_DO(ped, marker, headingBack)
    ENDIF
ENDPROC

PROC OAI_TELEPORT_TICK(VECTOR pp, PED_INDEX ped)
    // FIB floor 53
    OAI_TELEPORT_POINT(pp, ped, <<115.0094, -741.8607, 257.1523>>, -25.0, <<141.0533, -765.8549, 44.7520>>, 160.0)
    // FIB floor 49
    OAI_TELEPORT_POINT(pp, ped, <<136.1618, -761.7862, 241.0520>>, 160.0, <<136.1337, -761.8162, 44.7520>>, 160.0)
    // FIB floor 47
    OAI_TELEPORT_POINT(pp, ped, <<136.1340, -761.8201, 233.1521>>, 160.0, <<138.9534, -762.8441, 44.7520>>, 160.0)
    // Humane Labs elevator
    OAI_TELEPORT_POINT(pp, ped, <<3540.6599, 3675.5315, 19.9918>>, 170.0, <<3540.6272, 3675.3850, 27.1211>>, 170.0)
    // Union Depository vault
    OAI_TELEPORT_POINT(pp, ped, <<-0.1434, -705.9488, 15.1312>>, -25.0, <<10.3384, -671.1154, 32.4495>>, 0.0)
    // Solomon's office
    OAI_TELEPORT_POINT(pp, ped, <<-1002.9615, -477.8428, 49.0271>>, 120.0, <<-1011.6970, -480.1367, 38.9756>>, 120.0)
    // Morgue
    OAI_TELEPORT_POINT(pp, ped, <<247.0606, -1371.8202, 23.5378>>, 0.0, <<240.9777, -1379.1080, 32.5000>>, 0.0)
    // Motel (exterior room)
    OAI_TELEPORT_POINT(pp, ped, <<151.3630, -1007.6400, -100.0000>>, 0.0, <<1121.4703, 2641.7883, 39.1700>>, 0.0)
    // Clubhouse 1 (Sandy Shores)
    OAI_TELEPORT_POINT(pp, ped, <<1107.04, -3157.399, -37.52>>, 0.0, <<1107.04, -3157.399, 6.0>>, 0.0)
    // Clubhouse 2 (Paleto Bay)
    OAI_TELEPORT_POINT(pp, ped, <<998.48, -3164.711, -38.91>>, 0.0, <<998.48, -3164.711, 6.0>>, 0.0)
    // Meth Lab (EAI exterior)
    OAI_TELEPORT_POINT(pp, ped, <<1009.5, -3196.6, -38.99682>>, 0.0, <<202.045, 2461.467, 54.7>>, 0.0)
    // Weed Farm (EAI exterior)
    OAI_TELEPORT_POINT(pp, ped, <<1051.491, -3196.536, -39.14842>>, 0.0, <<2882.437, 4462.606, 47.3>>, 0.0)
    // Cocaine Lockup (EAI exterior)
    OAI_TELEPORT_POINT(pp, ped, <<1093.6, -3196.6, -38.99841>>, 0.0, <<-1462.01, -382.291, 37.5>>, 0.0)
    // Counterfeit Cash (EAI exterior)
    OAI_TELEPORT_POINT(pp, ped, <<1121.897, -3195.338, -40.4025>>, 0.0, <<670.8732, -2667.514, 5.2>>, 0.0)
    // Document Forgery (EAI exterior)
    OAI_TELEPORT_POINT(pp, ped, <<1165, -3196.6, -39.01306>>, 0.0, <<300.1986, -759.1166, 28.5>>, 0.0)
    // Smugglers Run Hangar (EAI)
    OAI_TELEPORT_POINT(pp, ped, <<-1267.0, -3013.135, -49.5>>, 0.0, <<-1394.4, -3267.2, 13.0>>, 0.0)
    // Bunker (EAI)
    IF OAI_BUNKER_LOADED = TRUE
        OAI_TELEPORT_POINT(pp, ped, <<-388.838, 4339.795, 55.172>>, 0.0, <<-391.3216, 4363.728, 58.65862>>, 0.0)
    ENDIF
    // Arcade (EAI)
    IF OAI_ARCADE_LOADED = TRUE
        OAI_TELEPORT_POINT(pp, ped, <<2732.0, -380.0, -50.0>>, 0.0, <<-243.33, 6208.57, 31.94>>, 0.0)
    ENDIF
    // Arena War Workshop (EAI)
    OAI_TELEPORT_POINT(pp, ped, <<216.0, 5205.0, -89.0>>, 0.0, <<-377.1033, -1876.6, 19.5>>, 0.0)
    // Arena War VIP (EAI)
    OAI_TELEPORT_POINT(pp, ped, <<2834.6, -3908.4, 139.0>>, 0.0, <<200.8, 5180.0, -89.0>>, 0.0)
    // Nightclub (EAI)
    IF OAI_NCLUB_LOADED = TRUE
        OAI_TELEPORT_POINT(pp, ped, <<-1604.664, -3012.583, -78.0>>, 0.0, <<-121.4, -1290.5, 28.5>>, 0.0)
    ENDIF
    // CEO Offices - only if mpexecutive loaded
    IF OAI_EXECUTIVE_LOADED = TRUE
        OAI_TELEPORT_POINT(pp, ped, <<-75.3, -823.6, 242.0>>, 0.0, <<-70.8, -800.4, 43.6>>, 0.0)
        OAI_TELEPORT_POINT(pp, ped, <<-140.15, -624.4, 167.8>>, 0.0, <<-118.3, -608.4, 35.6>>, 0.0)
        OAI_TELEPORT_POINT(pp, ped, <<-1388.9, -478.9, 71.5>>, 0.0, <<-1370.8, -503.6, 32.5>>, 0.0)
        OAI_TELEPORT_POINT(pp, ped, <<-1576.7, -567.08, 107.5>>, 0.0, <<-1582.4, -556.6, 33.9>>, 0.0)
    ENDIF
    // Warehouses S/M/L - only if mpexecutive loaded
    IF OAI_EXECUTIVE_LOADED = TRUE
        OAI_TELEPORT_POINT(pp, ped, <<1104.767, -3099.539, -40.0>>, 0.0, <<-424.789, 185.59, 79.8>>, 0.0)
        OAI_TELEPORT_POINT(pp, ped, <<1072.769, -3102.537, -40.0>>, 0.0, <<-295.311, -1353.118, 30.31>>, 0.0)
        OAI_TELEPORT_POINT(pp, ped, <<1027.522, -3101.361, -40.0>>, 0.0, <<-873.377, -2734.696, 12.92>>, 0.0)
    ENDIF
    // Vehicle Warehouse - only if mpimportexport loaded
    IF OAI_IMPORTEXPORT_LOADED = TRUE
        OAI_TELEPORT_POINT(pp, ped, <<969.5376, -3000.411, -48.64689>>, 0.0, <<1211.081, -1262.385, 34.22>>, 0.0)
    ENDIF
    // Casino main floor (bob74) - only if mpvinewood loaded
    IF OAI_CASINO_LOADED = TRUE
        OAI_TELEPORT_POINT(pp, ped, <<1110.20, 216.60, -49.45>>, 0.0, <<920.0, 50.0, 80.0>>, 0.0)
    ENDIF
    // High Life Apartments (bob74 dlc_high_life) - only if mpapartment loaded
    IF OAI_APARTMENT_LOADED = TRUE
        OAI_TELEPORT_POINT(pp, ped, <<-1462.281, -539.6276, 72.44434>>, 0.0, <<-1462.281, -539.6276, 30.0>>, 0.0)
        OAI_TELEPORT_POINT(pp, ped, <<-914.9026, -374.8731, 112.6748>>, 0.0, <<-914.9026, -374.8731, 30.0>>, 0.0)
        OAI_TELEPORT_POINT(pp, ped, <<-609.5669, 51.28212, 96.60023>>, 0.0, <<-609.5669, 51.28212, 30.0>>, 0.0)
        OAI_TELEPORT_POINT(pp, ped, <<-778.5061, 331.3160, 210.3972>>, 0.0, <<-778.5061, 331.3160, 30.0>>, 0.0)
        OAI_TELEPORT_POINT(pp, ped, <<-22.61353, -590.1432, 78.43091>>, 0.0, <<-22.61353, -590.1432, 30.0>>, 0.0)
        OAI_TELEPORT_POINT(pp, ped, <<-609.5669, 51.28212, -183.9808>>, 0.0, <<-609.5669, 51.28212, 30.0>>, 0.0)
    ENDIF
    // CEO Garages - only if mpimportexport loaded (markers inside offices)
    IF OAI_IMPORTEXPORT_LOADED = TRUE
        OAI_TELEPORT_POINT(pp, ped, <<-84.2193, -823.0851, 221.0>>, 0.0, <<-72.3, -823.6, 242.0>>, 0.0)
        OAI_TELEPORT_POINT(pp, ped, <<-191.0133, -579.1428, 135.0>>, 0.0, <<-137.15, -624.4, 167.8>>, 0.0)
        OAI_TELEPORT_POINT(pp, ped, <<-1388.84, -478.7402, 56.1>>, 0.0, <<-1385.9, -478.9, 71.5>>, 0.0)
        OAI_TELEPORT_POINT(pp, ped, <<-1581.112, -567.245, 85.5>>, 0.0, <<-1573.7, -567.08, 107.5>>, 0.0)
    ENDIF
    // Facility hatches (bob74 - all 9 entrances) - only if DLC loaded
    IF OAI_FACILITY_LOADED = TRUE
        OAI_TELEPORT_POINT(pp, ped, <<345.0, 4842.0, -60.0>>, 0.0, <<1286.924, 2846.06, 49.39>>, 0.0)
        OAI_TELEPORT_POINT(pp, ped, <<345.0, 4842.0, -60.0>>, 0.0, <<18.633, 2610.834, 86.0>>, 0.0)
        OAI_TELEPORT_POINT(pp, ped, <<345.0, 4842.0, -60.0>>, 0.0, <<2768.574, 3919.924, 45.82>>, 0.0)
        OAI_TELEPORT_POINT(pp, ped, <<345.0, 4842.0, -60.0>>, 0.0, <<3406.90, 5504.77, 26.28>>, 0.0)
        OAI_TELEPORT_POINT(pp, ped, <<345.0, 4842.0, -60.0>>, 0.0, <<1.90, 6832.18, 15.82>>, 0.0)
        OAI_TELEPORT_POINT(pp, ped, <<345.0, 4842.0, -60.0>>, 0.0, <<-2231.53, 2418.42, 12.18>>, 0.0)
        OAI_TELEPORT_POINT(pp, ped, <<345.0, 4842.0, -60.0>>, 0.0, <<-6.92, 3327.0, 41.63>>, 0.0)
        OAI_TELEPORT_POINT(pp, ped, <<345.0, 4842.0, -60.0>>, 0.0, <<2073.62, 1748.77, 104.51>>, 0.0)
        OAI_TELEPORT_POINT(pp, ped, <<345.0, 4842.0, -60.0>>, 0.0, <<1874.35, 284.34, 164.31>>, 0.0)
    ENDIF
ENDPROC
