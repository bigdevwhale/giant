#!/usr/bin/env bash
# Full-size screenshots for README/site: tools/capture.sh ru|en  (needs the -Pdemo -Pshots -Pdemolang=<lang> build installed)
export ANDROID_SERIAL=${ANDROID_SERIAL:-d7a925e6} MSYS_NO_PATHCONV=1
lang=$1; out=docs/screenshots/$lang; mkdir -p "$out"
st=$(adb shell dumpsys telephony.registry | grep -m1 mCallState | tr -dc 0-9)
[ "$st" = "0" ] || { echo "call active, abort"; exit 1; }
n=1
for o in town note prep:snails play journal pantry settings; do
  adb shell am force-stop app.giant.demo
  adb shell am start -n app.giant.demo/app.giant.MainActivity --es open "$o" >/dev/null
  sleep 4
  adb exec-out screencap -p > "$out/$n-${o%%:*}.png"; n=$((n+1))
done
adb shell am force-stop app.giant.demo
