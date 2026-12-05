package app.giant.ui.town

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import app.giant.data.Session
import app.giant.data.Store
import app.giant.data.World
import app.giant.domain.Folk
import app.giant.domain.Lang
import app.giant.domain.Mayor
import app.giant.domain.Requests
import app.giant.domain.crafts
import app.giant.domain.dayName
import app.giant.domain.duration
import app.giant.domain.thanks
import app.giant.domain.tr
import app.giant.ui.Screen
import app.giant.ui.Ui
import app.giant.ui.kit.Btn
import app.giant.ui.kit.C
import app.giant.ui.kit.Faded
import app.giant.ui.kit.Ghost
import app.giant.ui.kit.Ic
import app.giant.ui.kit.Icon
import app.giant.ui.kit.Person
import app.giant.ui.kit.Photo
import app.giant.ui.kit.Pic
import app.giant.ui.kit.Sheet
import app.giant.ui.kit.T
import app.giant.ui.kit.note

/** Faces for a play's rating: didn't go, fine, couldn't tear away. */
val RATING = listOf("😐", "🙂", "😍")

@Composable
fun BoxScope.Overlays(store: Store, w: World) {
    ResidentSheet(store, w)
    Sheet(Ui.help, { Ui.help = false }) { Help() }
    Ui.thanks?.let { id -> w.sessions.firstOrNull { it.id == id }?.let { ThanksCard(store, it) } }
    Ui.outcome?.let { OutcomeCard(it) }
    Ui.photo?.let { id -> w.sessions.firstOrNull { it.id == id }?.let { PhotoView(store, it) } }
}

@Composable
private fun BoxScope.ResidentSheet(store: Store, w: World) {
    val f = Ui.resident
    Sheet(f != null, { Ui.resident = null }) {
        if (f == null) return@Sheet
        val lives = f in w.living
        val crafts = w.crafts(f)
        Row(verticalAlignment = Alignment.CenterVertically) {
            Person(if (crafts.isNotEmpty()) f.joy else f.ask, 110.dp, filter = if (lives) null else Faded)
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(f.title, style = T.title)
                Text(f.about, style = T.italic)
                Spacer(Modifier.height(4.dp))
                Text(
                    if (!lives) tr("Переедет в город, когда там будет ${crafts(f.arrive)}", "Moves to town when it has ${crafts(f.arrive)}")
                    else if (crafts.isEmpty()) tr("Пока ничего не получал{|а}", "Hasn't had anything yet").g(f)
                    else tr("Сделано для н${if (f.she) "её" else "его"}: ${crafts(crafts.size)} · ${duration(crafts.sumOf { it.active })}", "Made for ${if (f.she) "her" else "him"}: ${crafts(crafts.size)} · ${duration(crafts.sumOf { it.active })}"),
                    style = T.small,
                )
            }
        }
        if (crafts.isNotEmpty()) {
            Spacer(Modifier.height(12.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                items(crafts, key = { it.id }) { s -> CraftThumb(store, s) }
            }
        }
        Spacer(Modifier.height(14.dp))
        if (lives) {
            Btn(tr("Попросить записку у ${f.nameOnlyDat()}", "Ask ${f.nameOnly} for a note"), Modifier.fillMaxWidth()) {
                Ui.resident = null
                Ui.go(Screen.Note(f))
            }
        }
    }
}

private fun String.g(f: Folk) = replace("{|а}", if (f.she) "а" else "")
private fun Folk.nameOnlyDat() = if (!Lang.ru) nameOnly else when (this) {
    Folk.PAINTER -> "Охры"; Folk.POSTMAN -> "Штемпеля"; Folk.TAILOR -> "Булавки"; Folk.POTTER -> "Комка"; Folk.BUILDER -> "Каски"
    Folk.LIBRARIAN -> "Закладки"; Folk.LAMPLIGHTER -> "Фитиля"; Folk.BAKER -> "Плюшки"; Folk.GARDENER -> "Ростка"; Folk.MUSICIAN -> "Трели"
    Folk.FIREFIGHTER -> "Искры"; Folk.DOCTOR -> "Пилюли"; Folk.INVENTOR -> "Винтика"; Folk.SAILOR -> "Якоря"
}

/** A craft as a little photo card, or a drawn tag when there's no photo. */
@Composable
private fun CraftThumb(store: Store, s: Session) {
    val r = Requests.of(s.req)
    Column(Modifier.width(96.dp).clickable { Ui.photo = s.id }, horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            Modifier.size(90.dp).shadow(2.dp, RoundedCornerShape(3.dp)).background(Color.White).padding(4.dp),
            contentAlignment = Alignment.Center,
        ) {
            if (s.photo.isNotEmpty()) Photo(store.photo(s.photo), Modifier.fillMaxSize(), max = 300)
            else Box(Modifier.fillMaxSize().background(C.paper2), contentAlignment = Alignment.Center) { Text(RATING[s.rating.coerceIn(0, 2)], style = T.big) }
        }
        Spacer(Modifier.height(4.dp))
        Text(r?.title ?: "", style = T.tiny.copy(color = C.ink), maxLines = 1, textAlign = TextAlign.Center)
        Text(dayName(s.end), style = T.tiny, maxLines = 1)
    }
}

/** A centred card over a dark scrim. */
@Composable
private fun BoxScope.Card(onClose: () -> Unit, content: @Composable () -> Unit) {
    BackHandler(onBack = onClose)
    Box(Modifier.fillMaxSize().background(C.scrim).clickable(remember { MutableInteractionSource() }, null, onClick = onClose))
    AnimatedVisibility(true, Modifier.align(Alignment.Center), enter = fadeIn() + scaleIn(initialScale = 0.9f), exit = fadeOut()) {
        Box(Modifier.padding(24.dp).clickable(remember { MutableInteractionSource() }, null) {}) { content() }
    }
}

