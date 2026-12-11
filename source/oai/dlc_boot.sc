// OAI DLC boot loads -- curated DLC interiors, loaded once at boot.
// No conflicts with the InteriorsV set (verified: zero IPL overlap).
PROC OAI_DLC_BOOT()
    // Aircraft Carrier
    REQUEST_IPL("hei_carrier")
    REQUEST_IPL("hei_carrier_int5")
    REQUEST_IPL("hei_carrier_int6")
    REQUEST_IPL("hei_carrier_int3")
    REQUEST_IPL("hei_carrier_int2")
    REQUEST_IPL("hei_carrier_int1")
    REQUEST_IPL("hei_carrier_int4")
    // Heist Yacht
    REQUEST_IPL("hei_yacht_heist")
    REQUEST_IPL("hei_yacht_heist_lodlights")
    REQUEST_IPL("hei_yacht_heist_bar")
    REQUEST_IPL("hei_yacht_heist_bedrm")
    REQUEST_IPL("hei_yacht_heist_bridge")
    REQUEST_IPL("hei_yacht_heist_enginrm")
    REQUEST_IPL("hei_yacht_heist_lounge")
    // Gunrunning Yacht
    REQUEST_IPL("gr_heist_yacht2")
    REQUEST_IPL("gr_heist_yacht2_bar")
    REQUEST_IPL("gr_heist_yacht2_bedrm")
    REQUEST_IPL("gr_heist_yacht2_bridge")
    REQUEST_IPL("gr_heist_yacht2_enginrm")
    REQUEST_IPL("gr_heist_yacht2_lounge")
    // Biker Clubhouse 1
    REQUEST_IPL("bkr_biker_interior_placement_interior_0_biker_dlc_int_01_milo_")
    // Biker Clubhouse 2
    REQUEST_IPL("bkr_biker_interior_placement_interior_1_biker_dlc_int_02_milo_")
    // Lost MC Safehouse
    REQUEST_IPL("bkr_bi_hw1_13_int")
    // Biker Meth Lab
    REQUEST_IPL("bkr_biker_interior_placement_interior_2_biker_dlc_int_ware01_milo_")
    // Biker Weed Farm
    REQUEST_IPL("bkr_biker_interior_placement_interior_3_biker_dlc_int_ware02_milo_")
    // Biker Cocaine Lockup
    REQUEST_IPL("bkr_biker_interior_placement_interior_4_biker_dlc_int_ware03_milo_")
    // Biker Counterfeit Cash
    REQUEST_IPL("bkr_biker_interior_placement_interior_5_biker_dlc_int_ware04_milo_")
    // Biker Document Forgery
    REQUEST_IPL("bkr_biker_interior_placement_interior_6_biker_dlc_int_ware05_milo_")
    // Casino - ONLY base IPL at boot. Rest gated on mpvinewood (see OAI_DLC_TICK)
    REQUEST_IPL("vw_casino_main")
    // High Life Apartments (mpapartment / dlc_high_life) - 6 interiors
    REQUEST_IPL("mpbusiness_int_placement_interior_v_mp_apt_h_01_milo_")
    REQUEST_IPL("mpbusiness_int_placement_interior_v_mp_apt_h_01_milo__1")
    REQUEST_IPL("mpbusiness_int_placement_interior_v_mp_apt_h_01_milo__2")
    REQUEST_IPL("mpbusiness_int_placement_interior_v_mp_apt_h_01_milo__3")
    REQUEST_IPL("mpbusiness_int_placement_interior_v_mp_apt_h_01_milo__4")
    REQUEST_IPL("mpbusiness_int_placement_interior_v_mp_apt_h_01_milo__5")
    // Arcade
    REQUEST_IPL("ch_int_placement_ch_interior_1_dlc_arcade_milo_")
    // Arena
    REQUEST_IPL("xs_arena_interior_vip")
    REQUEST_IPL("xs_arena_interior")
    REQUEST_IPL("xs_arena_interior_mod")
    REQUEST_IPL("xs_arena_interior_mod_2")
    REQUEST_IPL("xs_arena_banners_ipl")
    // Executive Offices (Warm) - Arcadius, Maze Bank, Lombank, Maze Bank West
    REQUEST_IPL("ex_dt1_02_office_01a")
    REQUEST_IPL("ex_dt1_11_office_01a")
    REQUEST_IPL("ex_sm_13_office_01a")
    REQUEST_IPL("ex_sm_15_office_01a")
    REQUEST_IPL("ex_sm_15_office_01a")
    // Warehouse Small
    REQUEST_IPL("ex_exec_warehouse_placement_interior_1_int_warehouse_s_dlc_milo_")
    // Warehouse Medium
    REQUEST_IPL("ex_exec_warehouse_placement_interior_0_int_warehouse_m_dlc_milo_")
    // Warehouse Large
    REQUEST_IPL("ex_exec_warehouse_placement_interior_2_int_warehouse_l_dlc_milo_")
    REQUEST_IPL("imp_impexp_interior_placement_interior_1_impexp_intwaremed_milo_")
    // Security Office
    REQUEST_IPL("sf_int_placement_sec_interior_0_dlc_office_sec_milo_")
    // Security Garage
    REQUEST_IPL("sf_int_placement_sec_interior_2_dlc_garage_sec_milo_")
    // Security Warehouse
    REQUEST_IPL("sf_int_placement_sec_interior_7_dlc_warehouse_sec_milo_")
    // Benny's Original Motor Works (mplowrider)
    REQUEST_IPL("lr_sc1_02_interior_0_supermod_int_milo_")
    // Nightclubs (mpbattle) -- one DJ extra per club
    // Nightclub - ONLY base IPL at boot. Others gated on mpbattle (see OAI_DLC_TICK)
    REQUEST_IPL("ba_int_placement_ba_interior_0_dlc_int_01_ba_milo_")
    REQUEST_IPL("ba_case0_dixon")  // Nightclub 1 DJ (Dixon)
    REQUEST_IPL("ba_case1_madonna")  // Nightclub 2 DJ (Madonna)
    REQUEST_IPL("ba_case2_solomun")  // Nightclub 3 DJ (Solomun)
    // Misc DLC spots
    REQUEST_IPL("crashed_cargoplane")  // Crashed Cargoplane
    REQUEST_IPL("farm_burnt")  // Farm burnt
    REQUEST_IPL("farm_burnt_props")  // Farm burnt props
    // Doomsday Facility
    REQUEST_IPL("xm_x17dlc_int_placement_interior_33_x17dlc_int_02_milo_")
    // Facility hatches (surface entrances)
    REQUEST_IPL("xm_hatch_01_cutscene")
    REQUEST_IPL("xm_hatch_02_cutscene")
    REQUEST_IPL("xm_hatch_03_cutscene")
    REQUEST_IPL("xm_hatch_04_cutscene")
    REQUEST_IPL("xm_hatch_06_cutscene")
    REQUEST_IPL("xm_hatch_07_cutscene")
    REQUEST_IPL("xm_hatch_08_cutscene")
    REQUEST_IPL("xm_hatch_09_cutscene")
    REQUEST_IPL("xm_hatch_10_cutscene")
    REQUEST_IPL("xm_hatch_closed")
    REQUEST_IPL("xm_siloentranceclosed_x17")
    REQUEST_IPL("xm_bunkerentrance_door")
    REQUEST_IPL("xm_hatches_terrain")
    REQUEST_IPL("xm_hatches_terrain_lod")
    // Hangar (Fort Zancudo)
    REQUEST_IPL("sm_smugdlc_interior_placement_interior_0_smugdlc_int_01_milo_")
    // Bunker - ONLY base IPL at boot. Exteriors gated on mpgunrunning (see OAI_DLC_TICK)
    REQUEST_IPL("gr_grdlc_interior_placement_interior_1_grdlc_int_02_milo_")
    // Bunker exteriors (bob74)
    REQUEST_IPL("gr_case0_bunkerclosed")
    REQUEST_IPL("gr_case1_bunkerclosed")
    REQUEST_IPL("gr_case2_bunkerclosed")
    REQUEST_IPL("gr_case3_bunkerclosed")
    REQUEST_IPL("gr_case4_bunkerclosed")
    REQUEST_IPL("gr_case5_bunkerclosed")
    REQUEST_IPL("gr_case6_bunkerclosed")
    REQUEST_IPL("gr_case7_bunkerclosed")
    REQUEST_IPL("gr_case9_bunkerclosed")
    REQUEST_IPL("gr_case10_bunkerclosed")
    REQUEST_IPL("gr_case11_bunkerclosed")
    // bob74 gtav/ - Bahama Mamas
    REQUEST_IPL("hei_sm_16_interior_v_bahama_milo_")
    // bob74 gtav/ - Pillbox Hospital
    REQUEST_IPL("rc12b_default")
    // bob74 gtav/ - Red carpet
    REQUEST_IPL("redCarpet")
    // bob74 gtav/ - UFOs
    REQUEST_IPL("ufo")
    REQUEST_IPL("ufo_eye")
    REQUEST_IPL("ufo_lod")
    // bob74 gtav/ - Graffitis
    REQUEST_IPL("ch3_rd2_bishopschickengraffiti")
    REQUEST_IPL("cs5_04_mazebillboardgraffiti")
    REQUEST_IPL("cs5_roads_ronoilgraffiti")
    // bob74 dlc_heists/ - Heist Carrier (3082.31, -4717.12, 15.26)
    REQUEST_IPL("hei_carrier")
    REQUEST_IPL("hei_carrier_int1")
    REQUEST_IPL("hei_carrier_int2")
    REQUEST_IPL("hei_carrier_int3")
    REQUEST_IPL("hei_carrier_int4")
    REQUEST_IPL("hei_carrier_int5")
    REQUEST_IPL("hei_carrier_int6")
    REQUEST_IPL("hei_carrier_lodlights")
    // bob74 dlc_import/ - CEO Garages (4 complexes x 4 IPLs)
    // CEO garages moved to tick (gated)
    // bob74 dlc_gunrunning/ - Gunrunning Yacht (-1363.724, 6734.108, 2.446)
    REQUEST_IPL("gr_heist_yacht2")
    REQUEST_IPL("gr_heist_yacht2_bar")
    REQUEST_IPL("gr_heist_yacht2_bar_lod")
    REQUEST_IPL("gr_heist_yacht2_bedrm")
    REQUEST_IPL("gr_heist_yacht2_bedrm_lod")
    REQUEST_IPL("gr_heist_yacht2_bridge")
    REQUEST_IPL("gr_heist_yacht2_bridge_lod")
    REQUEST_IPL("gr_heist_yacht2_enginrm")
    REQUEST_IPL("gr_heist_yacht2_enginrm_lod")
    REQUEST_IPL("gr_heist_yacht2_lod")
    REQUEST_IPL("gr_heist_yacht2_lounge")
    REQUEST_IPL("gr_heist_yacht2_lounge_lod")
    REQUEST_IPL("gr_heist_yacht2_slod")
    // bob74 dlc_heists/ - Heist Yacht (-2043.97, -1031.58, 11.98)
    REQUEST_IPL("hei_yacht_heist")
    REQUEST_IPL("hei_yacht_heist_bar")
    REQUEST_IPL("hei_yacht_heist_bar_lod")
    REQUEST_IPL("hei_yacht_heist_bedrm")
    REQUEST_IPL("hei_yacht_heist_bedrm_lod")
    REQUEST_IPL("hei_yacht_heist_bridge")
    REQUEST_IPL("hei_yacht_heist_bridge_lod")
    REQUEST_IPL("hei_yacht_heist_enginrm")
    REQUEST_IPL("hei_yacht_heist_enginrm_lod")
    REQUEST_IPL("hei_yacht_heist_lod")
    REQUEST_IPL("hei_yacht_heist_lounge")
    REQUEST_IPL("hei_yacht_heist_lounge_lod")
    REQUEST_IPL("hei_yacht_heist_slod")
