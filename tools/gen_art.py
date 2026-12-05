"""Draws Giant's art with the Codex CLI image tool.

Codex saves images into ~/.codex/generated_images/<session>/; the image of the session named in
the run's output is copied to art/sheets/<id>.png. Already present sheets are skipped. Jobs run 4 at a time.
tools/cut.py then cuts the sheets into the app's drawables.

    python tools/gen_art.py                 # everything missing
    python tools/gen_art.py folk1 houses    # only these
"""
import re
import shutil
import subprocess
import sys
from concurrent.futures import ThreadPoolExecutor
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
sys.path.insert(0, str(ROOT / "tools"))
from catalog import FOLK, HOUSES, SUPPLIES, ICONS  # noqa: E402

OUT = ROOT / "art" / "sheets"
GEN = Path.home() / ".codex" / "generated_images"

HEAD = "Use your image generation tool to create ONE image. Do nothing else (no file copying, no code).\n\n"

STYLE = (
    "Style: a mid-century children's picture book illustration (like the best 1950s-60s Czech and Scandinavian picture books): "
    "gouache and coloured pencil, simple rounded shapes, a slightly grainy hand-painted texture inside the shapes, a thin dark-brown pencil outline. "
    "Muted, warm, faded palette (brick red, mustard, teal, sage green, dusty blue, cream, warm brown), like an old printed book, never neon or candy-bright. "
    "Drawn by a skilled human illustrator, charming and gentle, not a 3D render, not a cartoon mascot, not a generated-looking picture. "
    "IMPORTANT for cutting out: every figure has a clean continuous outline and the paint stays strictly inside it; "
    "no paint splashes, no ground shadow, no grass, no paper texture on the background."
)

GRID = (
    "Layout: 3 columns x 2 rows of equal square cells on ONE flat, solid, perfectly uniform pure magenta (#FF00FF) background. "
    "One figure per cell, centred, about 75% of the cell height, with clear margin; nothing touches the cell borders. "
    "No text, no letters, no numbers, no grid lines, no frames, nothing else in the picture."
)


def folk(group):
    who = "\n".join(f"Column {i + 1}: {FOLK[k]['desc']}" for i, k in enumerate(group))
    return HEAD + f"""Image: a character sheet of three tiny townsfolk for a cosy family app. They are little people about the size of a thumb who live in a toy-sized town on a child's rug; each has a trade. Small, round, sturdy proportions (big head, short body), friendly simple faces with small dot eyes and rosy cheeks, full figure from head to feet.
{STYLE}
{GRID}
{who}
Top row: each one ASKING for help: standing, holding up a small folded paper note towards the viewer with one hand, hopeful face.
Bottom row: the SAME three characters DELIGHTED: jumping a little with joy, arms up, happy.
The same character with the same clothes and colours in both cells of its column, full body, facing three-quarters.
Correct anatomy: every person has exactly two arms, two hands, two legs, one head. Objects and tools have no faces."""


def houses():
    listed = "\n".join(f"{i + 1}) {HOUSES[k]}" for i, k in enumerate(HOUSES))
    return HEAD + f"""Image: a sheet of sixteen tiny toy-sized town buildings for a cosy family app, each seen from the front and a little above (three-quarter view), standing on its own tiny round patch of ground. They look hand-made and charming, like painted wooden toy houses in a picture book.
{STYLE}
These are plain buildings: NO faces, NO eyes, no people, no animals, no text, no letters, no signs with writing (shop signs show only a simple picture).
Layout: 4 columns x 4 rows of equal square cells on ONE flat, solid, perfectly uniform pure magenta (#FF00FF) background. One building per cell, centred, about 75% of the cell, with clear margin; no grid lines.
Buildings in order (left to right, top to bottom):
{listed}"""


def objects(items, cols, rows, what, size="about 70%"):
    listed = "\n".join(f"{i + 1}) {t}" for i, (_, t) in enumerate(items))
    return HEAD + f"""Image: a sheet of {len(items)} small {what} for a cosy family app, painted like tiny spot illustrations in a picture book.
{STYLE}
Each is bold, simple, instantly readable at a small size: ONE object per cell, big clear silhouette, very little inner detail, no background, no shadow, no ground.
These are plain objects: NO faces, NO eyes, NO mouths on anything. No text, no letters, no numbers anywhere.
Layout: {cols} columns x {rows} rows of equal square cells on ONE flat, solid, perfectly uniform pure magenta (#FF00FF) background. One object per cell, centred, {size} of the cell, with clear margin; no grid lines.
Objects in order (left to right, top to bottom):
{listed}"""


SCENE = (
    "Style: a mid-century children's picture book illustration, gouache and coloured pencil, muted warm faded palette, calm, "
    "painted by a skilled human illustrator, not a 3D render and not a generated-looking picture. "
    "Nothing random added for decoration: no swirls, no sparkles, no rays, not every surface decorated."
)

