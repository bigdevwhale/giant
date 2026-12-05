#!/usr/bin/env bash
# Opens a demo screen and saves a screenshot: tools/shot.sh <open|-> <out.png>
export ANDROID_SERIAL=${ANDROID_SERIAL:-d7a925e6} MSYS_NO_PATHCONV=1
st=$(adb shell dumpsys telephony.registry | grep -m1 mCallState | tr -dc 0-9)
[ "$st" = "0" ] || { echo "call active, abort"; exit 1; }
if [ "$1" = "-" ]; then adb shell am start -n app.giant.demo/app.giant.MainActivity >/dev/null
else adb shell am start -n app.giant.demo/app.giant.MainActivity --es open "$1" >/dev/null; fi
sleep 3
adb exec-out screencap -p > "$2"; python -c "from PIL import Image;im=Image.open('$2');im.thumbnail((540,1200));im.save('$2')"
