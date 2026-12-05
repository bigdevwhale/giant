package app.giant.ui.journal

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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import app.giant.data.Session
import app.giant.data.Store
import app.giant.data.World
import app.giant.domain.DAY
import app.giant.domain.Lang
import app.giant.domain.Requests
import app.giant.domain.dayName
import app.giant.domain.dayStart
import app.giant.domain.duration
import app.giant.domain.hourOf
import app.giant.domain.tr
import app.giant.domain.weekStart
import app.giant.ui.Ui
import app.giant.ui.kit.C
import app.giant.ui.kit.Ic
import app.giant.ui.kit.Icon
import app.giant.ui.kit.Photo
import app.giant.ui.kit.Pic
import app.giant.ui.kit.Section
import app.giant.ui.kit.T
import app.giant.ui.kit.TopBar
import app.giant.ui.kit.note
import app.giant.ui.town.RATING

private val DOW_RU = listOf("пн", "вт", "ср", "чт", "пт", "сб", "вс")
private val DOW_EN = listOf("Mo", "Tu", "We", "Th", "Fr", "Sa", "Su")

/**
 * When and how long: this week as seven stamped days, what the notebook has noticed about this
 * child (best time of day, how long the attention holds, what's loved), and every play by day.
 */
@Composable
fun JournalScreen(store: Store, w0: World) {
    val now = remember { System.currentTimeMillis() }
    // with several giants: everyone, or one of them (joint plays count for each who took part)
    var kid by remember { mutableStateOf<Long?>(null) }
    val w = kid?.let { id -> w0.copy(sessions = w0.sessions.filter { it.with(id) }) } ?: w0
    Box(Modifier.fillMaxSize().background(C.paper)) {
        Pic("bg_paper", Modifier.fillMaxSize(), scale = ContentScale.Crop)
        Column(Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding().padding(horizontal = 16.dp, vertical = 6.dp)) {
            TopBar(tr("Журнал", "Journal"), tr("Всего: ${duration(w.sessions.sumOf { it.active })}", "In all: ${duration(w.sessions.sumOf { it.active })}")) { Ui.back() }
            if (w0.children.size > 1) {
                Row(Modifier.fillMaxWidth().padding(bottom = 6.dp), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Tab(tr("Все", "All"), kid == null) { kid = null }
                    for (c in w0.children) Tab(c.name.ifBlank { tr("великан", "giant") }, kid == c.id) { kid = c.id }
                }
            }
            Week(w, now)
            Spacer(Modifier.height(8.dp))
            Noticed(w, now)
            LazyColumn(Modifier.weight(1f)) {
                val byDay = w.sessions.sortedByDescending { it.end }.groupBy { dayStart(it.end) }
                if (byDay.isEmpty()) item {
                    Text(tr("Здесь появятся ваши занятия: когда, сколько и как прошло.", "Your plays will appear here: when, how long and how it went."), style = T.italic, modifier = Modifier.padding(top = 20.dp))
                }
                for ((day, list) in byDay) {
                    item(key = "d$day") { Section(dayName(day, now) + " · " + duration(list.sumOf { it.active })) }
                    items(list, key = { it.id }) { s -> Line(store, s, if (w0.children.size > 1 && kid == null) w0.names(w0.kidsOf(s)) else "") }
                }
            }
        }
    }
}

@Composable
private fun Week(w: World, now: Long) {
    val start = weekStart(now)
    val days = w.playDays(now)
    Column(Modifier.fillMaxWidth().rotate(-0.5f).note().padding(12.dp)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            for (i in 0..6) {
                val d0 = start + i * DAY
                val list = w.sessions.filter { dayStart(it.end) == dayStart(d0 + DAY / 2) }
                val today = dayStart(now) == dayStart(d0 + DAY / 2)
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(if (Lang.ru) DOW_RU[i] else DOW_EN[i], style = T.tiny.copy(color = if (today) C.brick else C.ink2))
                    Box(Modifier.size(34.dp), contentAlignment = Alignment.Center) {
                        if (list.isNotEmpty()) Icon(Ic.STAR, C.ink, 24.dp)
                        else Box(Modifier.size(10.dp).clip(CircleShape).background(C.paperEdge))
                    }
                    Text(if (list.isEmpty()) " " else "${list.sumOf { it.active } / 60_000}′", style = T.tiny)
                }
            }
        }
        Spacer(Modifier.height(6.dp))
        Text(
            when {
                days >= 4 -> tr("На этой неделе в городе праздник!", "Festival in town this week!")
                else -> tr("Дней с игрой: $days. До праздника ещё ${4 - days}.", "Days of play: $days. ${4 - days} more to the festival.")
            },
            style = T.small.copy(color = C.ink), textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth(),
        )
    }
}

