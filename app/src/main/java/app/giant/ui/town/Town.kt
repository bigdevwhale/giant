package app.giant.ui.town

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import app.giant.data.Store
import app.giant.data.World
import app.giant.domain.Folk
import app.giant.domain.Lang
import app.giant.domain.Mayor
import app.giant.domain.Requests
import app.giant.domain.ageText
import app.giant.domain.clock
import app.giant.domain.plural
import app.giant.domain.tr
import app.giant.ui.Screen
import app.giant.ui.Ui
import app.giant.ui.kit.Btn
import app.giant.ui.kit.C
import app.giant.ui.kit.Faded
import app.giant.ui.kit.Ic
import app.giant.ui.kit.Icon
import app.giant.ui.kit.Pic
import app.giant.ui.kit.Photo
import app.giant.ui.kit.Round
import app.giant.ui.kit.Still
import app.giant.ui.kit.T
import app.giant.ui.kit.Tool
import app.giant.ui.kit.label
import kotlinx.coroutines.delay

/** Where the mayor's town hall stands on the rug (fractions of the picture). */
private const val HALL_X = 0.50f
private const val HALL_Y = 0.25f
/** The town picture's size (art/sheets/bg_town.png). */
private const val BG_W = 941f
private const val BG_H = 1672f

/**
 * The town on the rug under the bed. Every resident's house stands at its place; the latest craft
 * made for them leans by the door, a thank-you note floats over the roof the day after.
 * The note button at the bottom is the whole app in one tap.
 */
