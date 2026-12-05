package app.giant.ui.note

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import app.giant.data.Store
import app.giant.data.World
import app.giant.domain.Filters
import app.giant.domain.Folk
import app.giant.domain.Picker
import app.giant.domain.Request
import app.giant.domain.Requests
import app.giant.domain.Supply
import app.giant.domain.minutes
import app.giant.domain.plural
import app.giant.domain.tr
import app.giant.ui.Screen
import app.giant.ui.Ui
import app.giant.ui.kit.Btn
import app.giant.ui.kit.C
import app.giant.ui.kit.Choice
import app.giant.ui.kit.Ghost
import app.giant.ui.kit.Ic
import app.giant.ui.kit.Icon
import app.giant.ui.kit.Person
import app.giant.ui.kit.Pic
import app.giant.ui.kit.Section
import app.giant.ui.kit.Sheet
import app.giant.ui.kit.T
import app.giant.ui.kit.TopBar
import app.giant.ui.kit.label
import app.giant.ui.kit.note

/** The current draw of notes. */
object Draw {
    var key: Any? = null
    var shown by mutableStateOf(listOf<String>())
    var spread by mutableStateOf(false)
    fun clear() { key = null }
}

/** How many notes one draw may bring: the first and two more. Then the three are laid side by side. */
private const val NOTES = 3

fun timeText(t: Int) = if (t == 0) tr("сколько угодно", "any time") else minutes(t)
fun energyText(e: Int) = when (e) { 0 -> tr("сил нет", "no strength"); 1 -> tr("силы есть", "fine"); else -> tr("полон сил", "full of beans") }
fun messText(m: Int) = when (m) { 0 -> tr("без грязи", "no mess"); 1 -> tr("немного можно", "a little mess"); else -> tr("потом в ванну", "bath afterwards") }
fun placeText(p: String) = when (p) { "out" -> tr("на улице", "outside"); "road" -> tr("в дороге", "on the go"); else -> tr("дома", "at home") }

/**
 * A note from town. The picker chooses; the grown-up only says yes, or asks for another
 * (twice), after which the three notes lie side by side and one of them is chosen.
 */
@Composable
fun NoteScreen(store: Store, w: World, folk: Folk?) {
    var filters by remember { mutableStateOf(w.filters) }
    var editing by remember { mutableStateOf(false) }
    val together = w.playing.size > 1
    val pool = remember(filters, w.pantry, w.done, folk, w.ages) { Picker.candidates(Requests.list, filters, w.ages, w.pantry, w.living, folk) }
    // the draw survives a visit to the prep page and back; a new pool (filters, pantry, who) starts a new one
    val key = listOf(filters, w.pantry, w.done, folk, w.playing.map { it.id })
    if (Draw.key != key) {
        Draw.key = key
        Draw.shown = listOfNotNull(Picker.pick(pool, w.past, emptySet(), System.currentTimeMillis(), together)?.id)
        Draw.spread = false
    }
    var shown by Draw::shown
    var spread by Draw::spread

    Box(Modifier.fillMaxSize().background(C.paper)) {
        Pic("bg_paper", Modifier.fillMaxSize(), scale = ContentScale.Crop)
        Column(Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding().padding(horizontal = 18.dp, vertical = 6.dp)) {
            TopBar(tr("Записка из города", "A note from town"), onBack = { Ui.back() })
            if (w.children.size > 1) WhoLine(w) { store.setWho(it) }
            if (folk == null) FilterLine(filters) { editing = true }
            val cur = shown.lastOrNull()?.let { Requests.of(it) }
            if (cur == null) {
                Empty(Modifier.weight(1f), onFilters = { editing = true }, onPantry = { Ui.go(Screen.Pantry) })
            } else if (spread) {
                Spread(Modifier.weight(1f), shown.mapNotNull { Requests.of(it) }) { Ui.go(Screen.Prep(it.id)) }
            } else {
                AnimatedContent(cur, Modifier.weight(1f), transitionSpec = { (slideInHorizontally { it / 3 } + fadeIn()).togetherWith(fadeOut()) }, label = "note") { r ->
                    OneNote(r, Modifier.fillMaxSize())
                }
                Btn(tr("Берёмся!", "Let's do it!"), Modifier.fillMaxWidth()) { Ui.go(Screen.Prep(cur.id)) }
                Spacer(Modifier.height(8.dp))
                val left = NOTES - shown.size
                val more = pool.size > shown.size
                Ghost(
                    when {
                        !more -> tr("Других записок пока нет", "No other notes yet")
                        left > 0 -> tr("Другую записку (ещё $left)", "Another note ($left left)")
                        else -> tr("Разложить все три", "Lay out all three")
                    },
                    Modifier.fillMaxWidth(), enabled = more || shown.size > 1,
                ) {
                    if (left > 0 && more) {
                        Picker.pick(pool, w.past, shown.toSet(), System.currentTimeMillis(), together)?.let { shown = shown + it.id }
                    } else spread = true
                }
            }
        }
        Sheet(editing, { editing = false }) {
            Filters(filters) { filters = it; store.setFilters(it) }
            Spacer(Modifier.height(12.dp))
            Btn(tr("Готово", "Done"), Modifier.fillMaxWidth()) { editing = false }
        }
    }
}

