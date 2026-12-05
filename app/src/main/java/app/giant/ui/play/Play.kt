package app.giant.ui.play

import android.Manifest
import android.net.Uri
import android.os.Build
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.core.content.FileProvider
import app.giant.data.Store
import app.giant.data.World
import app.giant.domain.Requests
import app.giant.domain.clock
import app.giant.domain.duration
import app.giant.domain.tr
import app.giant.ui.Screen
import app.giant.ui.Ui
import app.giant.ui.kit.Btn
import app.giant.ui.kit.C
import app.giant.ui.kit.Field
import app.giant.ui.kit.Ghost
import app.giant.ui.kit.Ic
import app.giant.ui.kit.Icon
import app.giant.ui.kit.Person
import app.giant.ui.kit.Photo
import app.giant.ui.kit.Pic
import app.giant.ui.kit.Sheet
import app.giant.ui.kit.T
import app.giant.ui.kit.label
import app.giant.ui.kit.note
import app.giant.ui.town.RATING
import app.giant.work.Notes
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.io.File

/**
 * The play going on: the resident waits on the rug, the clock counts only the time the child is
 * actually at it («Убежал» pauses it). The timer also sits in the shade, so the phone can go away.
 */
@Composable
fun PlayScreen(store: Store, w: World) {
    val r0 = w.running
    if (r0 == null) { LaunchedEffect(Unit) { Ui.home() }; return }
    val r = Requests.of(r0.req) ?: run { store.cancel(); return }
    val ctx = LocalContext.current
    var now by remember { mutableLongStateOf(System.currentTimeMillis()) }
    LaunchedEffect(r0) { while (true) { now = System.currentTimeMillis(); delay(500) } }
    val away = r0.awaySince > 0
    var steps by remember { mutableStateOf(false) }
    var quit by remember { mutableStateOf(false) }

    val ask = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) {}
    LaunchedEffect(Unit) { if (Build.VERSION.SDK_INT >= 33) ask.launch(Manifest.permission.POST_NOTIFICATIONS) }
    LaunchedEffect(r0) { Notes.playing(ctx, r.title, r0.active(System.currentTimeMillis()), away) }
    BackHandler { Ui.home() }

    Box(Modifier.fillMaxSize().background(if (away) C.night else C.paper)) {
        if (!away) Pic("bg_paper", Modifier.fillMaxSize(), scale = ContentScale.Crop)
        Column(
            Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding().padding(horizontal = 20.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Text(tr("← В город", "← Town"), style = T.uiM.copy(color = if (away) C.paper2 else C.ink2), modifier = Modifier.clip(RoundedCornerShape(10.dp)).clickable { Ui.home() }.padding(8.dp))
                Spacer(Modifier.weight(1f))
                Text(tr("Как играть", "How to play"), style = T.uiM.copy(color = if (away) C.paper2 else C.brick), modifier = Modifier.clip(RoundedCornerShape(10.dp)).clickable { steps = true }.padding(8.dp))
            }
            Spacer(Modifier.weight(0.6f))
            Person(if (away) r.folk.ask else r.folk.joy, 180.dp, bob = !away)
            Text(r.title, style = T.title.copy(color = if (away) C.paper else C.ink), textAlign = TextAlign.Center)
            Text(r.folk.title + tr(" ждёт", " is waiting"), style = T.italic.copy(color = if (away) C.paper2 else C.ink2))
            Spacer(Modifier.height(18.dp))
            Text(clock(r0.active(now)), style = T.huge.copy(color = if (away) C.paper else C.ink))
            Text(
                if (away) tr("Пауза: малыш отвлёкся", "Paused: the little one wandered off")
                else tr("обычно на это уходит ${r.minutes} мин", "usually takes about ${r.minutes} min"),
                style = T.small.copy(color = if (away) C.mustardLight else C.ink2),
            )
            Spacer(Modifier.weight(1f))
            Btn(tr("Готово!", "Done!"), Modifier.fillMaxWidth(), color = C.teal) { Ui.replace(Screen.Finish) }
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Ghost(if (away) tr("Вернулся", "Back again") else tr("Убежал", "Ran off"), Modifier.weight(1f)) { store.away() }
                Ghost(tr("Не пошло", "Not today"), Modifier.weight(1f), color = C.brick) { quit = true }
            }
        }
        Sheet(steps, { steps = false }) {
            Text(r.title, style = T.title)
            Spacer(Modifier.height(6.dp))
            r.steps.forEachIndexed { i, s -> Text("${i + 1}. $s", style = T.body, modifier = Modifier.padding(vertical = 4.dp)) }
            if (r.tip.isNotEmpty()) Text(r.tip, style = T.italic, modifier = Modifier.padding(top = 8.dp))
        }
        Sheet(quit, { quit = false }) {
            Text(tr("Не зашло?", "Didn't work?"), style = T.title)
            Spacer(Modifier.height(6.dp))
            Text(tr("Бывает. Запишу, чтобы такое приходило реже, или просто забуду это занятие.", "It happens. I can note it so it comes less often, or just forget this one."), style = T.italic)
            Spacer(Modifier.height(14.dp))
            Btn(tr("Записать: не зашло", "Log it: didn't work"), Modifier.fillMaxWidth()) {
                quit = false
                store.finish(0, "", "")
                Notes.stopPlaying(ctx); Ui.home()
            }
            Spacer(Modifier.height(8.dp))
            Ghost(tr("Забыть", "Forget it"), Modifier.fillMaxWidth()) {
                quit = false; store.cancel(); Notes.stopPlaying(ctx); Ui.home()
            }
        }
    }
}

