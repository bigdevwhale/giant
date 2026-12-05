"""The launcher icon: the tiny house on a palm (art/sheets/icon.png) as the adaptive icon's foreground, and docs/logo.png.

    python tools/icon.py
"""
from pathlib import Path
from PIL import Image, ImageDraw

ROOT = Path(__file__).resolve().parent.parent
src = Image.open(ROOT / "art/sheets/icon.png").convert("RGBA")
# The adaptive layer is 108 dp with a 72 dp safe zone; the picture fills the layer, its subject sits in the middle.
fg = src.resize((432, 432), Image.LANCZOS)
out = ROOT / "app/src/main/res/drawable-nodpi"
fg.save(out / "ic_launcher_fg.webp", "WEBP", quality=92)
logo = Image.new("RGBA", (512, 512), (0, 0, 0, 0))
m = Image.new("L", (512, 512), 0)
ImageDraw.Draw(m).rounded_rectangle((0, 0, 511, 511), 112, fill=255)
big = src.resize((512, 512), Image.LANCZOS)
logo.paste(big, (0, 0), m)
(ROOT / "docs").mkdir(exist_ok=True)
logo.save(ROOT / "docs/logo.png")
print("icon ok")
