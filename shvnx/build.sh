#!/usr/bin/env bash
# Build oainx.nro with the ScriptHookV-NX SDK.
# Same flags as Bap's tools/build_plugin.py, except --build-id=sha1 is
# dropped: on the Aug-2024 era binutils here, the orphan build-id section
# collapses the data LOAD segment to vaddr 0 and elf2nro emits a bad NRO.
set -euo pipefail

DKP="${DEVKITPRO:-$HOME/workspace/tools/dkp-20240827/root/opt/devkitpro}"
SHVNX="${SHVNX:-$HOME/workspace/ScriptHookV-NX}"
ROOT="$(cd "$(dirname "$0")" && pwd)"
OUT="$ROOT/build"
CXX="$DKP/devkitA64/bin/aarch64-none-elf-g++"
ELF2NRO="$DKP/tools/bin/elf2nro"

rm -rf "$OUT"
mkdir -p "$OUT"

FLAGS=(-march=armv8-a+crc -mtune=cortex-a57 -mtp=soft -fPIC -O2 -g
  -ffreestanding -fno-builtin -fno-stack-protector -fno-exceptions -fno-rtti
  -fno-threadsafe-statics -fvisibility=hidden -mno-outline-atomics
  -std=c++17 -Wall -Wextra -Werror -I"$SHVNX/include")

UNITS=("$SHVNX/sdk/plugin_api.cpp" "$SHVNX/sdk/plugin_start.s" "$ROOT/src/main.cpp")
OBJS=()
for i in "${!UNITS[@]}"; do
  obj="$OUT/$i.o"
  "$CXX" "${FLAGS[@]}" -c "${UNITS[$i]}" -o "$obj"
  OBJS+=("$obj")
done

"$CXX" "${FLAGS[@]}" -nostdlib -nostartfiles -shared "${OBJS[@]}" \
  -Wl,-T,"$SHVNX/sdk/plugin_link.ld" '-Wl,-Bsymbolic,-z,defs,--hash-style=both' \
  -o "$OUT/plugin.elf"

"$ELF2NRO" "$OUT/plugin.elf" "$OUT/oainx.nro"

python3 - "$OUT/oainx.nro" <<'EOF'
import hashlib, json, struct, sys
data = open(sys.argv[1], 'rb').read()
assert data[0x10:0x14] == b'NRO0', 'bad magic'
size = struct.unpack_from('<I', data, 0x18)[0]
assert size == len(data) and size % 4096 == 0, f'size field {size} != file {len(data)}'
mod = struct.unpack_from('<I', data, 4)[0]
dyn = mod + struct.unpack_from('<i', data, mod + 4)[0]
while True:
    tag, val = struct.unpack_from('<QQ', data, dyn); dyn += 16
    if not tag: break
    assert not (tag in (12, 13, 25, 26, 32) and val), f'ctor/dtor tag {tag}'
print(json.dumps({'nro': sys.argv[1], 'bytes': size,
                  'sha256': hashlib.sha256(data).hexdigest(),
                  'post_checks': 'PASS'}))
EOF