/** Who plays today: tap a giant in or out; at least one stays. */
@Composable
fun WhoLine(w: World, onChange: (Set<Long>) -> Unit) {
    val on = w.playing.map { it.id }.toSet()
    Row(Modifier.fillMaxWidth().padding(vertical = 4.dp), horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
        Text(tr("Играют:", "Playing:"), style = T.small)
        for (c in w.children) {
            val sel = c.id in on
            Box(
                Modifier.clip(RoundedCornerShape(14.dp)).background(if (sel) C.teal else C.paper)
                    .border(1.dp, if (sel) C.tealDeep else C.paperEdge, RoundedCornerShape(14.dp))
                    .clickable { if (!sel) onChange(on + c.id) else if (on.size > 1) onChange(on - c.id) }
                    .padding(horizontal = 12.dp, vertical = 7.dp),
            ) {
                Text((if (sel) "✓ " else "") + c.name.ifBlank { tr("великан", "giant") } + " · " + ageShort(c.months), style = T.small.copy(color = if (sel) C.paper else C.ink), maxLines = 1)
            }
        }
    }
}

/** «2 г.», «1 г. 8 м.» – short enough for a chip. */
fun ageShort(m: Int) = when {
    m < 12 -> tr("$m мес.", "${m}m")
    m < 24 && m % 12 != 0 -> tr("1 г. ${m % 12} м.", "1y ${m % 12}m")
    else -> tr("${m / 12} " + plural((m / 12).toLong(), "год", "года", "лет"), "${m / 12}y")
}

@Composable
private fun FilterLine(f: Filters, onClick: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().padding(vertical = 4.dp).label(14.dp).clickable(onClick = onClick).padding(horizontal = 12.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(if (f.energy == 0) Ic.MOON else Ic.SUN, C.ink, 18.dp)
        Spacer(Modifier.width(8.dp))
        Text(listOf(timeText(f.time), energyText(f.energy), messText(f.mess), placeText(f.place)).joinToString(" · "), style = T.small.copy(color = C.ink), modifier = Modifier.weight(1f), maxLines = 1)
        Text(tr("изменить", "change"), style = T.small.copy(color = C.brick))
    }
}