@Composable
fun TownScreen(store: Store, w: World) {
    val now = remember { System.currentTimeMillis() }
    val thanks = w.thanks(now)
    BoxWithConstraints(Modifier.fillMaxSize().background(C.sage)) {
        // the picture is cropped to fill: find where a point of it lands on the screen
        val s = maxOf(maxWidth.value / BG_W, maxHeight.value / BG_H)
        val ox = (maxWidth.value - BG_W * s) / 2
        val oy = (maxHeight.value - BG_H * s) / 2
        fun at(x: Float, y: Float) = Pair((ox + x * BG_W * s).dp, (oy + y * BG_H * s).dp)
        val house = (BG_W * s * 0.17f).dp

        Pic("bg_town", Modifier.fillMaxSize(), scale = ContentScale.Crop)
        if (w.festivalNow(now)) Bunting(Modifier.fillMaxWidth().padding(top = (oy + 0.115f * BG_H * s).dp))

        // the mayor's hall
        val (hx, hy) = at(HALL_X, HALL_Y)
        HouseAt(Mayor.house, hx, hy, house * 1.05f, label = tr("Ратуша", "Town hall"), flags = w.festivals.size) {
            Ui.help = true
        }
        // residents, back to front
        for (f in w.living.sortedBy { it.y }) {
            val (x, y) = at(f.x, f.y)
            val last = w.crafts(f).firstOrNull()
            val note = thanks.firstOrNull { it.folk == f }
            HouseAt(
                f.house, x, y, house, label = f.nameOnly,
                photo = last?.photo?.takeIf { it.isNotEmpty() }?.let { store.photo(it) },
                envelope = note != null, glow = last != null && last.id == Ui.fresh,
            ) { if (note != null) Ui.thanks = note.id else Ui.resident = f }
        }
        // the next newcomer's plot: a faded house and how many requests are left
        Folk.next(w.done)?.let { f ->
            val (x, y) = at(f.x, f.y)
            HouseAt(f.house, x, y, house, label = tr("ещё ${f.arrive - w.done}", "${f.arrive - w.done} more"), faded = true) { Ui.resident = f }
        }

        // top: who the giant is, settings
        Row(Modifier.fillMaxWidth().statusBarsPadding().padding(horizontal = 14.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
            val c = w.child!!
            val many = w.children.size > 1
            Column(Modifier.weight(1f, fill = false).label(14.dp).clickable { Ui.go(Screen.Settings) }.padding(horizontal = 14.dp, vertical = 6.dp)) {
                Text(
                    if (many) tr("Великаны ", "Giants ") + w.names(w.children) else if (Lang.ru) "Великан ${c.name}" else "Giant ${c.name}",
                    style = T.h3, maxLines = 1, overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis,
                )
                Text((if (many) "" else ageText(c.birth) + " · ") + tr("${w.done} ${plural(w.done.toLong(), "поделка", "поделки", "поделок")} в городе", "${w.done} in town"), style = T.tiny)
            }
            Spacer(Modifier.weight(0.01f))
            Spacer(Modifier.width(8.dp))
            Round(Ic.HELP, size = 42.dp) { Ui.help = true }
            Spacer(Modifier.width(8.dp))
            Round(Ic.GEAR, size = 42.dp) { Ui.go(Screen.Settings) }
        }

        // a play still going on
        w.running?.let { r ->
            var t by remember { mutableLongStateOf(System.currentTimeMillis()) }
            LaunchedEffect(r) { while (true) { t = System.currentTimeMillis(); delay(1000) } }
            Row(
                Modifier.align(Alignment.TopCenter).statusBarsPadding().padding(top = 70.dp).label(18.dp, C.mustardLight)
                    .clickable { Ui.go(Screen.Play) }.padding(horizontal = 16.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(Ic.TIMER, C.ink, 20.dp)
                Spacer(Modifier.width(8.dp))
                Text((Requests.of(r.req)?.title ?: "") + " · " + clock(r.active(t)), style = T.uiM)
            }
        }

        // bottom: pantry, the note, journal
        Row(
            Modifier.align(Alignment.BottomCenter).fillMaxWidth().navigationBarsPadding().padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.Bottom, horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Tool(Ic.PANTRY, tr("Кладовка", "Pantry"), badge = w.shopping.size) { Ui.go(Screen.Pantry) }
            NoteButton(Modifier.weight(1f).padding(horizontal = 10.dp)) {
                if (w.running != null) Ui.go(Screen.Play) else Ui.go(Screen.Note())
            }
            Tool(Ic.JOURNAL, tr("Журнал", "Journal")) { Ui.go(Screen.Journal) }
        }
    }
}

/** The big «a note from town» button: a folded note that wiggles a little. */
@Composable
private fun NoteButton(modifier: Modifier, onClick: () -> Unit) {
    val a = if (Still.on) 0f else {
        val t = rememberInfiniteTransition(label = "wiggle")
        val v by t.animateFloat(-2.5f, 2.5f, infiniteRepeatable(tween(900, easing = FastOutSlowInEasing), RepeatMode.Reverse), label = "a")
        v
    }
    Column(modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        Box(Modifier.rotate(a)) {
            Btn(tr("Что сегодня?", "What today?"), Modifier.fillMaxWidth(), onClick = onClick)
            Box(Modifier.align(Alignment.TopStart).offset((-6).dp, (-14).dp)) { Icon(Ic.NOTE, C.ink, 30.dp) }
        }
    }
}

@Composable
private fun HouseAt(
    pic: String, x: Dp, y: Dp, size: Dp, label: String,
    photo: java.io.File? = null, envelope: Boolean = false, glow: Boolean = false, faded: Boolean = false, flags: Int = 0,
    onClick: () -> Unit,
) {
    Box(
        Modifier.offset(x - size / 2, y - size).requiredSize(size, size + 18.dp)
            .clickable(remember { MutableInteractionSource() }, null, onClick = onClick),
    ) {
        if (glow) Canvas(Modifier.size(size)) { drawCircle(Color(0x66FFE9A0), this.size.minDimension * 0.6f) }
        Pic(pic, Modifier.size(size), filter = if (faded) Faded else null, alpha = if (faded) 0.55f else 1f)
        if (photo != null) Photo(
            photo,
            Modifier.align(Alignment.TopEnd).offset(6.dp, size * 0.42f).rotate(8f).size(size * 0.36f)
                .shadow(2.dp, RoundedCornerShape(2.dp)).background(Color.White).border(1.dp, Color.White).padding(2.dp),
            max = 200,
        )
        if (flags > 0) Row(Modifier.align(Alignment.TopStart).offset(0.dp, size * 0.1f)) {
            repeat(minOf(flags, 5)) { Pennant(C.brick, Modifier.size(10.dp, 14.dp)) }
        }
        if (envelope) Envelope(Modifier.align(Alignment.TopCenter).offset(0.dp, (-10).dp))
        Text(
            label, style = T.tiny.copy(color = if (faded) C.ink2 else C.ink), textAlign = TextAlign.Center, maxLines = 1,
            modifier = Modifier.align(Alignment.BottomCenter).label(6.dp, if (faded) C.paper.copy(alpha = 0.75f) else C.paper)
                .padding(horizontal = 6.dp, vertical = 1.dp),
        )
    }
}

/** A thank-you note floating over a roof. */
@Composable
private fun Envelope(modifier: Modifier) {
    val y = if (Still.on) 0f else {
        val t = rememberInfiniteTransition(label = "float")
        val v by t.animateFloat(0f, -6f, infiniteRepeatable(tween(1100, easing = FastOutSlowInEasing), RepeatMode.Reverse), label = "y")
        v
    }
    Box(modifier.offset(0.dp, y.dp)) { Icon(Ic.NOTE, C.ink, 26.dp) }
}

@Composable
private fun Pennant(color: Color, modifier: Modifier) {
    Canvas(modifier) {
        drawPath(Path().apply { moveTo(0f, 0f); lineTo(size.width, 0f); lineTo(size.width / 2, size.height); close() }, color)
    }
}

/** Festival bunting across the top of the town. */
@Composable
private fun Bunting(modifier: Modifier) {
    val colors = listOf(C.brick, C.mustard, C.teal, C.sage, C.sky)
    Canvas(modifier.height(40.dp)) {
        val n = 14
        val step = size.width / n
        val sag = 18f
        val rope = Path().apply {
            moveTo(0f, 6f)
            quadraticTo(size.width / 2, 6f + sag * 2, size.width, 6f)
        }
        drawPath(rope, C.ink2, style = Stroke(2f))
        for (i in 0 until n) {
            val cx = step * (i + 0.5f)
            val t = cx / size.width
            val yy = 6f + 4 * sag * t * (1 - t)
            drawPath(Path().apply {
                moveTo(cx - step * 0.38f, yy); lineTo(cx + step * 0.38f, yy); lineTo(cx, yy + step * 0.8f); close()
            }, colors[i % colors.size])
        }
        drawCircle(Color.Transparent, 1f, Offset.Zero)
    }
}