/** What the notebook noticed: plain sentences, only when there's enough to say. */
@Composable
private fun Noticed(w: World, now: Long) {
    val lines = buildList {
        val s = w.sessions.filter { it.rating >= 0 }
        if (s.size >= 5) {
            val parts = s.groupBy { when (hourOf(it.start)) { in 5..11 -> 0; in 12..16 -> 1; else -> 2 } }
            val best = parts.maxByOrNull { (_, v) -> v.map { it.active }.average() * (1 + v.count { it.rating == 2 } * 0.2) }?.key
            if (best != null) add(tr("Лучше всего играется ", "Play goes best ") + when (best) {
                0 -> tr("утром", "in the morning"); 1 -> tr("днём", "in the afternoon"); else -> tr("вечером", "in the evening")
            })
            val month = s.filter { now - it.end < 30 * DAY }
            val before = s.filter { now - it.end in (30 * DAY)..(60 * DAY) }
            if (month.size >= 3) {
                val avg = month.map { it.active }.average().toLong()
                var line = tr("Внимание держится в среднем ", "Attention holds on average ") + duration(avg)
                if (before.size >= 3) {
                    val b = before.map { it.active }.average().toLong()
                    if (avg > b + 60_000) line += tr(" – месяц назад было ${duration(b)}", " – a month ago it was ${duration(b)}")
                }
                add(line)
            }
            val loved = s.filter { it.rating == 2 }.mapNotNull { it.folk }.groupingBy { it }.eachCount().maxByOrNull { it.value }
            if (loved != null && loved.value >= 2) add(tr("Больше всего нравится: ", "Loved most: ") + loved.key.about.lowercase())
        }
    }
    if (lines.isEmpty()) return
    Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).background(C.sageLight).padding(12.dp)) {
        for (l in lines) Text("· $l", style = T.ui, modifier = Modifier.padding(vertical = 2.dp))
    }
}

@Composable
private fun Tab(text: String, on: Boolean, onClick: () -> Unit) {
    Box(
        Modifier.clip(RoundedCornerShape(14.dp)).background(if (on) C.teal else C.paper)
            .border(1.dp, if (on) C.tealDeep else C.paperEdge, RoundedCornerShape(14.dp))
            .clickable(onClick = onClick).padding(horizontal = 14.dp, vertical = 7.dp),
    ) { Text(text, style = T.small.copy(color = if (on) C.paper else C.ink), maxLines = 1) }
}

@Composable
private fun Line(store: Store, s: Session, who: String) {
    val r = Requests.of(s.req)
    Row(
        Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).clickable { Ui.photo = s.id }.padding(vertical = 6.dp, horizontal = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(Modifier.size(48.dp).clip(RoundedCornerShape(6.dp)).background(Color.White).padding(2.dp), contentAlignment = Alignment.Center) {
            if (s.photo.isNotEmpty()) Photo(store.photo(s.photo), Modifier.fillMaxSize(), max = 160)
            else r?.folk?.let { Pic(it.joy, Modifier.fillMaxSize()) }
        }
        Spacer(Modifier.width(10.dp))
        Column(Modifier.weight(1f)) {
            Text(r?.title ?: s.req, style = T.uiM, maxLines = 1)
            if (who.isNotEmpty()) Text(who, style = T.tiny.copy(color = C.teal), maxLines = 1)
            Text(java.text.SimpleDateFormat("HH:mm", java.util.Locale.getDefault()).format(java.util.Date(s.start)) + " · " + duration(s.active) + (if (s.away > 60_000) tr(" · перерывы ${duration(s.away)}", " · away ${duration(s.away)}") else ""), style = T.tiny)
        }
        Text(RATING[s.rating.coerceIn(0, 2)], style = T.h3)
    }
}