@Composable
private fun BoxScope.ThanksCard(store: Store, s: Session) {
    val f = s.folk ?: return
    val r = Requests.of(s.req)
    val close = { store.thanked(s.id); Ui.thanks = null }
    Card(close) {
        Column(Modifier.rotate(-1.2f).note().padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Person(f.joy, 120.dp)
            Text(f.title, style = T.h3)
            Spacer(Modifier.height(8.dp))
            Text("«${thanks(r?.becomes ?: "")}»", style = T.note, textAlign = TextAlign.Center)
            if (s.photo.isNotEmpty()) {
                Spacer(Modifier.height(10.dp))
                Photo(store.photo(s.photo), Modifier.size(140.dp).rotate(3f).shadow(3.dp).background(Color.White).padding(4.dp), max = 400)
            }
            Spacer(Modifier.height(14.dp))
            Btn(tr("Пожалуйста!", "You're welcome!"), Modifier.fillMaxWidth(), onClick = close)
        }
    }
}

@Composable
private fun BoxScope.OutcomeCard(o: app.giant.data.Outcome) {
    val close = { Ui.outcome = null }
    Card(close) {
        Column(Modifier.note().padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            val f = o.arrived
            if (f != null) {
                Row(verticalAlignment = Alignment.Bottom) {
                    Person(Mayor.joy, 90.dp, bob = false)
                    Person(f.joy, 130.dp)
                }
                Text(tr("Новосёл!", "A newcomer!"), style = T.big)
                Spacer(Modifier.height(6.dp))
                Text(
                    if (Lang.ru) "${Mayor.name}: «В город ${f.g("переехал", "переехала")} ${f.title}! Теперь ${f.g("он", "она")} тоже будет присылать записки, а по ${f.g("его", "её")} части: ${f.about.lowercase()}.»"
                    else "${Mayor.name}: “${f.title} has moved to town! Expect notes from ${if (f.she) "her" else "him"} too: ${f.about.lowercase()}.”",
                    style = T.body, textAlign = TextAlign.Center,
                )
            } else {
                Person(Mayor.joy, 130.dp)
                Text(tr("Праздник в городе!", "Festival in town!"), style = T.big, textAlign = TextAlign.Center)
                Spacer(Modifier.height(6.dp))
                Text(
                    tr("${Mayor.name}: «Четыре дня игр за неделю! Весь город развесил флажки, а над ратушей поднимаем ещё один вымпел.»",
                        "${Mayor.name}: “Four days of play this week! The whole town hung out bunting, and the hall raises another pennant.”"),
                    style = T.body, textAlign = TextAlign.Center,
                )
            }
            Spacer(Modifier.height(14.dp))
            Btn(tr("Ура!", "Hooray!"), Modifier.fillMaxWidth(), onClick = close)
        }
    }
}

@Composable
private fun BoxScope.PhotoView(store: Store, s: Session) {
    val r = Requests.of(s.req)
    BackHandler { Ui.photo = null }
    Box(Modifier.fillMaxSize().background(Color(0xEE15110D)).clickable(remember { MutableInteractionSource() }, null) { Ui.photo = null })
    Column(Modifier.align(Alignment.Center).fillMaxWidth().statusBarsPadding().navigationBarsPadding().padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        if (s.photo.isNotEmpty()) Photo(store.photo(s.photo), Modifier.fillMaxWidth().aspectRatio(0.8f).clip(RoundedCornerShape(6.dp)), max = 1600, scale = ContentScale.Fit)
        Spacer(Modifier.height(12.dp))
        Text(r?.title ?: "", style = T.title.copy(color = C.paper))
        Text("${dayName(s.end)} · ${duration(s.active)} · ${RATING[s.rating.coerceIn(0, 2)]}" + (s.folk?.let { " · ${it.title}" } ?: ""), style = T.small.copy(color = C.paper2))
        if (s.note.isNotEmpty()) Text("«${s.note}»", style = T.italic.copy(color = C.paper2), textAlign = TextAlign.Center)
        Spacer(Modifier.height(16.dp))
        Ghost(tr("Закрыть", "Close")) { Ui.photo = null }
    }
}

@Composable
private fun Help() {
    Text(tr("Как тут всё устроено", "How it works"), style = T.title)
    Spacer(Modifier.height(8.dp))
    val lines = listOf(
        Ic.NOTE to tr("Нажмите «Что сегодня?» – кто-нибудь из жителей пришлёт записку с затеей. Выбирать не нужно.", "Tap “What today?” – a townsperson sends a note with an activity. No choosing needed."),
        Ic.PANTRY to tr("В кладовке отметьте, что есть дома. Затеи подбираются только под ваши материалы.", "Tick what you have in the pantry. Notes only ask for what's at home."),
        Ic.TIMER to tr("Таймер считает, сколько играли. Если малыш отвлёкся, нажмите «Убежал» – это время не считается.", "The timer counts play. If the little one wanders off, tap “Ran off” – that time isn't counted."),
        Ic.CAMERA to tr("Сфотографируйте поделку – она появится у дома жителя. На другой день придёт «спасибо».", "Photograph the craft – it appears by the resident's house. A thank-you comes the next day."),
        Ic.TOWN to tr("Чем больше поделок, тем больше жителей переезжает в город. Четыре дня игр за неделю – праздник.", "The more crafts, the more folk move in. Four days of play in a week – a festival."),
    )
    for ((ic, t) in lines) {
        Row(Modifier.padding(vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(ic, C.ink, 26.dp)
            Spacer(Modifier.width(12.dp))
            Text(t, style = T.ui)
        }
    }
}
