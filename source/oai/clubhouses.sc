// OAI entity sets -- DLC interiors need entity sets enabled
// or they're empty shells. Data from bob74_ipl.
// Runs per-frame until each interior is valid (IPLs load async).

BOOL OAI_CH1_DONE = FALSE
BOOL OAI_CH2_DONE = FALSE
BOOL OAI_METH_DONE = FALSE
BOOL OAI_WEED_DONE = FALSE
BOOL OAI_COKE_DONE = FALSE
BOOL OAI_CASH_DONE = FALSE
BOOL OAI_DOC_DONE = FALSE
BOOL OAI_FAC_DONE = FALSE
BOOL OAI_HANGAR_DONE = FALSE
BOOL OAI_PENT_DONE = FALSE
BOOL OAI_BUNKER_DONE = FALSE
BOOL OAI_NCLUB_DONE = FALSE
BOOL OAI_VEHW_DONE = FALSE
BOOL OAI_ARCADE_DONE = FALSE
BOOL OAI_CEOGARAGE_DONE = FALSE
BOOL OAI_CASMAIN_DONE = FALSE

PROC OAI_TRY_SETS(VECTOR coords, STRING s1, STRING s2, STRING s3, STRING s4, STRING s5, STRING s6)
    INTERIOR_INSTANCE_INDEX interior = GET_INTERIOR_AT_COORDS(coords)
    IF NOT IS_VALID_INTERIOR(interior)
        EXIT
    ENDIF
    PIN_INTERIOR_IN_MEMORY(interior)
    ACTIVATE_INTERIOR_ENTITY_SET(interior, s1)
    ACTIVATE_INTERIOR_ENTITY_SET(interior, s2)
    ACTIVATE_INTERIOR_ENTITY_SET(interior, s3)
    ACTIVATE_INTERIOR_ENTITY_SET(interior, s4)
    ACTIVATE_INTERIOR_ENTITY_SET(interior, s5)
    ACTIVATE_INTERIOR_ENTITY_SET(interior, s6)
    REFRESH_INTERIOR(interior)
ENDPROC

PROC OAI_APPLY_MURAL(INTERIOR_INSTANCE_INDEX interior, INT idx)
    IF idx = 0
        ACTIVATE_INTERIOR_ENTITY_SET(interior, "mural_01")
    ENDIF
    IF idx = 1
        ACTIVATE_INTERIOR_ENTITY_SET(interior, "mural_02")
    ENDIF
    IF idx = 2
        ACTIVATE_INTERIOR_ENTITY_SET(interior, "mural_03")
    ENDIF
    IF idx = 3
        ACTIVATE_INTERIOR_ENTITY_SET(interior, "mural_04")
    ENDIF
    IF idx = 4
        ACTIVATE_INTERIOR_ENTITY_SET(interior, "mural_05")
    ENDIF
    IF idx = 5
        ACTIVATE_INTERIOR_ENTITY_SET(interior, "mural_06")
    ENDIF
    IF idx = 6
        ACTIVATE_INTERIOR_ENTITY_SET(interior, "mural_07")
    ENDIF
    IF idx = 7
        ACTIVATE_INTERIOR_ENTITY_SET(interior, "mural_08")
    ENDIF
    IF idx = 8
        ACTIVATE_INTERIOR_ENTITY_SET(interior, "mural_09")
    ENDIF
ENDPROC

PROC OAI_BUNKER_TICK()
    IF OAI_BUNKER_DONE = FALSE
        IF OAI_TGL_BUNKER = TRUE
            VECTOR bpos = <<0.0, 0.0, 0.0>>
            bpos.x = -388.84
            bpos.y = 4339.80
            bpos.z = 55.17
            IF IS_VALID_INTERIOR(GET_INTERIOR_AT_COORDS(bpos))
                PIN_INTERIOR_IN_MEMORY(GET_INTERIOR_AT_COORDS(bpos))
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(bpos), "Bunker_Style_A")
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(bpos), "standard_bunker_set")
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(bpos), "standard_security_set")
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(bpos), "Office_Upgrade_set")
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(bpos), "gun_locker_upgrade")
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(bpos), "gun_range_lights")
                REFRESH_INTERIOR(GET_INTERIOR_AT_COORDS(bpos))
                OAI_BUNKER_DONE = TRUE
            ENDIF
        ENDIF
    ENDIF
