// OAINX -- Open All Interiors NX, Slice 1: story-interior engine.
// C++ port of the SanScript OAI interiors.sc (itself a port of the
// InteriorsV interiors.cpp state machine) to ScriptHookV-NX.
// Faithful 1:1 port: same native calls, same order, same coords, IPL
// names, door hashes and entity-set names as the .sc source.
// Handlers with an OAI_*_FIRED global in the .sc fire once per
// approach and reset when the player leaves the 300m radius; the
// remaining handlers run their in/out branches every frame, exactly
// as in the .sc. DOORSTATE values from dev_ng commands_object.sch
// (DOOR_STATE_ENUM: INVALID=-1, UNLOCKED=0, LOCKED=1).

#include "script.h"

namespace {

constexpr int32_t DOORSTATE_UNLOCKED = 0;
constexpr int32_t DOORSTATE_LOCKED = 1;

// SDK Vector3 is padded (x, _padX, y, _padY, z, _padZ): NEVER
// brace-init Vector3{a, b, c}; compose field by field.
Vector3 MakeVec(float x, float y, float z) {
    Vector3 v;
    v.x = x;
    v.y = y;
    v.z = z;
    return v;
}

// .sc VDIST(pp, <<x,y,z>>) < T with T > 0  <=>  squared distance < T*T.
float DistSq(const Vector3& pp, float x, float y, float z) {
    const float dx = pp.x - x;
    const float dy = pp.y - y;
    const float dz = pp.z - z;
    return dx * dx + dy * dy + dz * dz;
}

static bool OAI_CLINTONRESIDENCE_FIRED = false;
static bool OAI_FRANKLINMANSION_FIRED = false;
static bool OAI_MICHAELHOUSE_FIRED = false;
static bool OAI_TREVORTRAILER_FIRED = false;
static bool OAI_PREMIUMDELUXEMOTORSPORT_FIRED = false;
static bool OAI_LESTERHOUSE_FIRED = false;
static bool OAI_LESTERFACTORY_FIRED = false;
static bool OAI_LIFEINVADER_FIRED = false;
static bool OAI_VANGELICO_UNLOCKED = false;
static bool OAI_OMEGAGARAGE_FIRED = false;

static void OAI_ClintonResidence(Vector3 pp) {
    if (DistSq(pp, -15.0f, -1441.0f, 31.0f) < (300.0f * 300.0f)) {
        if (OAI_CLINTONRESIDENCE_FIRED == false) {
            STREAMING::REQUEST_IPL("v_franklins");
            OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(613961892, DOORSTATE_UNLOCKED, false, false);
            OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(-1040675994, DOORSTATE_UNLOCKED, false, false);
            OAI_CLINTONRESIDENCE_FIRED = true;
        }
    } else {
        OAI_CLINTONRESIDENCE_FIRED = false;
    }
}

static void OAI_FranklinMansion(Vector3 pp) {
    if (DistSq(pp, 8.0f, 540.0f, 176.0f) < (300.0f * 300.0f)) {
        if (OAI_FRANKLINMANSION_FIRED == false) {
            Any v_franklinshouse = INTERIORS::GET_INTERIOR_AT_COORDS(MakeVec(7.3f, 531.3f, 175.9f));
            STREAMING::REQUEST_IPL("v_franklinshouse");
            if (INTERIORS::IS_VALID_INTERIOR(v_franklinshouse) && (INTERIORS::IS_INTERIOR_DISABLED(v_franklinshouse) || INTERIORS::IS_INTERIOR_CAPPED(v_franklinshouse))) {
                INTERIORS::PIN_INTERIOR_IN_MEMORY(v_franklinshouse);
                STREAMING::SET_INTERIOR_ACTIVE(v_franklinshouse, true);
                if (INTERIORS::IS_INTERIOR_DISABLED(v_franklinshouse)) {
                    INTERIORS::DISABLE_INTERIOR(v_franklinshouse, false);
                }
                if (INTERIORS::IS_INTERIOR_CAPPED(v_franklinshouse)) {
                    INTERIORS::CAP_INTERIOR(v_franklinshouse, false);
                }
            }
            INTERIORS::DEACTIVATE_INTERIOR_ENTITY_SET(v_franklinshouse, "locked");
            INTERIORS::ACTIVATE_INTERIOR_ENTITY_SET(v_franklinshouse, "unlocked");
            OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(1201219326, DOORSTATE_UNLOCKED, false, false);
            OBJECT::SET_LOCKED_UNSTREAMED_IN_DOOR_OF_TYPE(2052512905, MakeVec(18.65038f, 546.3401f, 176.3448f), false, 0.0, 0.0, 0.0);
            OAI_FRANKLINMANSION_FIRED = true;
        }
    } else {
        OAI_FRANKLINMANSION_FIRED = false;
    }
}

static void OAI_MichaelHouse(Vector3 pp) {
    if (DistSq(pp, -820.0f, 165.0f, 70.0f) < (300.0f * 300.0f)) {
        if (OAI_MICHAELHOUSE_FIRED == false) {
            Any v_michael = INTERIORS::GET_INTERIOR_AT_COORDS(MakeVec(-809.2f, 180.7f, 73.2f));
            STREAMING::REQUEST_IPL("v_michael");
            STREAMING::REQUEST_IPL("v_michael_garage");
            if (! INTERIORS::IS_INTERIOR_ENTITY_SET_ACTIVE(v_michael, "V_Michael_bed_Messy")) {
                INTERIORS::ACTIVATE_INTERIOR_ENTITY_SET(v_michael, "V_Michael_bed_tidy");
            }
            OBJECT::DOOR_SYSTEM_SET_AUTOMATIC_RATE(-1735618852, 0.75, false, false);
            OBJECT::DOOR_SYSTEM_SET_AUTOMATIC_DISTANCE(-1735618852, 15.0, false, false);
            OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(-1735618852, DOORSTATE_UNLOCKED, false, true);
            OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(-1978427516, DOORSTATE_UNLOCKED, false, false);
            OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(-2127416656, DOORSTATE_UNLOCKED, false, false);
            OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(-2097039789, DOORSTATE_UNLOCKED, false, false);
            OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(-1986583853, DOORSTATE_UNLOCKED, false, false);
            OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(698422331, DOORSTATE_UNLOCKED, false, false);
            OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(776026812, DOORSTATE_UNLOCKED, false, false);
            OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(474675599, DOORSTATE_UNLOCKED, false, false);
            OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(535076355, DOORSTATE_UNLOCKED, false, false);
            OAI_MICHAELHOUSE_FIRED = true;
        }
    } else {
        OAI_MICHAELHOUSE_FIRED = false;
    }
}

static void OAI_TrevorTrailer(Vector3 pp) {
    if (DistSq(pp, 1973.0f, 3815.0f, 34.0f) < (300.0f * 300.0f)) {
        if (OAI_TREVORTRAILER_FIRED == false) {
            if (! STREAMING::IS_IPL_ACTIVE("trevorstrailertrash")) {
                STREAMING::REMOVE_IPL("trevorstrailer");
                STREAMING::REQUEST_IPL("trevorstrailertidy");
            }
            OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(1736361794, DOORSTATE_UNLOCKED, false, false);
            OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(1113956670, DOORSTATE_UNLOCKED, false, false);
            OAI_TREVORTRAILER_FIRED = true;
        }
    } else {
        OAI_TREVORTRAILER_FIRED = false;
    }
}

static void OAI_PremiumDeluxeMotorsport(Vector3 pp) {
    if (DistSq(pp, -45.0f, -1100.0f, 27.0f) < (300.0f * 300.0f)) {
        if (OAI_PREMIUMDELUXEMOTORSPORT_FIRED == false) {
            STREAMING::REMOVE_IPL("fakeint");
            STREAMING::REMOVE_IPL("fakeint_lod");
            STREAMING::REQUEST_IPL("shr_int");
            STREAMING::REQUEST_IPL("shr_int_lod");
            Any v_carshowroom = INTERIORS::GET_INTERIOR_AT_COORDS(MakeVec(-44.0f, -1097.5f, 27.0f));
            if (INTERIORS::IS_VALID_INTERIOR(v_carshowroom) && (INTERIORS::IS_INTERIOR_DISABLED(v_carshowroom) || INTERIORS::IS_INTERIOR_CAPPED(v_carshowroom))) {
                INTERIORS::PIN_INTERIOR_IN_MEMORY(v_carshowroom);
                STREAMING::SET_INTERIOR_ACTIVE(v_carshowroom, true);
                if (INTERIORS::IS_INTERIOR_DISABLED(v_carshowroom)) {
                    INTERIORS::DISABLE_INTERIOR(v_carshowroom, false);
                }
                if (INTERIORS::IS_INTERIOR_CAPPED(v_carshowroom)) {
                    INTERIORS::CAP_INTERIOR(v_carshowroom, false);
                }
            }
            INTERIORS::DEACTIVATE_INTERIOR_ENTITY_SET(v_carshowroom, "shutter_closed");
            INTERIORS::ACTIVATE_INTERIOR_ENTITY_SET(v_carshowroom, "shutter_open");
            if (TASK::DOES_SCENARIO_GROUP_EXIST("dealership") && ! TASK::IS_SCENARIO_GROUP_ENABLED("dealership")) {
                TASK::SET_SCENARIO_GROUP_ENABLED("dealership", true);
            }
            OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(-1863079210, DOORSTATE_UNLOCKED, false, false);
            OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(1496005418, DOORSTATE_UNLOCKED, false, false);
            OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(506750037, DOORSTATE_UNLOCKED, false, false);
            OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(-293141277, DOORSTATE_UNLOCKED, false, false);
            OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(-1831288286, DOORSTATE_UNLOCKED, false, false);
        } else {
            STREAMING::REMOVE_IPL("shr_int");
            STREAMING::REMOVE_IPL("shr_int_lod");
            STREAMING::REQUEST_IPL("fakeint");
            STREAMING::REQUEST_IPL("fakeint_lod");
            OAI_PREMIUMDELUXEMOTORSPORT_FIRED = true;
        }
    } else {
        OAI_PREMIUMDELUXEMOTORSPORT_FIRED = false;
    }
}

static void OAI_LesterHouse(Vector3 pp) {
    if (DistSq(pp, 1274.0f, -1720.0f, 55.0f) < (300.0f * 300.0f)) {
        if (OAI_LESTERHOUSE_FIRED == false) {
            STREAMING::REQUEST_IPL("v_lesters");
            OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(-565026078, DOORSTATE_UNLOCKED, false, false);
        } else {
            STREAMING::REMOVE_IPL("v_lesters");
            OAI_LESTERHOUSE_FIRED = true;
        }
    } else {
        OAI_LESTERHOUSE_FIRED = false;
    }
}

static void OAI_LesterFactory(Vector3 pp) {
    if (STREAMING::IS_IPL_ACTIVE("id2_14_during1") || STREAMING::IS_IPL_ACTIVE("id2_14_during2") || STREAMING::IS_IPL_ACTIVE("id2_14_on_fire")) {
        return;
    }
    if (DistSq(pp, 717.0f, -975.0f, 25.0f) < (300.0f * 300.0f)) {
        if (OAI_LESTERFACTORY_FIRED == false) {
            STREAMING::REMOVE_IPL("id2_14_pre_no_int");
            STREAMING::REMOVE_IPL("id2_14_pre_no_int_lod");
            STREAMING::REMOVE_IPL("id2_14_post_no_int");
            STREAMING::REMOVE_IPL("id2_14_post_no_int_lod");
            STREAMING::REQUEST_IPL("id2_14_during1");
            STREAMING::REQUEST_IPL("id2_14_during1_lod");
            if (TASK::DOES_SCENARIO_GROUP_EXIST("sew_machine") && ! TASK::IS_SCENARIO_GROUP_ENABLED("sew_machine")) {
                TASK::SET_SCENARIO_GROUP_ENABLED("sew_machine", true);
            }
            OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(763780711, DOORSTATE_UNLOCKED, false, false);
            OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(-826072862, DOORSTATE_UNLOCKED, false, false);
        } else {
            STREAMING::REMOVE_IPL("id2_14_during1");
            STREAMING::REMOVE_IPL("id2_14_during1_lod");
            STREAMING::REQUEST_IPL("id2_14_pre_no_int");
            STREAMING::REQUEST_IPL("id2_14_pre_no_int_lod");
            OAI_LESTERFACTORY_FIRED = true;
        }
    } else {
        OAI_LESTERFACTORY_FIRED = false;
    }
}

static void OAI_Lifeinvader(Vector3 pp) {
    if (DistSq(pp, -1050.0f, -235.0f, 40.0f) < (300.0f * 300.0f)) {
        if (OAI_LIFEINVADER_FIRED == false) {
            STREAMING::REMOVE_IPL("facelobbyfake");
            STREAMING::REMOVE_IPL("facelobbyfake_lod");
            STREAMING::REQUEST_IPL("facelobby");
            STREAMING::REQUEST_IPL("facelobby_lod");
            OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(759145763, DOORSTATE_UNLOCKED, false, false);
            OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(-1563127729, DOORSTATE_UNLOCKED, false, false);
            OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(-84399179, DOORSTATE_UNLOCKED, false, false);
            OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(-461898059, DOORSTATE_UNLOCKED, false, false);
            OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(-1772472848, DOORSTATE_UNLOCKED, false, false);
            OBJECT::SET_LOCKED_UNSTREAMED_IN_DOOR_OF_TYPE(969847031, MakeVec(-1057.767f, -237.484f, 43.021f), false, 0.0, 0.0, 0.0);
            OBJECT::SET_LOCKED_UNSTREAMED_IN_DOOR_OF_TYPE(969847031, MakeVec(-1063.842f, -240.6464f, 43.021f), false, 0.0, 0.0, 0.0);
        } else {
            STREAMING::REQUEST_IPL("facelobbyfake");
            STREAMING::REQUEST_IPL("facelobbyfake_lod");
            STREAMING::REMOVE_IPL("facelobby");
            STREAMING::REMOVE_IPL("facelobby_lod");
            OAI_LIFEINVADER_FIRED = true;
        }
    } else {
        OAI_LIFEINVADER_FIRED = false;
    }
}

static void OAI_FloydHouse() {
    if ((STREAMING::IS_IPL_ACTIVE("vb_30_crimetape"))) {
        return;
    }
    STREAMING::REMOVE_IPL("vb_30_crimetape");
    OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(-1361617046, DOORSTATE_UNLOCKED, false, false);
}

static void OAI_Vangelico(Vector3 pp) {
    if (DistSq(pp, -630.0f, -238.0f, 38.0f) < (300.0f * 300.0f)) {
        STREAMING::REMOVE_IPL("jewel2fake");
        STREAMING::REMOVE_IPL("jewel2fake_lod");
        STREAMING::REMOVE_IPL("bh1_16_refurb");
        STREAMING::REQUEST_IPL("post_hiest_unload");
        STREAMING::REQUEST_IPL("post_hiest_unload_lod");
        if (TASK::DOES_SCENARIO_GROUP_EXIST("vangelico") && ! TASK::IS_SCENARIO_GROUP_ENABLED("vangelico")) {
            TASK::SET_SCENARIO_GROUP_ENABLED("vangelico", true);
        }
        if (OAI_VANGELICO_UNLOCKED == false) {
            OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(-1965020851, DOORSTATE_UNLOCKED, false, false);
            OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(1874948872, DOORSTATE_UNLOCKED, false, false);
            OAI_VANGELICO_UNLOCKED = true;
        }
    } else {
        STREAMING::REQUEST_IPL("jewel2fake");
        STREAMING::REQUEST_IPL("jewel2fake_lod");
        STREAMING::REMOVE_IPL("post_hiest_unload");
        STREAMING::REMOVE_IPL("post_hiest_unload_lod");
        OAI_VANGELICO_UNLOCKED = false;
    }
}

static void OAI_MaxRenda() {
    if (STREAMING::IS_IPL_ACTIVE("bh1_16_doors_shut")) {
        STREAMING::REMOVE_IPL("bh1_16_doors_shut");
        STREAMING::REQUEST_IPL("refit_unload");
        STREAMING::REQUEST_IPL("refit_unload_lod");
    }
}

static void OAI_FIB(Vector3 pp, bool missionFlag) {
    if (DistSq(pp, 106.0f, -745.0f, 46.0f) < (300.0f * 300.0f)) {
        STREAMING::REMOVE_IPL("fiblobbyfake");
        STREAMING::REMOVE_IPL("fiblobbyfake_lod");
        STREAMING::REQUEST_IPL("fiblobby");
        STREAMING::REQUEST_IPL("fiblobby_lod");
        OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(476981677, DOORSTATE_UNLOCKED, false, false);
        OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(756894459, DOORSTATE_UNLOCKED, false, false);
        OBJECT::SET_LOCKED_UNSTREAMED_IN_DOOR_OF_TYPE(-2051651622, MakeVec(127.8489f, -760.4548f, 45.90111f), false, 0.0, 0.0, 0.0);
        OBJECT::SET_LOCKED_UNSTREAMED_IN_DOOR_OF_TYPE(-1225363909, MakeVec(134.9403f, -762.9027f, 44.75291f), false, 0.0, 0.0, 0.0);
        OBJECT::SET_LOCKED_UNSTREAMED_IN_DOOR_OF_TYPE(1219957182, MakeVec(137.7594f, -763.9288f, 44.75291f), false, 0.0, 0.0, 0.0);
        OBJECT::SET_LOCKED_UNSTREAMED_IN_DOOR_OF_TYPE(-1225363909, MakeVec(127.8489f, -760.4548f, 45.90111f), false, 0.0, 0.0, 0.0);
        OBJECT::SET_LOCKED_UNSTREAMED_IN_DOOR_OF_TYPE(1219957182, MakeVec(139.1689f, -764.4418f, 44.75182f), false, 0.0, 0.0, 0.0);
    } else {
        STREAMING::REMOVE_IPL("fiblobby");
        STREAMING::REMOVE_IPL("fiblobby_lod");
        STREAMING::REQUEST_IPL("fiblobbyfake");
        STREAMING::REQUEST_IPL("fiblobbyfake_lod");
    }
    if (DistSq(pp, 135.09f, -736.37f, 248.48f) < (300.0f * 300.0f)) {
        STREAMING::REQUEST_IPL("v_fib01");
        STREAMING::REQUEST_IPL("v_fib02");
        STREAMING::REQUEST_IPL("v_fib03");
        STREAMING::REQUEST_IPL("v_fib04");
        OBJECT::SET_LOCKED_UNSTREAMED_IN_DOOR_OF_TYPE(-2051651622, MakeVec(125.179f, -759.5534f, 234.3023f), false, 0.0, 0.0, 0.0);
        OBJECT::SET_LOCKED_UNSTREAMED_IN_DOOR_OF_TYPE(-2051651622, MakeVec(125.3935f, -757.5027f, 234.3021f), false, 0.0, 0.0, 0.0);
        OBJECT::SET_LOCKED_UNSTREAMED_IN_DOOR_OF_TYPE(-2051651622, MakeVec(117.1114f, -760.746f, 234.3022f), false, 0.0, 0.0, 0.0);
        OBJECT::SET_LOCKED_UNSTREAMED_IN_DOOR_OF_TYPE(-2051651622, MakeVec(111.8105f, -749.3636f, 234.3022f), false, 0.0, 0.0, 0.0);
        OBJECT::SET_LOCKED_UNSTREAMED_IN_DOOR_OF_TYPE(-2051651622, MakeVec(111.7746f, -748.436f, 234.3021f), false, 0.0, 0.0, 0.0);
        OBJECT::SET_LOCKED_UNSTREAMED_IN_DOOR_OF_TYPE(-2051651622, MakeVec(117.9132f, -743.9565f, 234.3021f), false, 0.0, 0.0, 0.0);
        if (missionFlag) {
            return;
        }
    } else {
        if (! missionFlag) {
            STREAMING::REMOVE_IPL("v_fib01");
            STREAMING::REMOVE_IPL("v_fib02");
            STREAMING::REMOVE_IPL("v_fib04");
        }
    }
}

static void OAI_Chopshop(Vector3 pp) {
    Vector3 tmpv2 = MakeVec(0.0f, 0.0f, 0.0f);
    Object _door2 = 0;
    tmpv2.x = 0.0;
    tmpv2.y = 0.0;
    tmpv2.z = 0.0;
    if (DistSq(pp, 485.0f, -1315.0f, 30.0f) < (300.0f * 300.0f)) {
        STREAMING::REQUEST_IPL("v_chopshop");
        Any _tmpint = INTERIORS::GET_INTERIOR_AT_COORDS(MakeVec(480.5f, -1319.0f, 30.0f));
        if (INTERIORS::IS_VALID_INTERIOR(_tmpint) && (INTERIORS::IS_INTERIOR_DISABLED(_tmpint) || INTERIORS::IS_INTERIOR_CAPPED(_tmpint))) {
            INTERIORS::PIN_INTERIOR_IN_MEMORY(_tmpint);
            STREAMING::SET_INTERIOR_ACTIVE(_tmpint, true);
            if (INTERIORS::IS_INTERIOR_DISABLED(_tmpint)) {
                INTERIORS::DISABLE_INTERIOR(_tmpint, false);
            }
            if (INTERIORS::IS_INTERIOR_CAPPED(_tmpint)) {
                INTERIORS::CAP_INTERIOR(_tmpint, false);
            }
        }
        OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(-106474626, DOORSTATE_UNLOCKED, false, false);
        if (OBJECT::IS_DOOR_REGISTERED_WITH_SYSTEM(-106474626)) {
            OBJECT::REMOVE_DOOR_FROM_SYSTEM(-106474626, false);
            tmpv2.x = 484.5642;
            tmpv2.y = -1315.574;
            tmpv2.z = 30.20331;
            _door2 = OBJECT::GET_CLOSEST_OBJECT_OF_TYPE(tmpv2, 0.5, -190780785, false, false, false);
            if (ENTITY::DOES_ENTITY_EXIST(_door2)) {
                ENTITY::SET_ENTITY_AS_MISSION_ENTITY(_door2, true, true);
                ENTITY::DELETE_OBJECT(&_door2);
            }
        }
        if (! OBJECT::IS_DOOR_REGISTERED_WITH_SYSTEM(455720570)) {
            OBJECT::ADD_DOOR_TO_SYSTEM(455720570, -190780785, MakeVec(484.5642f, -1315.574f, 30.20331f), false, false, false);
            OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(455720570, DOORSTATE_UNLOCKED, false, false);
        } else {
            if (OBJECT::DOOR_SYSTEM_GET_DOOR_STATE(455720570) != DOORSTATE_UNLOCKED) {
                OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(455720570, DOORSTATE_UNLOCKED, false, false);
            }
        }
    } else {
        Any _tmpint = INTERIORS::GET_INTERIOR_AT_COORDS(MakeVec(480.5f, -1319.0f, 30.0f));
        if (INTERIORS::IS_VALID_INTERIOR(_tmpint) && ! INTERIORS::IS_INTERIOR_DISABLED(_tmpint)) {
            STREAMING::SET_INTERIOR_ACTIVE(_tmpint, false);
            INTERIORS::UNPIN_INTERIOR(_tmpint);
            INTERIORS::CAP_INTERIOR(_tmpint, true);
            INTERIORS::DISABLE_INTERIOR(_tmpint, true);
        }
        STREAMING::REMOVE_IPL("v_chopshop");
    }
}

static void OAI_TequiLaLa(Vector3 pp) {
    if (DistSq(pp, -565.0f, 277.0f, 84.0f) < (300.0f * 300.0f)) {
        STREAMING::REQUEST_IPL("v_rockclub");
        Any _tmpint = INTERIORS::GET_INTERIOR_AT_COORDS(MakeVec(-565.0f, 276.5f, 83.5f));
        if (INTERIORS::IS_VALID_INTERIOR(_tmpint) && (INTERIORS::IS_INTERIOR_DISABLED(_tmpint) || INTERIORS::IS_INTERIOR_CAPPED(_tmpint))) {
            INTERIORS::PIN_INTERIOR_IN_MEMORY(_tmpint);
            STREAMING::SET_INTERIOR_ACTIVE(_tmpint, true);
            if (INTERIORS::IS_INTERIOR_DISABLED(_tmpint)) {
                INTERIORS::DISABLE_INTERIOR(_tmpint, false);
            }
            if (INTERIORS::IS_INTERIOR_CAPPED(_tmpint)) {
                INTERIORS::CAP_INTERIOR(_tmpint, false);
            }
        }
        OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(-1716533184, DOORSTATE_UNLOCKED, false, false);
        OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(2146505927, DOORSTATE_UNLOCKED, false, false);
    } else {
        Any _tmpint = INTERIORS::GET_INTERIOR_AT_COORDS(MakeVec(-565.0f, 276.5f, 83.5f));
        if (INTERIORS::IS_VALID_INTERIOR(_tmpint) && ! INTERIORS::IS_INTERIOR_DISABLED(_tmpint)) {
            STREAMING::SET_INTERIOR_ACTIVE(_tmpint, false);
            INTERIORS::UNPIN_INTERIOR(_tmpint);
            INTERIORS::CAP_INTERIOR(_tmpint, true);
            INTERIORS::DISABLE_INTERIOR(_tmpint, true);
        }
        STREAMING::REMOVE_IPL("v_rockclub");
    }
}

static void OAI_FameorShame(Vector3 pp) {
    if (!true) {
        return;
    }
    if (DistSq(pp, -262.0f, -2021.0f, 36.0f) < (300.0f * 300.0f)) {
        STREAMING::REMOVE_IPL("sp1_10_fake_interior");
        STREAMING::REMOVE_IPL("sp1_10_fake_interior_lod");
        STREAMING::REQUEST_IPL("sp1_10_real_interior");
        STREAMING::REQUEST_IPL("sp1_10_real_interior_lod");
    } else {
        STREAMING::REMOVE_IPL("sp1_10_real_interior");
        STREAMING::REMOVE_IPL("sp1_10_real_interior_lod");
        STREAMING::REQUEST_IPL("sp1_10_fake_interior");
        STREAMING::REQUEST_IPL("sp1_10_fake_interior_lod");
    }
}

static void OAI_CluckingBell(Vector3 pp) {
    if (DistSq(pp, -71.0f, 6266.0f, 32.0f) < (300.0f * 300.0f)) {
        STREAMING::REMOVE_IPL("cs1_02_cf_offmission");
        STREAMING::REMOVE_IPL("cs1_02_cf_offmission_lod");
        STREAMING::REQUEST_IPL("cs1_02_cf_onmission1");
        STREAMING::REQUEST_IPL("cs1_02_cf_onmission1_lod");
        STREAMING::REQUEST_IPL("cs1_02_cf_onmission2");
        STREAMING::REQUEST_IPL("cs1_02_cf_onmission3");
        STREAMING::REQUEST_IPL("cs1_02_cf_onmission3_lod");
        STREAMING::REQUEST_IPL("cs1_02_cf_onmission4");
        STREAMING::REQUEST_IPL("cs1_02_cf_onmission4_lod");
        OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(-1331552374, DOORSTATE_UNLOCKED, false, false);
    } else {
        STREAMING::REMOVE_IPL("cs1_02_cf_onmission1");
        STREAMING::REMOVE_IPL("cs1_02_cf_onmission1_lod");
        STREAMING::REMOVE_IPL("cs1_02_cf_onmission2");
        STREAMING::REMOVE_IPL("cs1_02_cf_onmission3");
        STREAMING::REMOVE_IPL("cs1_02_cf_onmission3_lod");
        STREAMING::REMOVE_IPL("cs1_02_cf_onmission4");
        STREAMING::REMOVE_IPL("cs1_02_cf_onmission4_lod");
        STREAMING::REQUEST_IPL("cs1_02_cf_offmission");
        STREAMING::REQUEST_IPL("cs1_02_cf_offmission_lod");
    }
}

static void OAI_Foundry(Vector3 pp) {
    if (DistSq(pp, 1085.0f, -2000.0f, 35.0f) < (300.0f * 300.0f)) {
        STREAMING::REQUEST_IPL("v_foundry");
        Any _tmpint = INTERIORS::GET_INTERIOR_AT_COORDS(MakeVec(1089.5f, -1995.5f, 33.0f));
        if (INTERIORS::IS_VALID_INTERIOR(_tmpint) && (INTERIORS::IS_INTERIOR_DISABLED(_tmpint) || INTERIORS::IS_INTERIOR_CAPPED(_tmpint))) {
            INTERIORS::PIN_INTERIOR_IN_MEMORY(_tmpint);
            STREAMING::SET_INTERIOR_ACTIVE(_tmpint, true);
            if (INTERIORS::IS_INTERIOR_DISABLED(_tmpint)) {
                INTERIORS::DISABLE_INTERIOR(_tmpint, false);
            }
            if (INTERIORS::IS_INTERIOR_CAPPED(_tmpint)) {
                INTERIORS::CAP_INTERIOR(_tmpint, false);
            }
        }
        OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(792295685, DOORSTATE_UNLOCKED, false, false);
        OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(563273144, DOORSTATE_UNLOCKED, false, false);
        OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(-726993043, DOORSTATE_UNLOCKED, false, false);
    } else {
        Any _tmpint = INTERIORS::GET_INTERIOR_AT_COORDS(MakeVec(1089.5f, -1995.5f, 33.0f));
        if (INTERIORS::IS_VALID_INTERIOR(_tmpint) && ! INTERIORS::IS_INTERIOR_DISABLED(_tmpint)) {
            STREAMING::SET_INTERIOR_ACTIVE(_tmpint, false);
            INTERIORS::UNPIN_INTERIOR(_tmpint);
            INTERIORS::CAP_INTERIOR(_tmpint, true);
            INTERIORS::DISABLE_INTERIOR(_tmpint, true);
        }
        STREAMING::REMOVE_IPL("v_foundry");
    }
}

static void OAI_EpsilonRoom(Vector3 pp) {
    if (DistSq(pp, 241.0f, 361.0f, 106.0f) < (300.0f * 300.0f)) {
        STREAMING::REQUEST_IPL("v_epsilonism");
        Any _tmpint = INTERIORS::GET_INTERIOR_AT_COORDS(MakeVec(245.5f, 370.0f, 106.3f));
        if (INTERIORS::IS_VALID_INTERIOR(_tmpint) && (INTERIORS::IS_INTERIOR_DISABLED(_tmpint) || INTERIORS::IS_INTERIOR_CAPPED(_tmpint))) {
            INTERIORS::PIN_INTERIOR_IN_MEMORY(_tmpint);
            STREAMING::SET_INTERIOR_ACTIVE(_tmpint, true);
            if (INTERIORS::IS_INTERIOR_DISABLED(_tmpint)) {
                INTERIORS::DISABLE_INTERIOR(_tmpint, false);
            }
            if (INTERIORS::IS_INTERIOR_CAPPED(_tmpint)) {
                INTERIORS::CAP_INTERIOR(_tmpint, false);
            }
        }
        OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(1538555582, DOORSTATE_UNLOCKED, false, false);
    } else {
        Any _tmpint = INTERIORS::GET_INTERIOR_AT_COORDS(MakeVec(245.5f, 370.0f, 106.3f));
        if (INTERIORS::IS_VALID_INTERIOR(_tmpint) && ! INTERIORS::IS_INTERIOR_DISABLED(_tmpint)) {
            STREAMING::SET_INTERIOR_ACTIVE(_tmpint, false);
            INTERIORS::UNPIN_INTERIOR(_tmpint);
            INTERIORS::CAP_INTERIOR(_tmpint, true);
            INTERIORS::DISABLE_INTERIOR(_tmpint, true);
        }
        STREAMING::REMOVE_IPL("v_epsilonism");
    }
}

static void OAI_JanitorHouse(Vector3 pp) {
    if (DistSq(pp, -108.0f, -9.0f, 71.0f) < (300.0f * 300.0f)) {
        STREAMING::REQUEST_IPL("v_janitor");
        OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(-252283844, DOORSTATE_UNLOCKED, false, false);
    } else {
        STREAMING::REMOVE_IPL("v_janitor");
    }
}

static void OAI_ONeilRanch(Vector3 pp) {
    if (((STREAMING::IS_IPL_ACTIVE("farm_burnt") || STREAMING::IS_IPL_ACTIVE("des_farmhs_endimap")))) {
        STREAMING::REMOVE_IPL("farmint_cap");
        STREAMING::REMOVE_IPL("farmint_cap_lod");
        return;
    }
    if (DistSq(pp, 2445.0f, 4976.0f, 50.0f) < (300.0f * 300.0f)) {
        STREAMING::REMOVE_IPL("farmint_cap");
        STREAMING::REMOVE_IPL("farmint_cap_lod");
        STREAMING::REMOVE_IPL("farm_burnt");
        STREAMING::REMOVE_IPL("farm_burnt_props");
        STREAMING::REMOVE_IPL("des_farmhs_endimap");
        STREAMING::REQUEST_IPL("farm");
        STREAMING::REQUEST_IPL("farmint");
        STREAMING::REQUEST_IPL("farm_lod");
        STREAMING::REQUEST_IPL("farm_props");
        STREAMING::REQUEST_IPL("des_farmhouse");
    } else {
        STREAMING::REMOVE_IPL("farm");
        STREAMING::REMOVE_IPL("farmint");
        STREAMING::REMOVE_IPL("farm_lod");
        STREAMING::REMOVE_IPL("farm_props");
        STREAMING::REMOVE_IPL("des_farmhouse");
        STREAMING::REQUEST_IPL("farmint_cap");
        STREAMING::REQUEST_IPL("farmint_cap_lod");
    }
}

static void OAI_Scrapyard(Vector3 pp) {
    if (DistSq(pp, -605.0f, -1615.0f, 27.0f) < (300.0f * 300.0f)) {
        STREAMING::REQUEST_IPL("v_recycle");
        Any _tmpint = INTERIORS::GET_INTERIOR_AT_COORDS(MakeVec(-611.4f, -1615.7f, 29.2f));
        if (INTERIORS::IS_VALID_INTERIOR(_tmpint) && (INTERIORS::IS_INTERIOR_DISABLED(_tmpint) || INTERIORS::IS_INTERIOR_CAPPED(_tmpint))) {
            INTERIORS::PIN_INTERIOR_IN_MEMORY(_tmpint);
            STREAMING::SET_INTERIOR_ACTIVE(_tmpint, true);
            if (INTERIORS::IS_INTERIOR_DISABLED(_tmpint)) {
                INTERIORS::DISABLE_INTERIOR(_tmpint, false);
            }
            if (INTERIORS::IS_INTERIOR_CAPPED(_tmpint)) {
                INTERIORS::CAP_INTERIOR(_tmpint, false);
            }
        }
        OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(1608500665, DOORSTATE_UNLOCKED, false, false);
        OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(-1811763714, DOORSTATE_UNLOCKED, false, false);
        OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(943854909, DOORSTATE_UNLOCKED, false, false);
        OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(-1456048340, DOORSTATE_UNLOCKED, false, false);
    } else {
        Any _tmpint = INTERIORS::GET_INTERIOR_AT_COORDS(MakeVec(-611.4f, -1615.7f, 29.2f));
        if (INTERIORS::IS_VALID_INTERIOR(_tmpint) && ! INTERIORS::IS_INTERIOR_DISABLED(_tmpint)) {
            STREAMING::SET_INTERIOR_ACTIVE(_tmpint, false);
            INTERIORS::UNPIN_INTERIOR(_tmpint);
            INTERIORS::CAP_INTERIOR(_tmpint, true);
            INTERIORS::DISABLE_INTERIOR(_tmpint, true);
        }
        STREAMING::REMOVE_IPL("v_recycle");
    }
}

static void OAI_HumaneLab(Vector3 pp, bool missionFlag) {
    if (DistSq(pp, 3625.0f, 3750.0f, 28.0f) < (300.0f * 300.0f)) {
        STREAMING::REQUEST_IPL("v_lab");
        OBJECT::DOOR_SYSTEM_SET_OPEN_RATIO(-1332101528, -1.0, false, false);
        OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(-1332101528, DOORSTATE_LOCKED, false, false);
        OBJECT::DOOR_SYSTEM_SET_OPEN_RATIO(1773088812, -1.0, false, false);
        OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(1773088812, DOORSTATE_LOCKED, false, false);
        if (missionFlag) {
            return;
        }
        STREAMING::REMOVE_IPL("chemgrill_grp1");
    } else {
        if (! missionFlag) {
            STREAMING::REMOVE_IPL("v_lab");
        }
    }
}

static void OAI_OmegaGarage(Vector3 pp) {
    if (DistSq(pp, 2333.0f, 2575.0f, 47.0f) < (300.0f * 300.0f)) {
        if (OAI_OMEGAGARAGE_FIRED == false) {
            OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(457472151, DOORSTATE_UNLOCKED, false, false);
            OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(-1376084479, DOORSTATE_UNLOCKED, false, false);
            OAI_OMEGAGARAGE_FIRED = true;
        }
    } else {
        OAI_OMEGAGARAGE_FIRED = false;
    }
}

static void OAI_BlaineCountyBank(Vector3 pp) {
    if (DistSq(pp, -110.0f, 6462.0f, 32.0f) < (300.0f * 300.0f)) {
        STREAMING::REQUEST_IPL("v_bank4");
        OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(1852297978, DOORSTATE_UNLOCKED, false, false);
        OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(178228075, DOORSTATE_UNLOCKED, false, false);
        OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(421926217, DOORSTATE_UNLOCKED, false, false);
    } else {
        STREAMING::REMOVE_IPL("v_bank4");
    }
}

static void OAI_DignityYacht() {
    if (STREAMING::IS_IPL_ACTIVE("smboat")) {
        return;
    }
    STREAMING::REQUEST_IPL("smboat");
    STREAMING::REQUEST_IPL("smboat_lod");
    STREAMING::REQUEST_IPL("smboat_lodlights");
    STREAMING::REQUEST_IPL("smboat_distantlights");
}

static void OAI_ContainerShip() {
    if (((STREAMING::IS_IPL_ACTIVE("sunkcargoship") || STREAMING::IS_IPL_ACTIVE("sunk_ship_fire")))) {
        STREAMING::REMOVE_IPL("cargoship");
        STREAMING::REMOVE_IPL("cargoship_lod");
        return;
    } else {
        if (STREAMING::IS_IPL_ACTIVE("cargoship")) {
            return;
        }
    }
    STREAMING::REQUEST_IPL("cargoship");
    STREAMING::REQUEST_IPL("cargoship_lod");
}

static void OAI_UnionDepositoryVault(Vector3 pp, bool missionFlag) {
    if (DistSq(pp, 15.0f, -690.0f, 35.0f) < (300.0f * 300.0f)) {
        STREAMING::REQUEST_IPL("finbank");
        if (missionFlag) {
            return;
        }
        if (DistSq(pp, 10.2081f, -668.5814f, 32.44926f) < (2.25f * 2.25f)) {
            OBJECT::SET_STATE_OF_CLOSEST_DOOR_OF_TYPE(-726591477, MakeVec(11.656f, -668.4662f, 32.44926f), false, -1.0, false);
            OBJECT::SET_STATE_OF_CLOSEST_DOOR_OF_TYPE(-726591477, MakeVec(8.760172f, -668.6967f, 32.44926f), false, -1.0, false);
        } else {
            if (DistSq(pp, 10.2081f, -668.5814f, 32.44926f) > (2.75f * 2.75f)) {
                OBJECT::SET_STATE_OF_CLOSEST_DOOR_OF_TYPE(-726591477, MakeVec(11.656f, -668.4662f, 32.44926f), false, 1.0, false);
                OBJECT::SET_STATE_OF_CLOSEST_DOOR_OF_TYPE(-726591477, MakeVec(8.760172f, -668.6967f, 32.44926f), false, 1.0, false);
            }
        }
        if (DistSq(pp, 0.7303f, -703.5749f, 15.13071f) < (2.25f * 2.25f)) {
            OBJECT::SET_STATE_OF_CLOSEST_DOOR_OF_TYPE(-726591477, MakeVec(2.095137f, -704.072f, 15.13071f), false, -1.0, false);
            OBJECT::SET_STATE_OF_CLOSEST_DOOR_OF_TYPE(-726591477, MakeVec(-0.6344414f, -703.0778f, 15.13071f), false, -1.0, false);
        } else {
            if (DistSq(pp, 0.7303f, -703.5749f, 15.13071f) > (2.75f * 2.75f)) {
                OBJECT::SET_STATE_OF_CLOSEST_DOOR_OF_TYPE(-726591477, MakeVec(2.095137f, -704.072f, 15.13071f), false, 1.0, false);
                OBJECT::SET_STATE_OF_CLOSEST_DOOR_OF_TYPE(-726591477, MakeVec(-0.6344414f, -703.0778f, 15.13071f), false, 1.0, false);
            }
        }
        OBJECT::SET_LOCKED_UNSTREAMED_IN_DOOR_OF_TYPE(-1932297301, MakeVec(-1.727947f, -686.5417f, 16.68913f), true, 0.0, 0.0, 1.0);
        OBJECT::SET_LOCKED_UNSTREAMED_IN_DOOR_OF_TYPE(-1011692606, MakeVec(8.171528f, -672.4393f, 16.35861f), true, 0.0, 0.0, 0.0);
        OBJECT::SET_LOCKED_UNSTREAMED_IN_DOOR_OF_TYPE(-1011692606, MakeVec(-3.58445f, -668.1644f, 16.35861f), true, 0.0, 0.0, 0.0);
    } else {
        if (! missionFlag) {
            STREAMING::REMOVE_IPL("finbank");
        }
    }
}

static void OAI_UnionDepositoryParking(Vector3 pp) {
    if (DistSq(pp, -16.0f, -685.00f, 34.0f) < (300.0f * 300.0f)) {
        STREAMING::REMOVE_IPL("dt1_03_shutter");
        STREAMING::REQUEST_IPL("dt1_03_carpark");
        Any _tmpint = INTERIORS::GET_INTERIOR_AT_COORDS(MakeVec(-16.0f, -685.00f, 34.0f));
        if (INTERIORS::IS_VALID_INTERIOR(_tmpint) && (INTERIORS::IS_INTERIOR_DISABLED(_tmpint) || INTERIORS::IS_INTERIOR_CAPPED(_tmpint))) {
            INTERIORS::PIN_INTERIOR_IN_MEMORY(_tmpint);
            STREAMING::SET_INTERIOR_ACTIVE(_tmpint, true);
            if (INTERIORS::IS_INTERIOR_DISABLED(_tmpint)) {
                INTERIORS::DISABLE_INTERIOR(_tmpint, false);
            }
            if (INTERIORS::IS_INTERIOR_CAPPED(_tmpint)) {
                INTERIORS::CAP_INTERIOR(_tmpint, false);
            }
        }
    } else {
        Any _tmpint = INTERIORS::GET_INTERIOR_AT_COORDS(MakeVec(-16.0f, -685.00f, 34.0f));
        if (INTERIORS::IS_VALID_INTERIOR(_tmpint) && ! INTERIORS::IS_INTERIOR_DISABLED(_tmpint)) {
            STREAMING::SET_INTERIOR_ACTIVE(_tmpint, false);
            INTERIORS::UNPIN_INTERIOR(_tmpint);
            INTERIORS::CAP_INTERIOR(_tmpint, true);
            INTERIORS::DISABLE_INTERIOR(_tmpint, true);
        }
        STREAMING::REMOVE_IPL("dt1_03_carpark");
        STREAMING::REQUEST_IPL("dt1_03_shutter");
    }
}

static void OAI_Slaughterhouse(Vector3 pp) {
    if (DistSq(pp, 994.0f, -2143.0f, 31.5f) < (300.0f * 300.0f)) {
        STREAMING::REQUEST_IPL("v_abattoir");
        Any _tmpint = INTERIORS::GET_INTERIOR_AT_COORDS(MakeVec(981.0f, -2186.0f, 32.1f));
        if (INTERIORS::IS_VALID_INTERIOR(_tmpint) && (INTERIORS::IS_INTERIOR_DISABLED(_tmpint) || INTERIORS::IS_INTERIOR_CAPPED(_tmpint))) {
            INTERIORS::PIN_INTERIOR_IN_MEMORY(_tmpint);
            STREAMING::SET_INTERIOR_ACTIVE(_tmpint, true);
            if (INTERIORS::IS_INTERIOR_DISABLED(_tmpint)) {
                INTERIORS::DISABLE_INTERIOR(_tmpint, false);
            }
            if (INTERIORS::IS_INTERIOR_CAPPED(_tmpint)) {
                INTERIORS::CAP_INTERIOR(_tmpint, false);
            }
        }
        OBJECT::DOOR_SYSTEM_SET_OPEN_RATIO(2046930518, 1.0, false, false);
        OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(2046930518, DOORSTATE_LOCKED, false, false);
        OBJECT::DOOR_SYSTEM_SET_OPEN_RATIO(-1670085357, 1.0, false, false);
        OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(-1670085357, DOORSTATE_LOCKED, false, false);
    } else {
        Any _tmpint = INTERIORS::GET_INTERIOR_AT_COORDS(MakeVec(981.0f, -2186.0f, 32.1f));
        if (INTERIORS::IS_VALID_INTERIOR(_tmpint) && ! INTERIORS::IS_INTERIOR_DISABLED(_tmpint)) {
            STREAMING::SET_INTERIOR_ACTIVE(_tmpint, false);
            INTERIORS::UNPIN_INTERIOR(_tmpint);
            INTERIORS::CAP_INTERIOR(_tmpint, true);
            INTERIORS::DISABLE_INTERIOR(_tmpint, true);
        }
        STREAMING::REMOVE_IPL("v_abattoir");
    }
}

static void OAI_SolomonOffice(Vector3 pp, bool missionFlag) {
    if (DistSq(pp, -1007.14f, -478.53f, 51.57f) < (300.0f * 300.0f)) {
        STREAMING::REQUEST_IPL("v_58_sol_office");
        Any _tmpint = INTERIORS::GET_INTERIOR_AT_COORDS(MakeVec(-1007.14f, -478.53f, 51.57f));
        if (INTERIORS::IS_VALID_INTERIOR(_tmpint) && (INTERIORS::IS_INTERIOR_DISABLED(_tmpint) || INTERIORS::IS_INTERIOR_CAPPED(_tmpint))) {
            INTERIORS::PIN_INTERIOR_IN_MEMORY(_tmpint);
            STREAMING::SET_INTERIOR_ACTIVE(_tmpint, true);
            if (INTERIORS::IS_INTERIOR_DISABLED(_tmpint)) {
                INTERIORS::DISABLE_INTERIOR(_tmpint, false);
            }
            if (INTERIORS::IS_INTERIOR_CAPPED(_tmpint)) {
                INTERIORS::CAP_INTERIOR(_tmpint, false);
            }
        }
        if (missionFlag) {
            return;
        }
        OBJECT::SET_LOCKED_UNSTREAMED_IN_DOOR_OF_TYPE(-2030220382, MakeVec(-1002.147f, -478.0642f, 50.11668f), true, 0.0, 0.0, 0.0);
    } else {
        if (! missionFlag) {
            Any _tmpint = INTERIORS::GET_INTERIOR_AT_COORDS(MakeVec(-1007.14f, -478.53f, 51.57f));
            if (INTERIORS::IS_VALID_INTERIOR(_tmpint) && ! INTERIORS::IS_INTERIOR_DISABLED(_tmpint)) {
                STREAMING::SET_INTERIOR_ACTIVE(_tmpint, false);
                INTERIORS::UNPIN_INTERIOR(_tmpint);
                INTERIORS::CAP_INTERIOR(_tmpint, true);
                INTERIORS::DISABLE_INTERIOR(_tmpint, true);
            }
            STREAMING::REMOVE_IPL("v_58_sol_office");
        }
    }
}

static void OAI_Methlab(Vector3 pp) {
    if (DistSq(pp, 1393.0f, 3599.5f, 35.0f) < (300.0f * 300.0f)) {
        OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(-126474752, DOORSTATE_UNLOCKED, false, false);
        OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(212192855, DOORSTATE_UNLOCKED, false, false);
        OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(1765671336, DOORSTATE_UNLOCKED, false, false);
    }
}

static void OAI_Morgue(Vector3 pp, bool missionFlag) {
    if (DistSq(pp, 246.0f, -1374.0f, 32.5f) < (300.0f * 300.0f)) {
        STREAMING::REMOVE_IPL("coroner_int_off");
        STREAMING::REQUEST_IPL("coroner_int_on");
        STREAMING::REQUEST_IPL("coronertrash");
        Any _tmpint = INTERIORS::GET_INTERIOR_AT_COORDS(MakeVec(275.446f, -1361.11f, 24.5378f));
        if (INTERIORS::IS_VALID_INTERIOR(_tmpint) && (INTERIORS::IS_INTERIOR_DISABLED(_tmpint) || INTERIORS::IS_INTERIOR_CAPPED(_tmpint))) {
            INTERIORS::PIN_INTERIOR_IN_MEMORY(_tmpint);
            STREAMING::SET_INTERIOR_ACTIVE(_tmpint, true);
            if (INTERIORS::IS_INTERIOR_DISABLED(_tmpint)) {
                INTERIORS::DISABLE_INTERIOR(_tmpint, false);
            }
            if (INTERIORS::IS_INTERIOR_CAPPED(_tmpint)) {
                INTERIORS::CAP_INTERIOR(_tmpint, false);
            }
        }
        if (!missionFlag) {
        }
    } else {
        if (! missionFlag) {
            Any _tmpint = INTERIORS::GET_INTERIOR_AT_COORDS(MakeVec(275.446f, -1361.11f, 24.5378f));
            if (INTERIORS::IS_VALID_INTERIOR(_tmpint) && ! INTERIORS::IS_INTERIOR_DISABLED(_tmpint)) {
                STREAMING::SET_INTERIOR_ACTIVE(_tmpint, false);
                INTERIORS::UNPIN_INTERIOR(_tmpint);
                INTERIORS::CAP_INTERIOR(_tmpint, true);
                INTERIORS::DISABLE_INTERIOR(_tmpint, true);
            }
            STREAMING::REMOVE_IPL("coroner_int_on");
            STREAMING::REMOVE_IPL("coronertrash");
            STREAMING::REQUEST_IPL("coroner_int_off");
        }
    }
}

static void OAI_Motel(Vector3 pp, bool missionFlag) {
    if (DistSq(pp, 151.3630f, -1007.6400f, -100.0000f) < (300.0f * 300.0f)) {
        STREAMING::REQUEST_IPL("v_motel_mp");
        Any _tmpint = INTERIORS::GET_INTERIOR_AT_COORDS(MakeVec(152.2600f, -1004.4700f, -99.0000f));
        if (INTERIORS::IS_VALID_INTERIOR(_tmpint) && (INTERIORS::IS_INTERIOR_DISABLED(_tmpint) || INTERIORS::IS_INTERIOR_CAPPED(_tmpint))) {
            INTERIORS::PIN_INTERIOR_IN_MEMORY(_tmpint);
            STREAMING::SET_INTERIOR_ACTIVE(_tmpint, true);
            if (INTERIORS::IS_INTERIOR_DISABLED(_tmpint)) {
                INTERIORS::DISABLE_INTERIOR(_tmpint, false);
            }
            if (INTERIORS::IS_INTERIOR_CAPPED(_tmpint)) {
                INTERIORS::CAP_INTERIOR(_tmpint, false);
            }
        }
        if (!missionFlag) {
        }
    } else {
        Any _tmpint = INTERIORS::GET_INTERIOR_AT_COORDS(MakeVec(152.2600f, -1004.4700f, -99.0000f));
        if (INTERIORS::IS_VALID_INTERIOR(_tmpint) && ! INTERIORS::IS_INTERIOR_DISABLED(_tmpint)) {
            STREAMING::SET_INTERIOR_ACTIVE(_tmpint, false);
            INTERIORS::UNPIN_INTERIOR(_tmpint);
            INTERIORS::CAP_INTERIOR(_tmpint, true);
            INTERIORS::DISABLE_INTERIOR(_tmpint, true);
        }
    }
}

static void OAI_PaletoSheriffOffice(Vector3 pp) {
    if (DistSq(pp, -445.0f, 6017.0f, 32.0f) < (300.0f * 300.0f)) {
        STREAMING::REMOVE_IPL("cs1_16_sheriff_cap");
        STREAMING::REQUEST_IPL("v_sheriff2");
        Any _tmpint = INTERIORS::GET_INTERIOR_AT_COORDS(MakeVec(-447.0f, 6013.5f, 32.3f));
        if (INTERIORS::IS_VALID_INTERIOR(_tmpint) && (INTERIORS::IS_INTERIOR_DISABLED(_tmpint) || INTERIORS::IS_INTERIOR_CAPPED(_tmpint))) {
            INTERIORS::PIN_INTERIOR_IN_MEMORY(_tmpint);
            STREAMING::SET_INTERIOR_ACTIVE(_tmpint, true);
            if (INTERIORS::IS_INTERIOR_DISABLED(_tmpint)) {
                INTERIORS::DISABLE_INTERIOR(_tmpint, false);
            }
            if (INTERIORS::IS_INTERIOR_CAPPED(_tmpint)) {
                INTERIORS::CAP_INTERIOR(_tmpint, false);
            }
        }
        OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(1815504139, DOORSTATE_UNLOCKED, false, false);
        OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(-588495243, DOORSTATE_UNLOCKED, false, false);
    } else {
        Any _tmpint = INTERIORS::GET_INTERIOR_AT_COORDS(MakeVec(-447.0f, 6013.5f, 32.3f));
        if (INTERIORS::IS_VALID_INTERIOR(_tmpint) && ! INTERIORS::IS_INTERIOR_DISABLED(_tmpint)) {
            STREAMING::SET_INTERIOR_ACTIVE(_tmpint, false);
            INTERIORS::UNPIN_INTERIOR(_tmpint);
            INTERIORS::CAP_INTERIOR(_tmpint, true);
            INTERIORS::DISABLE_INTERIOR(_tmpint, true);
        }
        STREAMING::REMOVE_IPL("v_sheriff2");
        STREAMING::REQUEST_IPL("cs1_16_sheriff_cap");
    }
}

static void OAI_SandySheriffOffice(Vector3 pp) {
    if (DistSq(pp, 1856.0f, 3684.0f, 35.0f) < (300.0f * 300.0f)) {
        STREAMING::REMOVE_IPL("sheriff_cap");
        STREAMING::REQUEST_IPL("v_sheriff");
        Any _tmpint = INTERIORS::GET_INTERIOR_AT_COORDS(MakeVec(1853.0f, 3688.0f, 35.0f));
        if (INTERIORS::IS_VALID_INTERIOR(_tmpint) && (INTERIORS::IS_INTERIOR_DISABLED(_tmpint) || INTERIORS::IS_INTERIOR_CAPPED(_tmpint))) {
            INTERIORS::PIN_INTERIOR_IN_MEMORY(_tmpint);
            STREAMING::SET_INTERIOR_ACTIVE(_tmpint, true);
            if (INTERIORS::IS_INTERIOR_DISABLED(_tmpint)) {
                INTERIORS::DISABLE_INTERIOR(_tmpint, false);
            }
            if (INTERIORS::IS_INTERIOR_CAPPED(_tmpint)) {
                INTERIORS::CAP_INTERIOR(_tmpint, false);
            }
        }
        OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(1344911780, DOORSTATE_UNLOCKED, false, false);
    } else {
        Any _tmpint = INTERIORS::GET_INTERIOR_AT_COORDS(MakeVec(1853.0f, 3688.0f, 35.0f));
        if (INTERIORS::IS_VALID_INTERIOR(_tmpint) && ! INTERIORS::IS_INTERIOR_DISABLED(_tmpint)) {
            STREAMING::SET_INTERIOR_ACTIVE(_tmpint, false);
            INTERIORS::UNPIN_INTERIOR(_tmpint);
            INTERIORS::CAP_INTERIOR(_tmpint, true);
            INTERIORS::DISABLE_INTERIOR(_tmpint, true);
        }
        STREAMING::REMOVE_IPL("v_sheriff");
        STREAMING::REQUEST_IPL("sheriff_cap");
    }
}

static void OAI_PoliceStationRooms(Vector3 pp) {
    if (DistSq(pp, 447.0f, -980.0f, 31.0f) < (300.0f * 300.0f)) {
        OBJECT::SET_LOCKED_UNSTREAMED_IN_DOOR_OF_TYPE(-1320876379, MakeVec(446.5728f, -980.0104f, 30.8393f), false, 0.0, 0.0, 0.0);
        OBJECT::SET_LOCKED_UNSTREAMED_IN_DOOR_OF_TYPE(749848321, MakeVec(453.0793f, -983.1894f, 30.83926f), false, 0.0, 0.0, 0.0);
    }
}

static void OAI_YanktonSurveillance() {
    OBJECT::SET_LOCKED_UNSTREAMED_IN_DOOR_OF_TYPE(-311575617, MakeVec(5305.461f, -5177.75f, 83.66856f), false, 0.0, 0.0, 0.0);
}

static void OAI_PacificBankVault(Vector3 pp) {
    if (DistSq(pp, 266.0f, 217.6f, 110.0f) < (300.0f * 300.0f)) {
        OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(440819155, DOORSTATE_UNLOCKED, false, false);
        OBJECT::DOOR_SYSTEM_SET_DOOR_STATE(-366143778, DOORSTATE_UNLOCKED, false, false);
        OBJECT::SET_LOCKED_UNSTREAMED_IN_DOOR_OF_TYPE(961976194, MakeVec(255.2283f, 223.976f, 102.3932f), true, 0.0, 0.0, -0.95);
    }
}

static void OAI_FleecaBanks(Vector3 pp) {
    if (DistSq(pp, 1179.0f, 2709.0f, 38.0f) < (300.0f * 300.0f)) {
    }
    if (DistSq(pp, -2960.0f, 479.0f, 16.0f) < (300.0f * 300.0f)) {
    }
    if (DistSq(pp, 310.0f, -280.0f, 54.0f) < (300.0f * 300.0f)) {
    }
    if (DistSq(pp, -355.0f, -51.0f, 49.0f) < (300.0f * 300.0f)) {
    }
    if (DistSq(pp, -1215.0f, -335.0f, 38.0f) < (300.0f * 300.0f)) {
    }
    if (DistSq(pp, 145.6f, -1042.0f, 30.0f) < (300.0f * 300.0f)) {
    }
}

} // namespace