/**
 * How did it go: three faces, a photo of the craft (the phone's camera or the gallery), a line to
 * remember, and off it goes to town.
 */
@Composable
fun FinishScreen(store: Store, w: World) {
    val r0 = w.running
    if (r0 == null) { LaunchedEffect(Unit) { Ui.home() }; return }
    val r = Requests.of(r0.req) ?: return
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()
    var rating by remember { mutableIntStateOf(-1) }
    var photo by remember { mutableStateOf("") }
    var note by remember { mutableStateOf("") }
    var shot by remember { mutableStateOf<File?>(null) }
    val end = remember { System.currentTimeMillis() }

    val camera = rememberLauncherForActivityResult(ActivityResultContracts.TakePicture()) { ok ->
        val f = shot ?: return@rememberLauncherForActivityResult
        if (ok && f.length() > 0) scope.launch { store.keep(f)?.let { photo = it } } else f.delete()
    }
    val gallery = rememberLauncherForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri: Uri? ->
        if (uri != null) scope.launch { store.keep(uri)?.let { photo = it } }
    }

    Box(Modifier.fillMaxSize().background(C.paper)) {
        Pic("bg_paper", Modifier.fillMaxSize(), scale = ContentScale.Crop)
        Column(
            Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding().padding(horizontal = 20.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Person(r.folk.joy, 110.dp)
                Spacer(Modifier.width(10.dp))
                Column(Modifier.weight(1f)) {
                    Text(r.title, style = T.title)
                    Text(tr("Играли ", "Played ") + duration(r0.active(end)), style = T.small)
                }
            }
            Spacer(Modifier.height(10.dp))
            Text(tr("Как прошло?", "How did it go?"), style = T.h3)
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                val names = listOf(tr("не зашло", "meh"), tr("нормально", "fine"), tr("не оторвать", "loved it"))
                for (i in 0..2) Column(
                    Modifier.weight(1f).clip(RoundedCornerShape(16.dp))
                        .background(if (rating == i) C.mustardLight else C.paper.copy(alpha = 0.8f))
                        .border(if (rating == i) 2.dp else 1.dp, if (rating == i) C.mustard else C.paperEdge, RoundedCornerShape(16.dp))
                        .clickable { rating = i }.padding(vertical = 10.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text(RATING[i], style = T.big)
                    Text(names[i], style = T.small.copy(color = C.ink))
                }
            }
            Spacer(Modifier.height(14.dp))
            Box(Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                if (photo.isNotEmpty()) {
                    Photo(store.photo(photo), Modifier.size(220.dp).rotate(2f).shadow(4.dp).background(Color.White).padding(6.dp).clickable { photo = "" }, max = 800)
                } else Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(
                        Modifier.size(120.dp).rotate(-2f).note().clickable {
                            val f = store.newShot().also { shot = it }
                            runCatching { camera.launch(FileProvider.getUriForFile(ctx, ctx.packageName + ".files", f)) }
                        },
                        contentAlignment = Alignment.Center,
                    ) { Icon(Ic.CAMERA, C.ink, 48.dp) }
                    Spacer(Modifier.height(6.dp))
                    Text(tr("Сфотографировать поделку", "Photograph the craft"), style = T.uiM)
                    Text(
                        tr("или выбрать из галереи", "or pick from the gallery"), style = T.small.copy(color = C.brick),
                        modifier = Modifier.clip(RoundedCornerShape(8.dp)).clickable { gallery.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)) }.padding(6.dp),
                    )
                }
            }
            Field(note, { note = it.take(140) }, tr("Что сказал{|а} или сделал{|а} смешного (необязательно)", "Anything funny said or done (optional)").kid(w), Modifier.fillMaxWidth())
            Spacer(Modifier.height(10.dp))
            Btn(tr("Отнести в город", "Take it to town"), Modifier.fillMaxWidth(), enabled = rating >= 0) {
                val o = store.finish(rating, photo, note.trim(), end) ?: return@Btn
                Notes.stopPlaying(ctx)
                Ui.fresh = o.session.id
                Ui.home()
                if (o.arrived != null || o.festival) Ui.outcome = o
            }
            if (rating < 0) Text(tr("Сначала выберите, как прошло", "Pick how it went first"), style = T.tiny, modifier = Modifier.padding(top = 4.dp))
        }
    }
}

/** «сказал{|а}» for the child's gender. */
fun String.kid(w: World) = replace("{|а}", if (w.playing.size > 1) "и" else if (w.she) "а" else "")

@Suppress("unused")
private val dot = CircleShape