ENDPROC

// DLC gated loading: only load full DLC IPLs if base IPL is present.
// Prevents partial loads (e.g. mpheist3 without mpvinewood) breaking exteriors.
// Arcade (mpheist3) loads independently of casino (mpvinewood).
PROC OAI_DLC_TICK()
    BLIP_INDEX cb
    BOOL aptNear = FALSE
    // Continuous check: every 300 frames, each not-yet-loaded DLC is tested.
    // IS_IPL_ACTIVE is proximity-based, so a DLC activates whenever the
    // player first gets near it - not only during a boot window.
    OAI_DLC_TIMER = OAI_DLC_TIMER + 1
    IF OAI_DLC_TIMER < 300
        EXIT
    ENDIF
    OAI_DLC_TIMER = 0
    // Casino (mpvinewood) - gate all on base IPL
    IF OAI_CASINO_LOADED = FALSE AND IS_IPL_ACTIVE("vw_casino_main")
        OAI_CASINO_LOADED = TRUE
        IF OAI_BLIP_CASINO = TRUE
            cb = ADD_BLIP_FOR_COORD(<<920.0, 50.0, 80.0>>)
            OAI_SET_BLIP_SPRITE(cb, 679)
            SET_BLIP_DISPLAY(cb, DISPLAY_BOTH)
            SET_BLIP_SCALE(cb, 1.00)
            SET_BLIP_COLOUR(cb, 0)
            SET_BLIP_AS_SHORT_RANGE(cb, TRUE)
            BEGIN_TEXT_COMMAND_SET_BLIP_NAME("STRING")
            ADD_TEXT_COMPONENT_SUBSTRING_PLAYER_NAME("Diamond Casino")
            END_TEXT_COMMAND_SET_BLIP_NAME(cb)
        ENDIF
        REQUEST_IPL("hei_dlc_windows_casino")
        REQUEST_IPL("hei_dlc_casino_aircon")
        REQUEST_IPL("vw_dlc_casino_door")
        REQUEST_IPL("hei_dlc_casino_door")
        REQUEST_IPL("vw_casino_carpark")
        REQUEST_IPL("vw_casino_garage")
        REQUEST_IPL("vw_casino_penthouse")
    ENDIF
    // Arcade (mpheist3) - INDEPENDENT of casino
    IF OAI_ARCADE_LOADED = FALSE AND IS_IPL_ACTIVE("ch_int_placement_ch_interior_1_dlc_arcade_milo_")
        OAI_ARCADE_LOADED = TRUE
        IF OAI_BLIP_ARCADE = TRUE
            cb = ADD_BLIP_FOR_COORD(<<-243.33, 6208.57, 31.94>>)
        OAI_SET_BLIP_SPRITE(cb, 740)
        SET_BLIP_DISPLAY(cb, DISPLAY_BOTH)
        SET_BLIP_SCALE(cb, 1.00)
        SET_BLIP_COLOUR(cb, 0)
        SET_BLIP_AS_SHORT_RANGE(cb, TRUE)
        BEGIN_TEXT_COMMAND_SET_BLIP_NAME("STRING")
        ADD_TEXT_COMPONENT_SUBSTRING_PLAYER_NAME("Arcade")
        END_TEXT_COMMAND_SET_BLIP_NAME(cb)
        ENDIF
    ENDIF
    // Facility (mpchristmas2017) - gate hatches on base IPL
    IF OAI_FACILITY_LOADED = FALSE AND IS_IPL_ACTIVE("xm_x17dlc_int_placement_interior_33_x17dlc_int_02_milo_")
        OAI_FACILITY_LOADED = TRUE
        IF OAI_BLIP_FACILITY = TRUE
            cb = ADD_BLIP_FOR_COORD(<<1286.924, 2846.06, 49.39>>)
            OAI_SET_BLIP_SPRITE(cb, 557)
            SET_BLIP_DISPLAY(cb, DISPLAY_BOTH)
            SET_BLIP_SCALE(cb, 1.00)
            SET_BLIP_COLOUR(cb, 0)
            SET_BLIP_AS_SHORT_RANGE(cb, TRUE)
            BEGIN_TEXT_COMMAND_SET_BLIP_NAME("STRING")
            ADD_TEXT_COMPONENT_SUBSTRING_PLAYER_NAME("Facility")
            END_TEXT_COMMAND_SET_BLIP_NAME(cb)
        ENDIF
        REQUEST_IPL("xm_hatch_01_cutscene")
        REQUEST_IPL("xm_hatch_02_cutscene")
        REQUEST_IPL("xm_hatch_03_cutscene")
        REQUEST_IPL("xm_hatch_04_cutscene")
        REQUEST_IPL("xm_hatch_06_cutscene")
        REQUEST_IPL("xm_hatch_07_cutscene")
        REQUEST_IPL("xm_hatch_08_cutscene")
        REQUEST_IPL("xm_hatch_09_cutscene")
        REQUEST_IPL("xm_hatch_10_cutscene")
        REQUEST_IPL("xm_hatch_closed")
        REQUEST_IPL("xm_siloentranceclosed_x17")
        REQUEST_IPL("xm_bunkerentrance_door")
        REQUEST_IPL("xm_hatches_terrain")
        REQUEST_IPL("xm_hatches_terrain_lod")
    ENDIF
    // Bunker (mpgunrunning) - gate exteriors on base IPL
    IF OAI_BUNKER_LOADED = FALSE AND IS_IPL_ACTIVE("gr_grdlc_interior_placement_interior_1_grdlc_int_02_milo_")
        OAI_BUNKER_LOADED = TRUE
        IF OAI_BLIP_BUNKER = TRUE
            cb = ADD_BLIP_FOR_COORD(<<-391.3216, 4363.728, 58.65862>>)
            OAI_SET_BLIP_SPRITE(cb, 557)
            SET_BLIP_DISPLAY(cb, DISPLAY_BOTH)
            SET_BLIP_SCALE(cb, 1.00)
            SET_BLIP_COLOUR(cb, 0)
            SET_BLIP_AS_SHORT_RANGE(cb, TRUE)
            BEGIN_TEXT_COMMAND_SET_BLIP_NAME("STRING")
            ADD_TEXT_COMPONENT_SUBSTRING_PLAYER_NAME("Bunker")
            END_TEXT_COMMAND_SET_BLIP_NAME(cb)
        ENDIF
        REQUEST_IPL("gr_case0_bunkerclosed")
        REQUEST_IPL("gr_case1_bunkerclosed")
        REQUEST_IPL("gr_case2_bunkerclosed")
        REQUEST_IPL("gr_case3_bunkerclosed")
        REQUEST_IPL("gr_case4_bunkerclosed")
        REQUEST_IPL("gr_case5_bunkerclosed")
        REQUEST_IPL("gr_case6_bunkerclosed")
        REQUEST_IPL("gr_case7_bunkerclosed")
        REQUEST_IPL("gr_case9_bunkerclosed")
        REQUEST_IPL("gr_case10_bunkerclosed")
        REQUEST_IPL("gr_case11_bunkerclosed")
    ENDIF
    // Nightclub (mpbattle) - gate others on base IPL
    IF OAI_NCLUB_LOADED = FALSE AND IS_IPL_ACTIVE("ba_int_placement_ba_interior_0_dlc_int_01_ba_milo_")
        OAI_NCLUB_LOADED = TRUE
        IF OAI_BLIP_NCLUB = TRUE
            cb = ADD_BLIP_FOR_COORD(<<-1604.664, -3012.583, -78.0>>)
            OAI_SET_BLIP_SPRITE(cb, 614)
            SET_BLIP_DISPLAY(cb, DISPLAY_BOTH)
            SET_BLIP_SCALE(cb, 1.00)
            SET_BLIP_COLOUR(cb, 0)
            SET_BLIP_AS_SHORT_RANGE(cb, TRUE)
            BEGIN_TEXT_COMMAND_SET_BLIP_NAME("STRING")
            ADD_TEXT_COMPONENT_SUBSTRING_PLAYER_NAME("Nightclub")
            END_TEXT_COMMAND_SET_BLIP_NAME(cb)
        ENDIF
        REQUEST_IPL("ba_int_placement_ba_interior_1_dlc_int_02_ba_milo_")
        REQUEST_IPL("ba_int_placement_ba_interior_2_dlc_int_03_ba_milo_")
    ENDIF
    // Apartments (mpapartment) - active near ANY of the 6 interiors
    IF IS_IPL_ACTIVE("mpbusiness_int_placement_interior_v_mp_apt_h_01_milo_")
        aptNear = TRUE
    ENDIF
    IF IS_IPL_ACTIVE("mpbusiness_int_placement_interior_v_mp_apt_h_01_milo__1")
        aptNear = TRUE
    ENDIF
    IF IS_IPL_ACTIVE("mpbusiness_int_placement_interior_v_mp_apt_h_01_milo__2")
        aptNear = TRUE
    ENDIF
    IF IS_IPL_ACTIVE("mpbusiness_int_placement_interior_v_mp_apt_h_01_milo__3")
        aptNear = TRUE
    ENDIF
    IF IS_IPL_ACTIVE("mpbusiness_int_placement_interior_v_mp_apt_h_01_milo__4")
        aptNear = TRUE
    ENDIF
    IF IS_IPL_ACTIVE("mpbusiness_int_placement_interior_v_mp_apt_h_01_milo__5")
        aptNear = TRUE
    ENDIF
    IF OAI_APARTMENT_LOADED = FALSE AND aptNear = TRUE
        OAI_APARTMENT_LOADED = TRUE
        IF OAI_BLIP_APARTMENT = TRUE
            cb = ADD_BLIP_FOR_COORD(<<-1462.281, -539.6276, 30.0>>)
        OAI_SET_BLIP_SPRITE(cb, 40)
        SET_BLIP_DISPLAY(cb, DISPLAY_BOTH)
        SET_BLIP_SCALE(cb, 1.00)
        SET_BLIP_COLOUR(cb, 0)
        SET_BLIP_AS_SHORT_RANGE(cb, TRUE)
        BEGIN_TEXT_COMMAND_SET_BLIP_NAME("STRING")
        ADD_TEXT_COMPONENT_SUBSTRING_PLAYER_NAME("Apartment 1")
        END_TEXT_COMMAND_SET_BLIP_NAME(cb)
        cb = ADD_BLIP_FOR_COORD(<<-914.9026, -374.8731, 30.0>>)
        OAI_SET_BLIP_SPRITE(cb, 40)
        SET_BLIP_DISPLAY(cb, DISPLAY_BOTH)
        SET_BLIP_SCALE(cb, 1.00)
        SET_BLIP_COLOUR(cb, 0)
        SET_BLIP_AS_SHORT_RANGE(cb, TRUE)
        BEGIN_TEXT_COMMAND_SET_BLIP_NAME("STRING")
        ADD_TEXT_COMPONENT_SUBSTRING_PLAYER_NAME("Apartment 2")
        END_TEXT_COMMAND_SET_BLIP_NAME(cb)
        cb = ADD_BLIP_FOR_COORD(<<-609.5669, 51.28212, 30.0>>)
        OAI_SET_BLIP_SPRITE(cb, 40)
        SET_BLIP_DISPLAY(cb, DISPLAY_BOTH)
        SET_BLIP_SCALE(cb, 1.00)
        SET_BLIP_COLOUR(cb, 0)
        SET_BLIP_AS_SHORT_RANGE(cb, TRUE)
        BEGIN_TEXT_COMMAND_SET_BLIP_NAME("STRING")
        ADD_TEXT_COMPONENT_SUBSTRING_PLAYER_NAME("Apartment 3")
        END_TEXT_COMMAND_SET_BLIP_NAME(cb)
        cb = ADD_BLIP_FOR_COORD(<<-778.5061, 331.3160, 30.0>>)
        OAI_SET_BLIP_SPRITE(cb, 40)
        SET_BLIP_DISPLAY(cb, DISPLAY_BOTH)
        SET_BLIP_SCALE(cb, 1.00)
        SET_BLIP_COLOUR(cb, 0)
        SET_BLIP_AS_SHORT_RANGE(cb, TRUE)
        BEGIN_TEXT_COMMAND_SET_BLIP_NAME("STRING")
        ADD_TEXT_COMPONENT_SUBSTRING_PLAYER_NAME("Apartment 4")
        END_TEXT_COMMAND_SET_BLIP_NAME(cb)
        cb = ADD_BLIP_FOR_COORD(<<-22.61353, -590.1432, 30.0>>)
        OAI_SET_BLIP_SPRITE(cb, 40)
        SET_BLIP_DISPLAY(cb, DISPLAY_BOTH)
        SET_BLIP_SCALE(cb, 1.00)
        SET_BLIP_COLOUR(cb, 0)
        SET_BLIP_AS_SHORT_RANGE(cb, TRUE)
        BEGIN_TEXT_COMMAND_SET_BLIP_NAME("STRING")
        ADD_TEXT_COMPONENT_SUBSTRING_PLAYER_NAME("Apartment 5")
        END_TEXT_COMMAND_SET_BLIP_NAME(cb)
        cb = ADD_BLIP_FOR_COORD(<<-609.5669, 51.28212, 30.0>>)
        OAI_SET_BLIP_SPRITE(cb, 40)
        SET_BLIP_DISPLAY(cb, DISPLAY_BOTH)
        SET_BLIP_SCALE(cb, 1.00)
        SET_BLIP_COLOUR(cb, 0)
        SET_BLIP_AS_SHORT_RANGE(cb, TRUE)
        BEGIN_TEXT_COMMAND_SET_BLIP_NAME("STRING")
        ADD_TEXT_COMPONENT_SUBSTRING_PLAYER_NAME("Apartment 6")
        END_TEXT_COMMAND_SET_BLIP_NAME(cb)
        ENDIF
    ENDIF
    // Executive (mpexecutive) - gate on base office
    IF OAI_EXECUTIVE_LOADED = FALSE AND IS_IPL_ACTIVE("ex_dt1_02_office_01a")
        OAI_EXECUTIVE_LOADED = TRUE
        REQUEST_IPL("ex_dt1_11_office_01a")
        REQUEST_IPL("ex_sm_13_office_01a")
        REQUEST_IPL("ex_sm_15_office_01a")
        REQUEST_IPL("ex_exec_warehouse_placement_interior_1_int_warehouse_s_dlc_milo_")
        REQUEST_IPL("ex_exec_warehouse_placement_interior_0_int_warehouse_m_dlc_milo_")
        REQUEST_IPL("ex_exec_warehouse_placement_interior_2_int_warehouse_l_dlc_milo_")
        IF OAI_BLIP_EXECUTIVE = TRUE
    cb = ADD_BLIP_FOR_COORD(<<-70.8, -800.4, 43.6>>)
        OAI_SET_BLIP_SPRITE(cb, 475)
        SET_BLIP_DISPLAY(cb, DISPLAY_BOTH)
        SET_BLIP_SCALE(cb, 1.00)
        SET_BLIP_COLOUR(cb, 0)
        SET_BLIP_AS_SHORT_RANGE(cb, TRUE)
        BEGIN_TEXT_COMMAND_SET_BLIP_NAME("STRING")
        ADD_TEXT_COMPONENT_SUBSTRING_PLAYER_NAME("Maze Bank Office")
        END_TEXT_COMMAND_SET_BLIP_NAME(cb)
        cb = ADD_BLIP_FOR_COORD(<<-118.3, -608.4, 35.6>>)
        OAI_SET_BLIP_SPRITE(cb, 475)
        SET_BLIP_DISPLAY(cb, DISPLAY_BOTH)
        SET_BLIP_SCALE(cb, 1.00)
        SET_BLIP_COLOUR(cb, 0)
        SET_BLIP_AS_SHORT_RANGE(cb, TRUE)
        BEGIN_TEXT_COMMAND_SET_BLIP_NAME("STRING")
        ADD_TEXT_COMPONENT_SUBSTRING_PLAYER_NAME("Arcadius Office")
        END_TEXT_COMMAND_SET_BLIP_NAME(cb)
        cb = ADD_BLIP_FOR_COORD(<<-1370.8, -503.6, 32.5>>)
        OAI_SET_BLIP_SPRITE(cb, 475)
        SET_BLIP_DISPLAY(cb, DISPLAY_BOTH)
        SET_BLIP_SCALE(cb, 1.00)
        SET_BLIP_COLOUR(cb, 0)
        SET_BLIP_AS_SHORT_RANGE(cb, TRUE)
        BEGIN_TEXT_COMMAND_SET_BLIP_NAME("STRING")
        ADD_TEXT_COMPONENT_SUBSTRING_PLAYER_NAME("Maze Bank West")
        END_TEXT_COMMAND_SET_BLIP_NAME(cb)
        cb = ADD_BLIP_FOR_COORD(<<-1582.4, -556.6, 33.9>>)
        OAI_SET_BLIP_SPRITE(cb, 475)
        SET_BLIP_DISPLAY(cb, DISPLAY_BOTH)
        SET_BLIP_SCALE(cb, 1.00)
        SET_BLIP_COLOUR(cb, 0)
        SET_BLIP_AS_SHORT_RANGE(cb, TRUE)
        BEGIN_TEXT_COMMAND_SET_BLIP_NAME("STRING")
        ADD_TEXT_COMPONENT_SUBSTRING_PLAYER_NAME("Lombank Office")
        END_TEXT_COMMAND_SET_BLIP_NAME(cb)
        cb = ADD_BLIP_FOR_COORD(<<-424.789, 185.59, 79.8>>)
        OAI_SET_BLIP_SPRITE(cb, 473)
        SET_BLIP_DISPLAY(cb, DISPLAY_BOTH)
        SET_BLIP_SCALE(cb, 1.00)
        SET_BLIP_COLOUR(cb, 0)
        SET_BLIP_AS_SHORT_RANGE(cb, TRUE)
        BEGIN_TEXT_COMMAND_SET_BLIP_NAME("STRING")
        ADD_TEXT_COMPONENT_SUBSTRING_PLAYER_NAME("Small Warehouse")
        END_TEXT_COMMAND_SET_BLIP_NAME(cb)
        cb = ADD_BLIP_FOR_COORD(<<-295.311, -1353.118, 30.31>>)
        OAI_SET_BLIP_SPRITE(cb, 473)
        SET_BLIP_DISPLAY(cb, DISPLAY_BOTH)
        SET_BLIP_SCALE(cb, 1.00)
        SET_BLIP_COLOUR(cb, 0)
        SET_BLIP_AS_SHORT_RANGE(cb, TRUE)
        BEGIN_TEXT_COMMAND_SET_BLIP_NAME("STRING")
        ADD_TEXT_COMPONENT_SUBSTRING_PLAYER_NAME("Medium Warehouse")
        END_TEXT_COMMAND_SET_BLIP_NAME(cb)
        cb = ADD_BLIP_FOR_COORD(<<-873.377, -2734.696, 12.92>>)
        OAI_SET_BLIP_SPRITE(cb, 473)
        SET_BLIP_DISPLAY(cb, DISPLAY_BOTH)
        SET_BLIP_SCALE(cb, 1.00)
        SET_BLIP_COLOUR(cb, 0)
        SET_BLIP_AS_SHORT_RANGE(cb, TRUE)
        BEGIN_TEXT_COMMAND_SET_BLIP_NAME("STRING")
        ADD_TEXT_COMPONENT_SUBSTRING_PLAYER_NAME("Large Warehouse")
        END_TEXT_COMMAND_SET_BLIP_NAME(cb)
        ENDIF
    ENDIF
    // Import/Export (mpimportexport) - gate on vehicle warehouse
    IF OAI_IMPORTEXPORT_LOADED = FALSE AND IS_IPL_ACTIVE("imp_impexp_interior_placement_interior_1_impexp_intwaremed_milo_")
        OAI_IMPORTEXPORT_LOADED = TRUE
        REQUEST_IPL("imp_impexp_interior_placement_interior_3_impexp_int_02_milo_")
        REQUEST_IPL("imp_dt1_02_cargarage_a")
        REQUEST_IPL("imp_dt1_02_modgarage")
        REQUEST_IPL("imp_dt1_11_cargarage_a")
        REQUEST_IPL("imp_dt1_11_modgarage")
        REQUEST_IPL("imp_sm_13_cargarage_a")
        REQUEST_IPL("imp_sm_13_modgarage")
        REQUEST_IPL("imp_sm_15_cargarage_a")
        REQUEST_IPL("imp_sm_15_modgarage")
        IF OAI_BLIP_IMPORTEXPORT = TRUE
    cb = ADD_BLIP_FOR_COORD(<<1211.081, -1262.385, 34.22>>)
        OAI_SET_BLIP_SPRITE(cb, 524)
        SET_BLIP_DISPLAY(cb, DISPLAY_BOTH)
        SET_BLIP_SCALE(cb, 1.00)
        SET_BLIP_COLOUR(cb, 0)
        SET_BLIP_AS_SHORT_RANGE(cb, TRUE)
        BEGIN_TEXT_COMMAND_SET_BLIP_NAME("STRING")
        ADD_TEXT_COMPONENT_SUBSTRING_PLAYER_NAME("Vehicle Warehouse")
        END_TEXT_COMMAND_SET_BLIP_NAME(cb)
        cb = ADD_BLIP_FOR_COORD(<<-118.3, -608.4, 35.6>>)
        OAI_SET_BLIP_SPRITE(cb, 357)
        SET_BLIP_DISPLAY(cb, DISPLAY_BOTH)
        SET_BLIP_SCALE(cb, 1.00)
        SET_BLIP_COLOUR(cb, 0)
        SET_BLIP_AS_SHORT_RANGE(cb, TRUE)
        BEGIN_TEXT_COMMAND_SET_BLIP_NAME("STRING")
        ADD_TEXT_COMPONENT_SUBSTRING_PLAYER_NAME("CEO Garage 1")
        END_TEXT_COMMAND_SET_BLIP_NAME(cb)
        cb = ADD_BLIP_FOR_COORD(<<-70.8, -800.4, 43.6>>)
        OAI_SET_BLIP_SPRITE(cb, 357)
        SET_BLIP_DISPLAY(cb, DISPLAY_BOTH)
        SET_BLIP_SCALE(cb, 1.00)
        SET_BLIP_COLOUR(cb, 0)
        SET_BLIP_AS_SHORT_RANGE(cb, TRUE)
        BEGIN_TEXT_COMMAND_SET_BLIP_NAME("STRING")
        ADD_TEXT_COMPONENT_SUBSTRING_PLAYER_NAME("CEO Garage 2")
        END_TEXT_COMMAND_SET_BLIP_NAME(cb)
        cb = ADD_BLIP_FOR_COORD(<<-1582.4, -556.6, 33.9>>)
        OAI_SET_BLIP_SPRITE(cb, 357)
        SET_BLIP_DISPLAY(cb, DISPLAY_BOTH)
        SET_BLIP_SCALE(cb, 1.00)
        SET_BLIP_COLOUR(cb, 0)
        SET_BLIP_AS_SHORT_RANGE(cb, TRUE)
        BEGIN_TEXT_COMMAND_SET_BLIP_NAME("STRING")
        ADD_TEXT_COMPONENT_SUBSTRING_PLAYER_NAME("CEO Garage 3")
        END_TEXT_COMMAND_SET_BLIP_NAME(cb)
        cb = ADD_BLIP_FOR_COORD(<<-1370.8, -503.6, 32.5>>)
        OAI_SET_BLIP_SPRITE(cb, 357)
        SET_BLIP_DISPLAY(cb, DISPLAY_BOTH)
        SET_BLIP_SCALE(cb, 1.00)
        SET_BLIP_COLOUR(cb, 0)
        SET_BLIP_AS_SHORT_RANGE(cb, TRUE)
        BEGIN_TEXT_COMMAND_SET_BLIP_NAME("STRING")
        ADD_TEXT_COMPONENT_SUBSTRING_PLAYER_NAME("CEO Garage 4")
        END_TEXT_COMMAND_SET_BLIP_NAME(cb)
        ENDIF
    ENDIF
    // Lowrider (mplowrider) - Benny's
    IF OAI_LOWRIDER_LOADED = FALSE AND IS_IPL_ACTIVE("lr_sc1_02_interior_0_supermod_int_milo_")
        OAI_LOWRIDER_LOADED = TRUE
        IF OAI_BLIP_LOWRIDER = TRUE
            cb = ADD_BLIP_FOR_COORD(<<-211.0, -1324.0, 30.0>>)
            OAI_SET_BLIP_SPRITE(cb, 225)
            SET_BLIP_DISPLAY(cb, DISPLAY_BOTH)
            SET_BLIP_SCALE(cb, 1.00)
            SET_BLIP_COLOUR(cb, 0)
            SET_BLIP_AS_SHORT_RANGE(cb, TRUE)
            BEGIN_TEXT_COMMAND_SET_BLIP_NAME("STRING")
            ADD_TEXT_COMPONENT_SUBSTRING_PLAYER_NAME("Benny's Original Motor Works")
            END_TEXT_COMMAND_SET_BLIP_NAME(cb)
        ENDIF
    ENDIF
    // Security (mpsecurity) - gate on office
    IF OAI_SECURITY_LOADED = FALSE AND IS_IPL_ACTIVE("sf_int_placement_sec_interior_0_dlc_office_sec_milo_")
        OAI_SECURITY_LOADED = TRUE
        REQUEST_IPL("sf_int_placement_sec_interior_2_dlc_garage_sec_milo_")
        REQUEST_IPL("sf_int_placement_sec_interior_7_dlc_warehouse_sec_milo_")
        IF OAI_BLIP_SECURITY = TRUE
            cb = ADD_BLIP_FOR_COORD(<<-1071.83, -77.96, 30.0>>)
            OAI_SET_BLIP_SPRITE(cb, 357)
            SET_BLIP_DISPLAY(cb, DISPLAY_BOTH)
            SET_BLIP_SCALE(cb, 1.00)
            SET_BLIP_COLOUR(cb, 0)
            SET_BLIP_AS_SHORT_RANGE(cb, TRUE)
            BEGIN_TEXT_COMMAND_SET_BLIP_NAME("STRING")
            ADD_TEXT_COMPONENT_SUBSTRING_PLAYER_NAME("Agency")
            END_TEXT_COMMAND_SET_BLIP_NAME(cb)
        ENDIF
    ENDIF
ENDPROC