void ScriptMain() {
    DLC::ON_ENTER_MP();
    HUD::BEGIN_TEXT_COMMAND_THEFEED_POST("STRING");
    HUD::ADD_TEXT_COMPONENT_SUBSTRING_PLAYER_NAME("Open All Interiors V0.1.5");
    HUD::END_TEXT_COMMAND_THEFEED_POST_TICKER(false, true);
    while (true) {
        const Ped ped = PLAYER::PLAYER_PED_ID();
        const Vector3 pp = ENTITY::GET_ENTITY_COORDS(ped, true);
        const bool missionFlag = MISC::GET_MISSION_FLAG();
        OAI_ClintonResidence(pp);
        OAI_FranklinMansion(pp);
        OAI_MichaelHouse(pp);
        OAI_TrevorTrailer(pp);
        OAI_PremiumDeluxeMotorsport(pp);
        OAI_LesterHouse(pp);
        OAI_LesterFactory(pp);
        OAI_Lifeinvader(pp);
        OAI_FloydHouse();
        OAI_Vangelico(pp);
        OAI_MaxRenda();
        OAI_FIB(pp, missionFlag);
        OAI_Chopshop(pp);
        OAI_TequiLaLa(pp);
        OAI_FameorShame(pp);
        OAI_CluckingBell(pp);
        OAI_Foundry(pp);
        OAI_EpsilonRoom(pp);
        OAI_JanitorHouse(pp);
        OAI_ONeilRanch(pp);
        OAI_Scrapyard(pp);
        OAI_HumaneLab(pp, missionFlag);
        OAI_OmegaGarage(pp);
        OAI_BlaineCountyBank(pp);
        OAI_DignityYacht();
        OAI_ContainerShip();
        OAI_UnionDepositoryVault(pp, missionFlag);
        OAI_UnionDepositoryParking(pp);
        OAI_Slaughterhouse(pp);
        OAI_SolomonOffice(pp, missionFlag);
        OAI_Methlab(pp);
        OAI_Morgue(pp, missionFlag);
        OAI_Motel(pp, missionFlag);
        OAI_PaletoSheriffOffice(pp);
        OAI_SandySheriffOffice(pp);
        OAI_PoliceStationRooms(pp);
        OAI_YanktonSurveillance();
        OAI_PacificBankVault(pp);
        OAI_FleecaBanks(pp);
        WAIT(0);
    }
}

SHV_NX_PLUGIN("oainx", ScriptMain)