BGS = {
    "bg_town": HEAD + f"""Image: a background for a mobile app screen, portrait 9:16, filling the whole image edge to edge (no frame, no border).
Scene: a child's bedroom floor seen from above at a steep angle (almost top-down, a little perspective). Most of the picture is a big soft woven play rug in faded colours: a sage-green meadow with a gently winding pale road loop, a small blue pond in the lower right, a few tiny painted trees and bushes along the edges. The road loop leaves wide EMPTY meadow areas: the centre, the left, the right, the top and the bottom of the rug are calm and open, because tiny houses will be placed there later.
At the very top edge, the wooden frame and the hanging cotton blanket of a bed come into the picture (the town lives under the bed). At the very bottom edge, a bit of honey-coloured wooden floorboards. A giant child's crayon lies across one bottom corner and a giant wooden toy block sits in the top-left corner, for scale.
{SCENE}
No houses, no people, no animals, no text, no letters, no signature.""",
    "bg_paper": HEAD + f"""Image: a seamless background texture, portrait 9:16, filling the whole image: plain warm cream drawing paper with a very faint fibre texture and very soft uneven tone, like a page in an old sketchbook. Almost flat and calm, no stains, no lines, no drawings, no text.""",
    "bg_shelf": HEAD + f"""Image: a background for a mobile app screen, portrait 9:16, filling the whole image edge to edge.
Scene: the inside of a tiny toy-sized wooden storeroom cupboard seen straight from the front: four long plain wooden shelves going across the whole width, evenly spaced from top to bottom, warm honey and brown wood, a soft lamp light from the top. The shelves are EMPTY (supplies will be placed on them later), the back wall is plain and calm.
{SCENE}
No objects on the shelves, no people, no text.""",
    "intro": HEAD + f"""Image: an illustration for a welcome screen, portrait 3:4, filling the whole image edge to edge.
Scene: a cosy child's bedroom floor at the level of the floor: under the edge of a bed with a hanging patterned blanket, a tiny toy-sized town of a dozen little painted houses stands on a play rug; warm lamp light inside the tiny windows. In the foreground, out of focus and huge, the toes of a child's knitted sock (only the sock, no body), showing how big the giant is. Tiny townsfolk (the size of a thumb, small round people) are waving up at the giant from the street.
{SCENE}
Correct anatomy for every tiny person: two arms, two legs. No text, no letters.""",
    "icon": HEAD + """Image: an app icon, square 1:1, the picture fills the whole square edge to edge (no border, no rounded corners, no text, no letters).
Subject: a tiny toy-sized painted house with a red roof and a lit window standing on a big open child's palm seen from above; only the palm and a few fingers of the hand are visible, coming from the bottom. Mid-century picture-book style, gouache, simple big shapes that read at small size; the house and palm are centred and fit inside the middle 62% of the square.
Background: a flat warm mustard-yellow background with a very soft lighter glow behind the house.
Correct anatomy: one hand, five fingers, the thumb on the correct side. No faces on the house, no sparkles, nothing else.""",
}


def jobs():
    j = {}
    keys = list(FOLK)
    for n in range(0, len(keys), 3):
        j[f"folk{n // 3 + 1}"] = folk(keys[n:n + 3])
    j["houses"] = houses()
    for n in range(0, len(SUPPLIES), 12):
        j[f"supplies{n // 12 + 1}"] = objects(SUPPLIES[n:n + 12], 4, 3, "craft and play supplies for toddlers")
    j["icons"] = objects(ICONS, 4, 4, "interface icons (little painted objects)")
    j.update(BGS)
    return j


JOBS = jobs()


def image_of(output):
    m = re.search(r"session id:\s*([0-9a-f-]+)", output)
    if not m:
        return None
    pngs = sorted((GEN / m.group(1)).glob("*.png"), key=lambda p: p.stat().st_mtime)
    return pngs[-1] if pngs else None


def run(name):
    dst = OUT / f"{name}.png"
    if dst.exists():
        print("skip", name, flush=True)
        return
    cmd = [shutil.which("codex.cmd") or shutil.which("codex") or "codex", "exec", "--skip-git-repo-check", "--sandbox", "read-only", "-"]
    r = None
    for _ in range(2):
        r = subprocess.run(cmd, input=JOBS[name], text=True, encoding="utf-8", errors="replace", capture_output=True, cwd=str(ROOT))
        p = image_of((r.stdout or "") + (r.stderr or ""))
        if p is not None:
            shutil.copy(p, dst)
            print("ok", name, flush=True)
            return
    print("FAIL", name, (r.stdout or "")[-300:], (r.stderr or "")[-300:], flush=True)


def main():
    OUT.mkdir(parents=True, exist_ok=True)
    want = sys.argv[1:]
    names = [k for k in JOBS if k in want] if want else list(JOBS)
    with ThreadPoolExecutor(4) as ex:
        list(ex.map(run, names))


if __name__ == "__main__":
    main()
