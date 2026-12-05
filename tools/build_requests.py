"""Builds app/src/main/assets/requests.json from the tuples in tools/content/c*.py.

Tuple: (id, folk, "minAge-maxAge", minutes, prep, mess, energy, places h/o/r, "needs", "extra", "skills", becomes,
        ru_title, ru_ask, "ru|steps", ru_tip, en_title, en_ask, "en|steps", en_tip)

    python tools/build_requests.py
"""
import importlib.util, json, sys
from collections import Counter
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
sys.path.insert(0, str(ROOT / "tools"))
from catalog import SUPPLIES, FOLK  # noqa: E402
sys.path.insert(0, str(ROOT / "tools/content"))
from asks import ASKS  # noqa: E402

SUP = {k for k, _ in SUPPLIES}
PLACE = {"h": "home", "o": "out", "r": "road"}
SKILLS = {"hands", "speech", "color", "count", "body", "imagine", "senses"}
out, seen = [], set()
for f in sorted((ROOT / "tools/content").glob("c*.py")):
    spec = importlib.util.spec_from_file_location(f.stem, f); m = importlib.util.module_from_spec(spec); spec.loader.exec_module(m)
    for t in m.E:
        (i, folk, age, mins, prep, mess, en, pl, needs, extra, skills, becomes, rt, ra, rs, rtip, et, ea, es, etip) = t
        assert i not in seen, i; seen.add(i)
        if i in ASKS:
            ra, ea = ASKS[i]
        assert folk in FOLK and folk != "mayor", (i, folk)
        n, x, s = needs.split(), extra.split(), skills.split()
        bad = [v for v in n + x if v not in SUP] + [v for v in s if v not in SKILLS]
        assert not bad, (i, bad)
        for txt in (ra, rs, rtip, rt):
            assert "—" not in txt, (i, "em dash")
        a, b = map(int, age.split("-"))
        out.append({"id": i, "folk": folk, "age": [a, b], "min": mins, "prep": prep, "mess": mess, "energy": en,
                    "place": [PLACE[c] for c in pl], "needs": n, "extra": x, "skills": s, "becomes": becomes,
                    "ru": {"title": rt, "ask": ra, "steps": rs.split("|"), "tip": rtip},
                    "en": {"title": et, "ask": ea, "steps": es.split("|"), "tip": etip}})
dst = ROOT / "app/src/main/assets/requests.json"
dst.parent.mkdir(parents=True, exist_ok=True)
dst.write_text(json.dumps(out, ensure_ascii=False, indent=0), encoding="utf-8")
print(len(out), dict(Counter(o["folk"] for o in out)))
print("energy0:", sum(o["energy"] == 0 for o in out), "road:", sum("road" in o["place"] for o in out), "age1:", sum(o["age"][0] <= 1 for o in out))