ENDPROC

PROC OAI_NCLUB_TICK()
    IF OAI_NCLUB_DONE = FALSE
        IF OAI_TGL_NIGHTCLUB = TRUE
            VECTOR npos = <<0.0, 0.0, 0.0>>
            npos.x = -1569.2
            npos.y = -3017.3
            npos.z = -75.0
            IF IS_VALID_INTERIOR(GET_INTERIOR_AT_COORDS(npos))
                PIN_INTERIOR_IN_MEMORY(GET_INTERIOR_AT_COORDS(npos))
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(npos), "Int01_ba_Style01")
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(npos), "Int01_ba_clubname_01")
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(npos), "Int01_ba_bar_content")
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(npos), "Int01_ba_trad_lights")
                REFRESH_INTERIOR(GET_INTERIOR_AT_COORDS(npos))
                OAI_NCLUB_DONE = TRUE
            ENDIF
        ENDIF
    ENDIF
ENDPROC

PROC OAI_VEHW_TICK()
    IF OAI_VEHW_DONE = FALSE
            VECTOR vpos = <<0.0, 0.0, 0.0>>
            vpos.x = 994.5925
            vpos.y = -3002.594
            vpos.z = -39.64699
            IF IS_VALID_INTERIOR(GET_INTERIOR_AT_COORDS(vpos))
                PIN_INTERIOR_IN_MEMORY(GET_INTERIOR_AT_COORDS(vpos))
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(vpos), "branded_style_set")
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(vpos), "car_floor_hatch")
                REFRESH_INTERIOR(GET_INTERIOR_AT_COORDS(vpos))
                OAI_VEHW_DONE = TRUE
            ENDIF
    ENDIF
ENDPROC

PROC OAI_ARCADE_TICK()
    IF OAI_ARCADE_DONE = FALSE
      IF OAI_TGL_ARCADE = TRUE
        VECTOR apos = <<0.0, 0.0, 0.0>>
        apos.x = 2732.0
        apos.y = -380.0
        apos.z = -50.0
        IF IS_VALID_INTERIOR(GET_INTERIOR_AT_COORDS(apos))
            PIN_INTERIOR_IN_MEMORY(GET_INTERIOR_AT_COORDS(apos))
            ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(apos), "entity_set_constant_geometry")
            ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(apos), "entity_set_arcade_set_ceiling_flat")
            ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(apos), "entity_set_mural_option_05")
            ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(apos), "entity_set_floor_option_01")
            ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(apos), "entity_set_arcade_set_trophy_claw")
            ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(apos), "entity_set_arcade_set_trophy_teller")
            ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(apos), "entity_set_arcade_set_trophy_gunner")
            ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(apos), "entity_set_arcade_set_trophy_brawler")
            ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(apos), "entity_set_arcade_set_trophy_cabs")
            ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(apos), "entity_set_plushie_01")
            ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(apos), "entity_set_plushie_07")
            ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(apos), "entity_set_plushie_08")
            ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(apos), "entity_set_plushie_09")
            ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(apos), "entity_set_big_screen")
            ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(apos), "entity_set_screens")
            REFRESH_INTERIOR(GET_INTERIOR_AT_COORDS(apos))
            OAI_ARCADE_DONE = TRUE
        ENDIF
      ENDIF
    ENDIF
ENDPROC

