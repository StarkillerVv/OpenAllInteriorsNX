// OAI -- Open All Interiors, InteriorsV logic port.
// Replicates InteriorsV's per-frame interior state machine (interiors.cpp):
// proximity-based IPL load/unload (300m), conflict guards, story-compat
// checks, door unlocks, scenario groups. All 41 INI toggles default to
// true, so every interior is managed. No menu -- just the logic, every tick.
USING "rage_builtins.sch"
USING "commands_graphics.sch"
USING "commands_entity.sch"
USING "commands_object.sch"
USING "commands_misc.sch"
USING "commands_streaming.sch"
USING "commands_dlc.sch"
USING "commands_interiors.sch"
USING "commands_task.sch"
USING "commands_pad.sch"
USING "commands_hud.sch"
USING "commands_camera.sch"
USING "commands_player.sch"
USING "oai/natives.sc"
USING "oai/menu_globals.sc"
USING "oai/interiors.sc"
USING "oai/blips.sc"
USING "oai/teleports.sc"
USING "oai/propyaw.sc"
USING "oai/dlc_boot.sc"
USING "oai/doors.sc"
USING "oai/clubhouses.sc"
USING "oai/menu.sc"

SCRIPT
    ON_ENTER_MP()
    OAI_SETUP_BLIPS()
    OAI_DLC_BOOT()
    BEGIN_TEXT_COMMAND_THEFEED_POST("STRING")
    ADD_TEXT_COMPONENT_SUBSTRING_PLAYER_NAME("Open All Interiors V0.1.5")
    END_TEXT_COMMAND_THEFEED_POST_TICKER(FALSE, TRUE)
    WHILE TRUE
        PED_INDEX ped = PLAYER_PED_ID()
        VECTOR pp = GET_ENTITY_COORDS(ped, TRUE)
        BOOL missionFlag = GET_MISSION_FLAG()
        OAI_ClintonResidence(pp)
        OAI_FranklinMansion(pp)
        OAI_MichaelHouse(pp)
        OAI_TrevorTrailer(pp)
        OAI_PremiumDeluxeMotorsport(pp)
        OAI_LesterHouse(pp)
        OAI_LesterFactory(pp)
        OAI_Lifeinvader(pp)
        OAI_FloydHouse()
        OAI_Vangelico(pp)
        OAI_MaxRenda()
        OAI_FIB(pp, missionFlag)
        OAI_Chopshop(pp)
        OAI_TequiLaLa(pp)
        OAI_FameorShame(pp)
        OAI_CluckingBell(pp)
        OAI_Foundry(pp)
        OAI_EpsilonRoom(pp)
        OAI_JanitorHouse(pp)
        OAI_ONeilRanch(pp)
        OAI_Scrapyard(pp)
        OAI_HumaneLab(pp, missionFlag)
        OAI_OmegaGarage(pp)
        OAI_BlaineCountyBank(pp)
        OAI_DignityYacht()
        OAI_ContainerShip()
        OAI_UnionDepositoryVault(pp, missionFlag)
        OAI_UnionDepositoryParking(pp)
        OAI_Slaughterhouse(pp)
        OAI_SolomonOffice(pp, missionFlag)
        OAI_Methlab(pp)
        OAI_Morgue(pp, missionFlag)
        OAI_Motel(pp, missionFlag)
        OAI_PaletoSheriffOffice(pp)
        OAI_SandySheriffOffice(pp)
        OAI_PoliceStationRooms(pp)
        OAI_YanktonSurveillance()
        OAI_PacificBankVault(pp)
        OAI_FleecaBanks(pp)
        OAI_TELEPORT_TICK(pp, ped)
        // OAI_PROPYAW_TICK(pp)  // Disabled: propyaw.sc has parse error
        OAI_DOORS_TICK()
        OAI_ENTITYSETS_TICK()
        OAI_BUNKER_TICK()
        OAI_NCLUB_TICK()
        OAI_VEHW_TICK()
        OAI_ARCADE_TICK()
        OAI_CEOGARAGE_TICK()
        OAI_DLC_TICK()
        OAI_MENU_TICK()
        // Cooperative yield: hands the frame back to the game. Never remove --
        // a script loop without WAIT hangs the game, and a script whose
        // SCRIPT block terminates crashes the game on load.
        WAIT(0)
    ENDWHILE
ENDSCRIPT