@Composable
fun Filters(f: Filters, onChange: (Filters) -> Unit) {
    Text(tr("Что у нас сейчас", "What we have now"), style = T.title)
    Section(tr("Время", "Time"))
    Choice(listOf(10 to minutes(10), 20 to minutes(20), 40 to minutes(40), 0 to tr("не важно", "any")), f.time) { onChange(f.copy(time = it)) }
    Section(tr("Силы у взрослого", "Grown-up's strength"))
    Choice(listOf(0 to tr("лежу 🛋", "lying down 🛋"), 1 to tr("норм 🙂", "fine 🙂"), 2 to tr("давай! 🔥", "let's go! 🔥")), f.energy) { onChange(f.copy(energy = it)) }
    Section(tr("Беспорядок", "Mess"))
    Choice(listOf(0 to tr("чисто", "clean"), 1 to tr("немного", "a little"), 2 to tr("хоть потоп", "anything goes")), f.mess) { onChange(f.copy(mess = it)) }
    Section(tr("Где", "Where"))
    Choice(listOf("home" to tr("дома", "home"), "out" to tr("на улице", "outside"), "road" to tr("в дороге", "on the go")), f.place) { onChange(f.copy(place = it)) }
}

/** The resident holding up the note, and the note itself. */
@Composable
private fun OneNote(r: Request, modifier: Modifier) {
    Column(modifier.padding(vertical = 6.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        Person(r.folk.ask, 170.dp)
        Text(r.folk.title, style = T.h3, modifier = Modifier.label(10.dp).padding(horizontal = 12.dp, vertical = 2.dp))
        Spacer(Modifier.height(12.dp))
        Column(Modifier.fillMaxWidth().rotate(-1f).note().padding(horizontal = 20.dp, vertical = 16.dp)) {
            Text("«${r.ask}»", style = T.note)
            Spacer(Modifier.height(12.dp))
            Text(r.title, style = T.title)
            Spacer(Modifier.height(6.dp))
            Facts(r)
        }
    }
}

@Composable
fun Facts(r: Request) {
    val bits = buildList {
        add("⏱ " + minutes(r.minutes))
        if (r.prep > 0) add(tr("подготовка ${r.prep}", "prep ${r.prep}"))
        add(when (r.mess) { 0 -> tr("чисто", "clean"); 1 -> tr("немного мусора", "some mess"); else -> tr("будет грязно", "messy") })
        if (r.energy == 0) add(tr("можно лёжа", "lying down"))
    }
    Text(bits.joinToString(" · "), style = T.small)
    if (r.needs.isNotEmpty()) {
        Spacer(Modifier.height(8.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) { for (s in r.needs.take(6)) Pic(s.pic, Modifier.size(34.dp)) }
    }
}

/** Three notes side by side: pick one. */
@Composable
private fun Spread(modifier: Modifier, list: List<Request>, onPick: (Request) -> Unit) {
    Column(modifier.verticalScroll(rememberScrollState()).padding(vertical = 8.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(tr("Какую возьмём?", "Which one?"), style = T.title)
        list.forEachIndexed { i, r ->
            Row(
                Modifier.fillMaxWidth().rotate(if (i % 2 == 0) -0.8f else 0.8f).note().clickable { onPick(r) }.padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Person(r.folk.ask, 76.dp, bob = false)
                Spacer(Modifier.width(10.dp))
                Column(Modifier.weight(1f)) {
                    Text(r.title, style = T.h3)
                    Text(r.folk.title, style = T.tiny)
                    Spacer(Modifier.height(4.dp))
                    Text("⏱ " + minutes(r.minutes) + " · " + messText(r.mess), style = T.small)
                }
            }
        }
    }
}

@Composable
private fun Empty(modifier: Modifier, onFilters: () -> Unit, onPantry: () -> Unit) {
    Column(modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        Person(app.giant.domain.Mayor.ask, 150.dp)
        Spacer(Modifier.height(10.dp))
        Text(tr("Под такие условия записок нет", "No notes fit right now"), style = T.title, textAlign = TextAlign.Center)
        Spacer(Modifier.height(6.dp))
        Text(tr("Попробуйте дать больше времени или беспорядка – или отметьте в кладовке, что ещё есть дома.", "Try more time or more mess – or tick what else you have in the pantry."), style = T.italic, textAlign = TextAlign.Center)
        Spacer(Modifier.height(16.dp))
        Btn(tr("Изменить условия", "Change conditions"), Modifier.fillMaxWidth(), onClick = onFilters)
        Spacer(Modifier.height(8.dp))
        Ghost(tr("Открыть кладовку", "Open the pantry"), Modifier.fillMaxWidth(), onClick = onPantry)
    }
}

/**
 * Getting ready: what to put out (tap to tick; «нет дома» moves a supply to the shopping list and
 * brings another note), the steps, a tip, and «Начали!».
 */
@Composable
fun PrepScreen(store: Store, w: World, id: String) {
    val r = Requests.of(id) ?: run { Ui.back(); return }
    var ticked by remember { mutableStateOf(setOf<Supply>()) }
    var missing by remember { mutableStateOf<Supply?>(null) }
    Box(Modifier.fillMaxSize().background(C.paper)) {
        Pic("bg_paper", Modifier.fillMaxSize(), scale = ContentScale.Crop)
        Column(Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding().padding(horizontal = 18.dp, vertical = 6.dp)) {
            TopBar(r.title, r.folk.title, onBack = { Ui.back() })
            Column(Modifier.weight(1f).verticalScroll(rememberScrollState())) {
                if (r.needs.isNotEmpty() || r.extra.isNotEmpty()) Section(tr("Приготовьте", "Put out"))
                for (s in r.needs) SupplyRow(s, s in ticked, onTick = { ticked = if (s in ticked) ticked - s else ticked + s }, onMissing = { missing = s })
                for (s in r.extra) SupplyRow(s, s in ticked, extra = true, onTick = { ticked = if (s in ticked) ticked - s else ticked + s }, onMissing = null)
                Section(tr("Как играть", "How to play"))
                r.steps.forEachIndexed { i, st ->
                    Row(Modifier.padding(vertical = 5.dp)) {
                        Box(Modifier.size(26.dp).clip(CircleShape).background(C.mustard), contentAlignment = Alignment.Center) { Text("${i + 1}", style = T.uiM.copy(color = C.paper)) }
                        Spacer(Modifier.width(10.dp))
                        Text(st, style = T.body, modifier = Modifier.weight(1f))
                    }
                }
                if (w.playing.size > 1) {
                    Section(tr("Вместе", "Together"))
                    Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).background(C.mustard.copy(alpha = 0.18f)).padding(12.dp)) {
                        Text("👫", style = T.body)
                        Spacer(Modifier.width(8.dp))
                        Text(togetherHint(r, w.playing), style = T.body.copy(color = C.ink))
                    }
                }
                if (r.tip.isNotEmpty()) {
                    Spacer(Modifier.height(10.dp))
                    Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).background(C.sageLight).padding(12.dp)) {
                        Icon(Ic.STAR, C.ink, 18.dp)
                        Spacer(Modifier.width(8.dp))
                        Text(r.tip, style = T.italic.copy(color = C.ink))
                    }
                }
                Spacer(Modifier.height(10.dp))
                Text(
                    tr("Уже поиграли без таймера? Записать", "Already played without the timer? Log it"),
                    style = T.small.copy(color = C.brick),
                    modifier = Modifier.clip(RoundedCornerShape(8.dp)).clickable {
                        store.start(r.id, System.currentTimeMillis() - r.minutes * 60_000L); Draw.clear()
                        Ui.replace(Screen.Finish)
                    }.padding(vertical = 8.dp),
                )
            }
            Btn(tr("Начали!", "Start!"), Modifier.fillMaxWidth()) {
                store.start(r.id); Draw.clear()
                Ui.home(); Ui.go(Screen.Play)
            }
        }
        Sheet(missing != null, { missing = null }) {
            val s = missing ?: return@Sheet
            Text(tr("${s.title} нет дома?", "No ${s.title.lowercase()} at home?"), style = T.title)
            Spacer(Modifier.height(6.dp))
            Text(tr("Уберу из кладовки и запишу в список покупок. А вам пришлют другую записку.", "I'll take it off the shelf and add it to the shopping list. And you'll get another note."), style = T.italic)
            Spacer(Modifier.height(14.dp))
            Btn(tr("Да, другую записку", "Yes, another note"), Modifier.fillMaxWidth()) {
                store.runOut(s.id); missing = null
                Ui.back()
            }
            Spacer(Modifier.height(8.dp))
            Ghost(tr("Обойдёмся без него", "We'll manage without"), Modifier.fillMaxWidth()) { missing = null }
        }
    }
}