PROC OAI_ENTITYSETS_TICK()
    STRING walls_set = "walls_01"
    STRING furn_set = "furnishings_01"
    STRING decor_set = "decorative_01"
    VECTOR tmp_1 = <<0.0, 0.0, 0.0>>
    VECTOR tmp_2 = <<0.0, 0.0, 0.0>>
    VECTOR tmp_3 = <<0.0, 0.0, 0.0>>
    VECTOR tmp_4 = <<0.0, 0.0, 0.0>>
    VECTOR tmp_5 = <<0.0, 0.0, 0.0>>
    VECTOR tmp_6 = <<0.0, 0.0, 0.0>>
    VECTOR tmp_7 = <<0.0, 0.0, 0.0>>
    VECTOR tmp_8 = <<0.0, 0.0, 0.0>>
    VECTOR tmp_9 = <<0.0, 0.0, 0.0>>
    VECTOR tmp_10 = <<0.0, 0.0, 0.0>>
    VECTOR tmp_11 = <<0.0, 0.0, 0.0>>
    tmp_1.x = 1107.04
    tmp_1.y = -3157.399
    tmp_1.z = -37.51859
    tmp_2.x = 998.4809
    tmp_2.y = -3164.711
    tmp_2.z = -38.90733
    tmp_3.x = 1009.5
    tmp_3.y = -3196.6
    tmp_3.z = -38.99682
    tmp_4.x = 1051.491
    tmp_4.y = -3196.536
    tmp_4.z = -39.14842
    tmp_5.x = 1093.6
    tmp_5.y = -3196.6
    tmp_5.z = -38.99841
    tmp_6.x = 1121.897
    tmp_6.y = -3195.338
    tmp_6.z = -40.4025
    tmp_7.x = 1165.0
    tmp_7.y = -3196.6
    tmp_7.z = -39.01306
    tmp_8.x = 345.0
    tmp_8.y = 4842.0
    tmp_8.z = -60.0
    tmp_9.x = -1267.0
    tmp_9.y = -3013.135
    tmp_9.z = -49.5
    tmp_10.x = 976.636
    tmp_10.y = 70.295
    tmp_10.z = 115.164
    tmp_11.x = 1110.20
    tmp_11.y = 216.60
    tmp_11.z = -49.45
    IF OAI_CUST_WALLS = 1
        walls_set = "walls_02"
    ENDIF
    IF OAI_CUST_FURN = 1
        furn_set = "furnishings_02"
    ENDIF
    IF OAI_CUST_DECOR = 1
        decor_set = "decorative_02"
    ENDIF
    // Clubhouse 1 (Sandy Shores)
    IF OAI_CH1_DONE = FALSE
        IF OAI_TGL_CLUBHOUSE1 = TRUE
            IF IS_VALID_INTERIOR(GET_INTERIOR_AT_COORDS(tmp_1))
                PIN_INTERIOR_IN_MEMORY(GET_INTERIOR_AT_COORDS(tmp_1))
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_1), walls_set)
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_1), furn_set)
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_1), decor_set)
                OAI_APPLY_MURAL(GET_INTERIOR_AT_COORDS(tmp_1), OAI_CUST_MURAL)
                IF OAI_CUST_GUNLOCKER = 1
                    ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_1), "gun_locker")
                ENDIF
                IF OAI_CUST_MODBOOTH = 1
                    ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_1), "mod_booth")
                ENDIF
                REFRESH_INTERIOR(GET_INTERIOR_AT_COORDS(tmp_1))
                OAI_CH1_DONE = TRUE
            ENDIF
        ENDIF
    ENDIF
    // Clubhouse 2 (Paleto Bay)
    IF OAI_CH2_DONE = FALSE
        IF OAI_TGL_CLUBHOUSE2 = TRUE
            IF IS_VALID_INTERIOR(GET_INTERIOR_AT_COORDS(tmp_2))
                PIN_INTERIOR_IN_MEMORY(GET_INTERIOR_AT_COORDS(tmp_2))
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_2), walls_set)
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_2), furn_set)
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_2), decor_set)
                OAI_APPLY_MURAL(GET_INTERIOR_AT_COORDS(tmp_2), OAI_CUST_MURAL)
                IF OAI_CUST_GUNLOCKER = 1
                    ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_2), "gun_locker")
                ENDIF
                IF OAI_CUST_MODBOOTH = 1
                    ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_2), "mod_booth")
                ENDIF
                REFRESH_INTERIOR(GET_INTERIOR_AT_COORDS(tmp_2))
                OAI_CH2_DONE = TRUE
            ENDIF
        ENDIF
    ENDIF
    // Meth Lab (customizable)
    IF OAI_TGL_METH = TRUE
        IF IS_VALID_INTERIOR(GET_INTERIOR_AT_COORDS(tmp_3))
            OAI_ORFLAG_1 = 0
            IF OAI_METH_DONE = FALSE
                OAI_ORFLAG_1 = 1
            ENDIF
            IF OAI_BIZ_DIRTY = 1
                OAI_ORFLAG_1 = 1
            ENDIF
            IF OAI_ORFLAG_1 = 1
                    DEACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_3), "meth_lab_empty")
                    DEACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_3), "meth_lab_basic")
                    DEACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_3), "meth_lab_upgrade")
                    DEACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_3), "meth_lab_setup")
                    DEACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_3), "meth_lab_security_high")
                    DEACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_3), "meth_lab_production")
                    IF OAI_BIZ_METH_EQUIP = 1
                        ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_3), "meth_lab_upgrade")
                    ENDIF
                    IF OAI_BIZ_METH_EQUIP = 0
                        ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_3), "meth_lab_basic")
                    ENDIF
                    ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_3), "meth_lab_setup")
                    IF OAI_BIZ_METH_SEC = 1
                        ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_3), "meth_lab_security_high")
                    ENDIF
                    IF OAI_BIZ_METH_PROD = 1
                        ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_3), "meth_lab_production")
                    ENDIF
                    REFRESH_INTERIOR(GET_INTERIOR_AT_COORDS(tmp_3))
            ENDIF
            OAI_METH_DONE = TRUE
        ENDIF
    ENDIF
    // Weed Farm (customizable)
    IF OAI_TGL_WEED = TRUE
        IF IS_VALID_INTERIOR(GET_INTERIOR_AT_COORDS(tmp_4))
            OAI_ORFLAG_2 = 0
            IF OAI_WEED_DONE = FALSE
                OAI_ORFLAG_2 = 1
            ENDIF
            IF OAI_BIZ_DIRTY = 1
                OAI_ORFLAG_2 = 1
            ENDIF
            IF OAI_ORFLAG_2 = 1
                    DEACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_4), "weed_standard_equip")
                    DEACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_4), "weed_upgrade_equip")
                    DEACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_4), "weed_low_security")
                    DEACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_4), "weed_security_upgrade")
                    DEACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_4), "weed_production")
                    IF OAI_BIZ_WEED_EQUIP = 1
                        ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_4), "weed_upgrade_equip")
                    ENDIF
                    IF OAI_BIZ_WEED_EQUIP = 0
                        ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_4), "weed_standard_equip")
                    ENDIF
                    IF OAI_BIZ_WEED_SEC = 1
                        ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_4), "weed_security_upgrade")
                    ENDIF
                    IF OAI_BIZ_WEED_SEC = 0
                        ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_4), "weed_low_security")
                    ENDIF
                    IF OAI_BIZ_WEED_PROD = 1
                        ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_4), "weed_production")
                    ENDIF
                    // Weed lights
                    IF OAI_BIZ_WEED_LIGHT = 1
                        ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_4), "weed_upgrade_light")
                    ENDIF
                    IF OAI_BIZ_WEED_LIGHT = 0
                        ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_4), "weed_basic_light")
                    ENDIF
                    // Weed hose
                    IF OAI_BIZ_WEED_HOSE = 1
                        ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_4), "weed_hose")
                    ENDIF
                    // Plant growth stages
                    IF OAI_BIZ_WEED_PROD = 1
                        IF OAI_BIZ_WEED_STAGE = 0
                            ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_4), "weed_growtha_stage1")
                            ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_4), "weed_growthb_stage1")
                            ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_4), "weed_growthc_stage1")
                            ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_4), "weed_growthd_stage1")
                            ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_4), "weed_growthe_stage1")
                            ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_4), "weed_growthf_stage1")
                            ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_4), "weed_growthg_stage1")
                            ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_4), "weed_growthh_stage1")
                            ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_4), "weed_growthi_stage1")
                        ENDIF
                        IF OAI_BIZ_WEED_STAGE = 1
                            ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_4), "weed_growtha_stage2")
                            ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_4), "weed_growthb_stage2")
                            ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_4), "weed_growthc_stage2")
                            ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_4), "weed_growthd_stage2")
                            ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_4), "weed_growthe_stage2")
                            ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_4), "weed_growthf_stage2")
                            ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_4), "weed_growthg_stage2")
                            ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_4), "weed_growthh_stage2")
                            ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_4), "weed_growthi_stage2")
                        ENDIF
                        IF OAI_BIZ_WEED_STAGE = 2
                            ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_4), "weed_growtha_stage3")
                            ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_4), "weed_growthb_stage3")
                            ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_4), "weed_growthc_stage3")
                            ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_4), "weed_growthd_stage3")
                            ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_4), "weed_growthe_stage3")
                            ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_4), "weed_growthf_stage3")
                            ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_4), "weed_growthg_stage3")
                            ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_4), "weed_growthh_stage3")
                            ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_4), "weed_growthi_stage3")
                        ENDIF
                    ENDIF
                    REFRESH_INTERIOR(GET_INTERIOR_AT_COORDS(tmp_4))
            ENDIF
            OAI_WEED_DONE = TRUE
        ENDIF
    ENDIF
    // Cocaine Lockup (customizable)
    IF OAI_TGL_COKE = TRUE
        IF IS_VALID_INTERIOR(GET_INTERIOR_AT_COORDS(tmp_5))
            OAI_ORFLAG_3 = 0
            IF OAI_COKE_DONE = FALSE
                OAI_ORFLAG_3 = 1
            ENDIF
            IF OAI_BIZ_DIRTY = 1
                OAI_ORFLAG_3 = 1
            ENDIF
            IF OAI_ORFLAG_3 = 1
                    DEACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_5), "set_up")
                    DEACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_5), "equipment_basic")
                    DEACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_5), "equipment_upgrade")
                    DEACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_5), "coke_press_basic")
                    DEACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_5), "coke_press_upgrade")
                    DEACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_5), "production_basic")
                    DEACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_5), "production_upgrade")
                    DEACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_5), "table_equipment")
                    DEACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_5), "table_equipment_upgrade")
                    DEACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_5), "security_low")
                    DEACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_5), "security_high")
                    ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_5), "set_up")
                    IF OAI_BIZ_COKE_EQUIP = 1
                        ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_5), "equipment_upgrade")
                        ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_5), "coke_press_upgrade")
                        ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_5), "production_upgrade")
                        ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_5), "table_equipment_upgrade")
                    ENDIF
                    IF OAI_BIZ_COKE_EQUIP = 0
                        ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_5), "equipment_basic")
                        ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_5), "coke_press_basic")
                        ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_5), "production_basic")
                        ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_5), "table_equipment")
                    ENDIF
                    IF OAI_BIZ_COKE_SEC = 1
                        ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_5), "security_high")
                    ENDIF
                    IF OAI_BIZ_COKE_SEC = 0
                        ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_5), "security_low")
                    ENDIF
                    DEACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_5), "coke_cut_01")
                    DEACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_5), "coke_cut_02")
                    DEACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_5), "coke_cut_03")
                    DEACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_5), "coke_cut_04")
                    DEACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_5), "coke_cut_05")
                    IF OAI_BIZ_COKE_CUT = 0
                        ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_5), "coke_cut_01")
                    ENDIF
                    IF OAI_BIZ_COKE_CUT = 1
                        ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_5), "coke_cut_02")
                    ENDIF
                    IF OAI_BIZ_COKE_CUT = 2
                        ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_5), "coke_cut_03")
                    ENDIF
                    IF OAI_BIZ_COKE_CUT = 3
                        ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_5), "coke_cut_04")
                    ENDIF
                    IF OAI_BIZ_COKE_CUT = 4
                        ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_5), "coke_cut_05")
                    ENDIF
                    REFRESH_INTERIOR(GET_INTERIOR_AT_COORDS(tmp_5))
            ENDIF
            OAI_COKE_DONE = TRUE
        ENDIF
    ENDIF
    // Counterfeit Cash (customizable)
    IF OAI_TGL_CASH = TRUE
        IF IS_VALID_INTERIOR(GET_INTERIOR_AT_COORDS(tmp_6))
            OAI_ORFLAG_4 = 0
            IF OAI_CASH_DONE = FALSE
                OAI_ORFLAG_4 = 1
            ENDIF
            IF OAI_BIZ_DIRTY = 1
                OAI_ORFLAG_4 = 1
            ENDIF
            IF OAI_ORFLAG_4 = 1
                    DEACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_6), "counterfeit_standard_equip_no_prod")
                    DEACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_6), "counterfeit_upgrade_equip_no_prod")
                    DEACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_6), "counterfeit_low_security")
                    DEACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_6), "counterfeit_security")
                    DEACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_6), "money_cutter")
                    DEACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_6), "counterfeit_setup")
                    DEACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_6), "dryera_open")
                    DEACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_6), "dryerb_on")
                    IF OAI_BIZ_CASH_EQUIP = 1
                        ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_6), "counterfeit_upgrade_equip_no_prod")
                    ENDIF
                    IF OAI_BIZ_CASH_EQUIP = 0
                        ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_6), "counterfeit_standard_equip_no_prod")
                    ENDIF
                    IF OAI_BIZ_CASH_SEC = 1
                        ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_6), "counterfeit_security")
                    ENDIF
                    IF OAI_BIZ_CASH_SEC = 0
                        ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_6), "counterfeit_low_security")
                    ENDIF
                    ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_6), "money_cutter")
                    ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_6), "counterfeit_setup")
                    ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_6), "dryera_open")
                    ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_6), "dryerb_on")
                    DEACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_6), "counterfeit_cashpile10a")
                    DEACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_6), "counterfeit_cashpile20a")
                    DEACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_6), "counterfeit_cashpile100a")
                    IF OAI_BIZ_CASH_PILE = 0
                        ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_6), "counterfeit_cashpile10a")
                    ENDIF
                    IF OAI_BIZ_CASH_PILE = 1
                        ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_6), "counterfeit_cashpile20a")
                    ENDIF
                    IF OAI_BIZ_CASH_PILE = 2
                        ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_6), "counterfeit_cashpile100a")
                    ENDIF
                    REFRESH_INTERIOR(GET_INTERIOR_AT_COORDS(tmp_6))
            ENDIF
            OAI_CASH_DONE = TRUE
        ENDIF
    ENDIF
    // Document Forgery (customizable)
    IF OAI_TGL_DOCS = TRUE
        IF IS_VALID_INTERIOR(GET_INTERIOR_AT_COORDS(tmp_7))
            OAI_ORFLAG_5 = 0
            IF OAI_DOC_DONE = FALSE
                OAI_ORFLAG_5 = 1
            ENDIF
            IF OAI_BIZ_DIRTY = 1
                OAI_ORFLAG_5 = 1
            ENDIF
            IF OAI_ORFLAG_5 = 1
                    DEACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_7), "interior_basic")
                    DEACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_7), "interior_upgrade")
                    DEACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_7), "equipment_basic")
                    DEACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_7), "equipment_upgrade")
                    DEACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_7), "security_low")
                    DEACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_7), "security_high")
                    DEACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_7), "production")
                    DEACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_7), "chair01")
                    DEACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_7), "chair05")
                    IF OAI_BIZ_DOC_EQUIP = 1
                        ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_7), "equipment_upgrade")
                    ENDIF
                    IF OAI_BIZ_DOC_EQUIP = 0
                        ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_7), "equipment_basic")
                    ENDIF
                    IF OAI_BIZ_DOC_INT = 1
                        ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_7), "interior_upgrade")
                    ENDIF
                    IF OAI_BIZ_DOC_INT = 0
                        ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_7), "interior_basic")
                    ENDIF
                    IF OAI_BIZ_DOC_SEC = 1
                        ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_7), "security_high")
                    ENDIF
                    IF OAI_BIZ_DOC_SEC = 0
                        ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_7), "security_low")
                    ENDIF
                    IF OAI_BIZ_DOC_PROD = 1
                        ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_7), "production")
                    ENDIF
                    ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_7), "chair01")
                    ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_7), "chair05")
                    REFRESH_INTERIOR(GET_INTERIOR_AT_COORDS(tmp_7))
            ENDIF
            OAI_DOC_DONE = TRUE
        ENDIF
    ENDIF
    OAI_BIZ_DIRTY = 0
    // Doomsday Facility (customizable)
    IF OAI_FAC_DONE = FALSE
        IF OAI_TGL_FACILITY = TRUE
            IF IS_VALID_INTERIOR(GET_INTERIOR_AT_COORDS(tmp_8))
                PIN_INTERIOR_IN_MEMORY(GET_INTERIOR_AT_COORDS(tmp_8))
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_8), "set_int_02_shell")
                // Decal
                IF OAI_FAC_DECAL = 0
                    ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_8), "set_int_02_decal_01")
                ENDIF
                IF OAI_FAC_DECAL = 1
                    ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_8), "set_int_02_decal_02")
                ENDIF
                IF OAI_FAC_DECAL = 2
                    ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_8), "set_int_02_decal_03")
                ENDIF
                IF OAI_FAC_DECAL = 3
                    ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_8), "set_int_02_decal_04")
                ENDIF
                IF OAI_FAC_DECAL = 4
                    ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_8), "set_int_02_decal_05")
                ENDIF
                IF OAI_FAC_DECAL = 5
                    ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_8), "set_int_02_decal_06")
                ENDIF
                IF OAI_FAC_DECAL = 6
                    ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_8), "set_int_02_decal_07")
                ENDIF
                IF OAI_FAC_DECAL = 7
                    ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_8), "set_int_02_decal_08")
                ENDIF
                IF OAI_FAC_DECAL = 8
                    ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_8), "set_int_02_decal_09")
                ENDIF
                // Cannon
                IF OAI_FAC_CANNON = 1
                    ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_8), "set_int_02_cannon")
                ENDIF
                IF OAI_FAC_CANNON = 0
                    ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_8), "set_int_02_no_cannon")
                ENDIF
                // Lounge
                IF OAI_FAC_LOUNGE = 0
                    ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_8), "set_int_02_lounge1")
                ENDIF
                IF OAI_FAC_LOUNGE = 1
                    ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_8), "set_int_02_lounge2")
                ENDIF
                IF OAI_FAC_LOUNGE = 2
                    ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_8), "set_int_02_lounge3")
                ENDIF
                // Sleeping
                IF OAI_FAC_SLEEP = 0
                    ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_8), "set_int_02_sleep")
                ENDIF
                IF OAI_FAC_SLEEP = 1
                    ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_8), "set_int_02_sleep2")
                ENDIF
                IF OAI_FAC_SLEEP = 2
                    ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_8), "set_int_02_sleep3")
                ENDIF
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_8), "set_int_02_security")
                // bob74 LoadDefault extras
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_8), "Set_Int_02_Parts_Avenger1")
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_8), "Set_Int_02_Parts_Avenger2")
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_8), "Set_Int_02_Parts_Avenger3")
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_8), "Set_Int_02_outfit_paramedic")
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_8), "Set_Int_02_outfit_morgue")
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_8), "Set_Int_02_outfit_serverfarm")
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_8), "Set_Int_02_outfit_iaa")
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_8), "Set_Int_02_outfit_steal_avenger")
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_8), "Set_Int_02_outfit_foundry")
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_8), "Set_Int_02_outfit_riot_van")
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_8), "Set_Int_02_outfit_stromberg")
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_8), "Set_Int_02_outfit_sub_finale")
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_8), "Set_Int_02_outfit_predator")
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_8), "Set_Int_02_outfit_khanjali")
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_8), "Set_Int_02_outfit_volatol")
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_8), "set_int_02_trophy1")
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_8), "set_int_02_trophy_iaa")
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_8), "set_int_02_trophy_sub")
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_8), "set_int_02_clutter1")
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_8), "set_int_02_clutter2")
                REFRESH_INTERIOR(GET_INTERIOR_AT_COORDS(tmp_8))
                OAI_FAC_DONE = TRUE
            ENDIF
        ENDIF
    ENDIF
    // Hangar (bob74 LoadDefault)
    IF OAI_HANGAR_DONE = FALSE
        IF OAI_TGL_HANGAR = TRUE
            IF IS_VALID_INTERIOR(GET_INTERIOR_AT_COORDS(tmp_9))
                PIN_INTERIOR_IN_MEMORY(GET_INTERIOR_AT_COORDS(tmp_9))
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_9), "set_tint_shell")
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_9), "set_crane_tint")
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_9), "set_floor_2")
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_9), "set_floor_decal_1")
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_9), "set_lighting_hangar_a")
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_9), "set_modarea")
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_9), "set_office_basic")
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_9), "set_bedroom_modern")
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_9), "set_bedroom_tint")
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_9), "set_bedroom_blinds_open")
                REFRESH_INTERIOR(GET_INTERIOR_AT_COORDS(tmp_9))
                OAI_HANGAR_DONE = TRUE
            ENDIF
        ENDIF
    ENDIF
    // Casino Penthouse (bob74 LoadDefault)
    IF OAI_PENT_DONE = FALSE
        IF OAI_TGL_CASINO = TRUE
            IF IS_VALID_INTERIOR(GET_INTERIOR_AT_COORDS(tmp_10))
                PIN_INTERIOR_IN_MEMORY(GET_INTERIOR_AT_COORDS(tmp_10))
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_10), "Set_Pent_Tint_Shell")
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_10), "Set_Pent_Pattern_01")
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_10), "Set_Pent_Spa_Bar_Open")
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_10), "Set_Pent_Media_Bar_Open")
                ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(tmp_10), "Set_Pent_Dealer")
                REFRESH_INTERIOR(GET_INTERIOR_AT_COORDS(tmp_10))
                OAI_PENT_DONE = TRUE
            ENDIF
        ENDIF
    ENDIF
    // Casino main floor (underground MLO) -- pin + activate, poll until valid
    IF OAI_CASMAIN_DONE = FALSE
        IF OAI_TGL_CASINO = TRUE
            IF IS_VALID_INTERIOR(GET_INTERIOR_AT_COORDS(tmp_11))
                PIN_INTERIOR_IN_MEMORY(GET_INTERIOR_AT_COORDS(tmp_11))
                OAI_SET_INTERIOR_ACTIVE(GET_INTERIOR_AT_COORDS(tmp_11), TRUE)
                DISABLE_INTERIOR(GET_INTERIOR_AT_COORDS(tmp_11), FALSE)
                CAP_INTERIOR(GET_INTERIOR_AT_COORDS(tmp_11), FALSE)
                REFRESH_INTERIOR(GET_INTERIOR_AT_COORDS(tmp_11))
                OAI_CASMAIN_DONE = TRUE
            ENDIF
        ENDIF
    ENDIF
