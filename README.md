<p align="center"><img src="docs/logo.png" width="128" alt="Giant"></p>

<h1 align="center">Giant</h1>

<p align="center">Tells you what to do with your 1–6-year-old, what to put out for it, and counts how long you played.<br>
<a href="https://bigdevwhale.github.io/stillcraft/apps/giant/">Website</a> · <a href="https://github.com/bigdevwhale/giant/releases/latest/download/Giant.apk">Download APK</a> · <a href="README.ru.md">Русский</a></p>

Often the hardest part isn't playing, it's deciding what to play. Giant decides for you. A tiny town lives under the bed, and its folk send your child notes with requests: draw a sign for the bakery, make snails for the garden, build a bridge over the river. Each note already fits the child's age, the time and energy you have, how much mess is fine today and what's at home. You put out what the list says and start the timer.

<p align="center">
<img src="docs/screenshots/en/1-town.png" width="200" alt="Town">
<img src="docs/screenshots/en/2-note.png" width="200" alt="A note">
<img src="docs/screenshots/en/3-prep.png" width="200" alt="Getting ready">
</p>

## What's inside

- **A note instead of a long choice.** One activity arrives. Not right? Ask for another, twice. Then all three lie side by side – pick any.
- **121 activities.** Drawing, gluing, clay, building, hunting, baking, dancing, bath and outdoor play. Each says what to put out, how to play and how long it usually takes.
- **Pantry.** Tick what's at home and notes only ask for that. Missing items show how many new notes they'd open, and the shopping list can be sent to a messenger in one tap.
- **Several children.** Add them all and tick who's playing. Joint notes suit every age, and the prep page tells you how to play together.
- **Timer.** Counts only the time the child is really busy. “Ran off” pauses it. It sits in the notification shade.
- **The town grows.** A craft photo appears by the resident's house, and a thank-you arrives the next day. New crafts bring new folk, and four days of play in a week mean a festival.
- **Journal.** When and how long, the best time of day, how long attention holds and what's loved most – per child, too.
- **No strength left.** Quiet games you can play lying on the sofa.
- **Evening note.** If there's been no play all day, a reminder comes at the hour you pick.

<p align="center">
<img src="docs/screenshots/en/4-play.png" width="200" alt="Timer">
<img src="docs/screenshots/en/5-journal.png" width="200" alt="Journal">
<img src="docs/screenshots/en/6-pantry.png" width="200" alt="Pantry">
</p>

## Install

Download [Giant.apk](https://github.com/bigdevwhale/giant/releases/latest/download/Giant.apk) on a phone with Android 9 or newer, open it and allow installs from this source when Android asks.

## Privacy

No ads, no account, no analytics, no internet. Names, ages, craft photos and the journal stay on the phone. Photos are taken with the phone's own camera. See [PRIVACY.md](PRIVACY.md).

## Build

```
./gradlew assembleDebug                      # app.giant.dev
./gradlew assembleDebug -Pdemo -Pdemolang=en # app.giant.demo: a town with two children and a play history
python tools/build_requests.py               # the activity catalogue from tools/content
python tools/gen_art.py && python tools/cut.py && python tools/icon.py  # art (Codex)
```

Art drawn with Codex. MIT licence.

Part of [StillCraft](https://bigdevwhale.github.io/stillcraft/) – small free apps with no ads.