/** How to make one note work for several giants: turns, own sets, or the older one helping. */
fun togetherHint(r: Request, kids: List<app.giant.data.Child>): String {
    val byAge = kids.sortedByDescending { it.months }
    fun n(c: app.giant.data.Child) = c.name.ifBlank { tr("великан", "giant") }
    val old = byAge.first(); val young = byAge.last()
    val gap = old.months - young.months
    val names = byAge.joinToString(", ") { n(it) }
    val parts = mutableListOf<String>()
    if (r.id in Picker.TOGETHER) parts += tr(
        "Эта игра как раз на компанию. Играйте по очереди: $names – и вы следите, чтобы ходов было поровну.",
        "This one is made for company. Take turns: $names – you keep the turns fair.",
    ) else if (r.needs.isNotEmpty()) parts += tr(
        "Дайте каждому свой лист, свой комок, свою кучку – общими пусть будут только краски и клей посередине. В конце сфотографируйте обе работы вместе – в город они переедут рядом.",
        "Give each one their own sheet, lump or pile – only paints and glue are shared in the middle. Photograph both crafts together at the end – they move to town side by side.",
    ) else parts += tr(
        "Делайте вместе: один начинает, другой продолжает, потом наоборот.",
        "Do it together: one starts, the other carries on, then swap.",
    )
    if (!r.fitsAge(old.months)) parts += tr(
        "Записка рассчитана на младших – ${n(old)} будет помощником: показывает, подаёт, проверяет.",
        "The note is for the little ones – ${n(old)} is the helper: shows, hands things, checks.",
    ) else if (gap >= 18) parts += tr(
        "${n(old)} постарше – пусть показывает каждый шаг. ${n(young)} сделает по-своему, и это тоже правильно.",
        "${n(old)} is older – let them show each step. ${n(young)} will do it their own way, and that's right too.",
    )
    return parts.joinToString(" ")
}

@Composable
private fun SupplyRow(s: Supply, on: Boolean, extra: Boolean = false, onTick: () -> Unit, onMissing: (() -> Unit)?) {
    Row(
        Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).clickable(onClick = onTick).padding(vertical = 4.dp, horizontal = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            Modifier.size(26.dp).clip(RoundedCornerShape(7.dp)).background(if (on) C.teal else C.paper).border(1.5.dp, if (on) C.tealDeep else C.paperEdge, RoundedCornerShape(7.dp)),
            contentAlignment = Alignment.Center,
        ) { if (on) Icon(Ic.CHECK, C.paper, 18.dp) }
        Spacer(Modifier.width(10.dp))
        Pic(s.pic, Modifier.size(40.dp))
        Spacer(Modifier.width(10.dp))
        Column(Modifier.weight(1f)) {
            Text(s.title, style = T.ui.copy(color = if (on) C.ink2 else C.ink))
            if (extra) Text(tr("если есть", "if you have it"), style = T.tiny)
        }
        if (onMissing != null) Text(
            tr("нет дома", "don't have"), style = T.tiny.copy(color = C.brick),
            modifier = Modifier.clip(RoundedCornerShape(8.dp)).clickable(onClick = onMissing).padding(8.dp),
        )
    }
}