ENDPROC

// CEO garages: activate entity sets for Garage1 of each complex (4 total).
// Mod shops work without sets (default floor). Garage2/3 skipped - not needed.
PROC OAI_CEOGARAGE_TICK()
    VECTOR gpos = <<0.0, 0.0, 0.0>>
    IF OAI_CEOGARAGE_DONE = TRUE
        EXIT
    ENDIF
    OAI_CEOGARAGE_DONE = TRUE
    // Garage 1 - Arcadius
    gpos.x = -191.0133
    gpos.y = -579.1428
    gpos.z = 135.0
    IF IS_VALID_INTERIOR(GET_INTERIOR_AT_COORDS(gpos))
        PIN_INTERIOR_IN_MEMORY(GET_INTERIOR_AT_COORDS(gpos))
        ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(gpos), "garage_decor_01")
        ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(gpos), "numbering_style01_n1")
        ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(gpos), "lighting_option01")
        REFRESH_INTERIOR(GET_INTERIOR_AT_COORDS(gpos))
    ENDIF
    // Garage 1 - Maze Bank West
    gpos.x = -84.2193
    gpos.y = -823.0851
    gpos.z = 221.0
    IF IS_VALID_INTERIOR(GET_INTERIOR_AT_COORDS(gpos))
        PIN_INTERIOR_IN_MEMORY(GET_INTERIOR_AT_COORDS(gpos))
        ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(gpos), "garage_decor_01")
        ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(gpos), "numbering_style01_n1")
        ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(gpos), "lighting_option01")
        REFRESH_INTERIOR(GET_INTERIOR_AT_COORDS(gpos))
    ENDIF
    // Garage 1 - Lombank
    gpos.x = -1581.1120
    gpos.y = -567.2450
    gpos.z = 85.5
    IF IS_VALID_INTERIOR(GET_INTERIOR_AT_COORDS(gpos))
        PIN_INTERIOR_IN_MEMORY(GET_INTERIOR_AT_COORDS(gpos))
        ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(gpos), "garage_decor_01")
        ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(gpos), "numbering_style01_n1")
        ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(gpos), "lighting_option01")
        REFRESH_INTERIOR(GET_INTERIOR_AT_COORDS(gpos))
    ENDIF
    // Garage 1 - La Mesa
    gpos.x = -1388.8400
    gpos.y = -478.7402
    gpos.z = 56.1
    IF IS_VALID_INTERIOR(GET_INTERIOR_AT_COORDS(gpos))
        PIN_INTERIOR_IN_MEMORY(GET_INTERIOR_AT_COORDS(gpos))
        ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(gpos), "garage_decor_01")
        ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(gpos), "numbering_style01_n1")
        ACTIVATE_INTERIOR_ENTITY_SET(GET_INTERIOR_AT_COORDS(gpos), "lighting_option01")
        REFRESH_INTERIOR(GET_INTERIOR_AT_COORDS(gpos))
    ENDIF
ENDPROC
