// OAI native redeclarations — same hashes as dev_ng, INT params where the
// translator emitted raw integer literals (model hashes, blip sprite ids).
// dev_ng declares these with strict enum types (MODEL_NAMES, BLIP_SPRITE)
// which reject raw INTs at compile time.
NATIVE PROC OAI_SET_BLIP_SPRITE(BLIP_INDEX blip, INT sprite) = "0x1a5b5ba56167d412"
NATIVE FUNC OBJECT_INDEX OAI_GET_CLOSEST_OBJECT_OF_TYPE(VECTOR scrVecCentreCoors, FLOAT Radius, INT ObjectModelHashKey, BOOL RegisterAsScriptObject, BOOL ScriptHostObject, BOOL RegisterAsNetworkObject) = "0x87a467676bdf8c35"
NATIVE PROC OAI_SET_LOCKED_UNSTREAMED_IN_DOOR_OF_TYPE(INT ObjectModelHashKey, VECTOR vecPos, BOOL bLockState, FLOAT fAutomaticRate, FLOAT fAutomaticDist, FLOAT fOpenRatio) = "0x82ef7f252a48dc41"
NATIVE PROC OAI_SET_STATE_OF_CLOSEST_DOOR_OF_TYPE(INT ObjectModelHashKey, VECTOR vecPos, BOOL bLockState, FLOAT fOpenRatio, BOOL bRemoveSpring) = "0x798e4bba7a3c56ae"
NATIVE PROC OAI_ADD_DOOR_TO_SYSTEM(INT doorEnumHash, INT ObjectModelHashKey, VECTOR vecPos, BOOL useOldOverrides, BOOL network, BOOL permanent) = "0x5dd86ac785d8e188"
NATIVE PROC OAI_SET_INTERIOR_ACTIVE(INTERIOR_INSTANCE_INDEX interiorId, BOOL bActivate) = "0x28a0a1eb9d59910d"
