package app.giant.ui.kit

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.BitmapFactory
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import java.io.File

/** Screens are drawn still (no bobbing) for screenshots. */
object Still { @Volatile var on = false }

/** Pictures from res/drawable-nodpi by name, and craft photos, decoded once. */
object Art {
    private val cache = HashMap<String, ImageBitmap?>()

    @SuppressLint("DiscouragedApi")
    @Synchronized fun get(ctx: Context, name: String): ImageBitmap? = cache.getOrPut(name) {
        val id = ctx.resources.getIdentifier(name, "drawable", ctx.packageName)
        if (id == 0) null else BitmapFactory.decodeResource(ctx.resources, id, BitmapFactory.Options().apply { inScaled = false })?.asImageBitmap()
    }

    @Synchronized fun file(f: File, max: Int = 480): ImageBitmap? = cache.getOrPut("file:" + f.path + ":" + max) {
        if (!f.exists()) return@getOrPut null
        val o = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        BitmapFactory.decodeFile(f.path, o)
        var s = 1
        while (maxOf(o.outWidth, o.outHeight) / s > max) s *= 2
        BitmapFactory.decodeFile(f.path, BitmapFactory.Options().apply { inSampleSize = s })?.asImageBitmap()
    }
}

@Composable
fun Pic(name: String, modifier: Modifier = Modifier, scale: ContentScale = ContentScale.Fit, alpha: Float = 1f, filter: ColorFilter? = null) {
    val ctx = LocalContext.current
    val img = remember(name) { Art.get(ctx, name) } ?: return
    Image(img, null, modifier, contentScale = scale, alpha = alpha, colorFilter = filter)
}

@Composable
fun Photo(f: File, modifier: Modifier = Modifier, max: Int = 480, scale: ContentScale = ContentScale.Crop) {
    val img = remember(f.path, max) { Art.file(f, max) }
    if (img != null) Image(img, null, modifier, contentScale = scale)
    else Box(modifier.background(C.paper2))
}

/** Faded and greyed: what isn't there yet. */
val Faded: ColorFilter = ColorFilter.colorMatrix(ColorMatrix().apply { setToSaturation(0.1f) })

/** A townsperson standing; bobs gently unless still. */
@Composable
fun Person(pic: String, size: Dp, modifier: Modifier = Modifier, bob: Boolean = true, filter: ColorFilter? = null) {
    val k = if (bob && !Still.on) {
        val t = rememberInfiniteTransition(label = "bob")
        val v by t.animateFloat(1f, 1.025f, infiniteRepeatable(tween(1700, easing = FastOutSlowInEasing), RepeatMode.Reverse), label = "k")
        v
    } else 1f
    Box(modifier.size(size), contentAlignment = Alignment.BottomCenter) {
        Pic(pic, Modifier.size(size).graphicsLayer { scaleY = k; transformOrigin = TransformOrigin(0.5f, 1f) }, filter = filter)
    }
}

// ——— paper ———

/** A paper label laid over a picture. */
fun Modifier.label(corner: Dp = 8.dp, fill: Color = C.paper) = this
    .shadow(3.dp, RoundedCornerShape(corner), ambientColor = Color(0x55000000), spotColor = Color(0x55000000))
    .clip(RoundedCornerShape(corner))
    .background(fill)
    .border(1.dp, C.paperEdge, RoundedCornerShape(corner))

/** A folded note from a townsperson: warm white, a slight tilt is up to the caller. */
fun Modifier.note() = this
    .shadow(6.dp, RoundedCornerShape(4.dp), ambientColor = Color(0x66000000), spotColor = Color(0x66000000))
    .clip(RoundedCornerShape(4.dp))
    .background(Brush.verticalGradient(listOf(C.note, Color(0xFFF7EBCF))))
    .border(1.dp, C.paperEdge, RoundedCornerShape(4.dp))

// ——— buttons ———

@Composable
fun Btn(text: String, modifier: Modifier = Modifier, enabled: Boolean = true, color: Color = C.brick, onClick: () -> Unit) {
    Box(
        modifier
            .heightIn(min = 54.dp)
            .alpha(if (enabled) 1f else 0.45f)
            .shadow(3.dp, RoundedCornerShape(16.dp))
            .clip(RoundedCornerShape(16.dp))
            .background(Brush.verticalGradient(listOf(color.copy(alpha = 0.9f), color)))
            .border(1.dp, Color(0x33000000), RoundedCornerShape(16.dp))
            .clickable(enabled = enabled, onClick = onClick)
            .padding(horizontal = 18.dp, vertical = 10.dp),
        contentAlignment = Alignment.Center,
    ) { Text(text, style = T.btn.copy(color = C.paper), textAlign = TextAlign.Center) }
}

@Composable
fun Ghost(text: String, modifier: Modifier = Modifier, enabled: Boolean = true, color: Color = C.ink, onClick: () -> Unit) {
    Box(
        modifier
            .heightIn(min = 48.dp)
            .alpha(if (enabled) 1f else 0.4f)
            .clip(RoundedCornerShape(14.dp))
            .background(C.paper.copy(alpha = 0.85f))
            .border(1.dp, C.paperEdge, RoundedCornerShape(14.dp))
            .clickable(enabled = enabled, onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 8.dp),
        contentAlignment = Alignment.Center,
    ) { Text(text, style = T.btn.copy(color = color), textAlign = TextAlign.Center) }
}

@Composable
fun Round(ic: Ic, modifier: Modifier = Modifier, size: Dp = 46.dp, badge: Int = 0, onClick: () -> Unit) {
    Box(modifier.size(size)) {
        Box(Modifier.fillMaxSize().label(size / 2).clickable(onClick = onClick), contentAlignment = Alignment.Center) {
            Icon(ic, C.ink, size * (if (ic.painted != null) 0.46f else 0.5f))
        }
        if (badge > 0) Box(
            Modifier.align(Alignment.TopEnd).size(18.dp).clip(CircleShape).background(C.brick),
            contentAlignment = Alignment.Center,
        ) { Text("$badge", style = T.tiny.copy(color = C.paper)) }
    }
}

/** A labelled painted button for the town's bottom row. */
@Composable
fun Tool(ic: Ic, text: String, modifier: Modifier = Modifier, badge: Int = 0, onClick: () -> Unit) {
    Column(
        modifier.clip(RoundedCornerShape(14.dp)).clickable(onClick = onClick).padding(vertical = 4.dp, horizontal = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box {
            Box(Modifier.size(52.dp).label(26.dp), contentAlignment = Alignment.Center) { Icon(ic, C.ink, 26.dp) }
            if (badge > 0) Box(
                Modifier.align(Alignment.TopEnd).size(18.dp).clip(CircleShape).background(C.brick),
                contentAlignment = Alignment.Center,
            ) { Text("$badge", style = T.tiny.copy(color = C.paper)) }
        }
        Spacer(Modifier.height(3.dp))
        Text(text, style = T.tiny.copy(color = C.ink), modifier = Modifier.label(6.dp).padding(horizontal = 6.dp, vertical = 1.dp), maxLines = 1)
    }
}

/** One of a few choices, as paper tabs. */
@Composable
fun <K> Choice(items: List<Pair<K, String>>, cur: K, modifier: Modifier = Modifier, onPick: (K) -> Unit) {
    Row(modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        for ((k, name) in items) {
            val on = cur == k
            Box(
                Modifier.weight(1f).heightIn(min = 40.dp).clip(RoundedCornerShape(12.dp))
                    .background(if (on) C.teal else C.paper.copy(alpha = 0.85f))
                    .border(1.dp, if (on) C.tealDeep else C.paperEdge, RoundedCornerShape(12.dp))
                    .clickable { onPick(k) }.padding(horizontal = 4.dp, vertical = 6.dp),
                contentAlignment = Alignment.Center,
            ) { Text(name, style = T.small.copy(color = if (on) C.paper else C.ink), textAlign = TextAlign.Center, maxLines = 2) }
        }
    }
}

@Composable
fun TopBar(title: String = "", sub: String = "", right: @Composable () -> Unit = {}, onBack: () -> Unit) {
    Row(Modifier.fillMaxWidth().heightIn(min = 56.dp), verticalAlignment = Alignment.CenterVertically) {
        Round(Ic.BACK, size = 42.dp, onClick = onBack)
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            if (title.isNotEmpty()) Text(title, style = T.title, maxLines = 1, overflow = TextOverflow.Ellipsis)
            if (sub.isNotEmpty()) Text(sub, style = T.small, maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
        right()
    }
}

/** A page from below over a dim scrim. Back or a tap on the scrim closes it. */
@Composable
fun BoxScope.Sheet(open: Boolean, onClose: () -> Unit, content: @Composable ColumnScope.() -> Unit) {
    if (open) BackHandler(onBack = onClose)
    AnimatedVisibility(open, enter = fadeIn(), exit = fadeOut()) {
        Box(Modifier.fillMaxSize().background(C.scrim).clickable(remember { MutableInteractionSource() }, null, onClick = onClose))
    }
    AnimatedVisibility(open, modifier = Modifier.align(Alignment.BottomCenter), enter = slideInVertically { it }, exit = slideOutVertically { it }) {
        Column(
            Modifier
                .fillMaxWidth()
                .imePadding()
                .clip(RoundedCornerShape(topStart = 26.dp, topEnd = 26.dp))
                .background(C.paper)
                .border(1.dp, C.paperEdge, RoundedCornerShape(topStart = 26.dp, topEnd = 26.dp))
                .clickable(remember { MutableInteractionSource() }, null) {}
                .navigationBarsPadding()
                .padding(start = 20.dp, end = 20.dp, top = 10.dp, bottom = 14.dp),
        ) {
            Box(Modifier.align(Alignment.CenterHorizontally).width(42.dp).height(4.dp).clip(CircleShape).background(C.paperEdge))
            Spacer(Modifier.height(10.dp))
            content()
        }
    }
}

@Composable
fun Field(value: String, onChange: (String) -> Unit, hint: String, modifier: Modifier = Modifier, style: TextStyle = T.body, onDone: () -> Unit = {}) {
    Box(
        modifier.clip(RoundedCornerShape(12.dp)).background(Color(0x77FFFFFF)).border(1.dp, C.paperEdge, RoundedCornerShape(12.dp))
            .padding(horizontal = 14.dp, vertical = 12.dp),
    ) {
        if (value.isEmpty()) Text(hint, style = style.copy(color = C.faint))
        BasicTextField(
            value, onChange, Modifier.fillMaxWidth(), textStyle = style, singleLine = true, cursorBrush = SolidColor(C.brick),
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done), keyboardActions = KeyboardActions(onAny = { onDone() }),
        )
    }
}

@Composable
fun Section(title: String, modifier: Modifier = Modifier) {
    Text(title.uppercase(), style = T.tiny.copy(letterSpacing = T.tiny.fontSize * 0.14f), modifier = modifier.padding(top = 14.dp, bottom = 6.dp))
}

// ——— icons ———

/** Painted icons (Codex, ic_<name>) and a few plain pen signs. */
enum class Ic(val painted: String? = null) {
    BACK, CLOSE, CHECK, PLUS, PAUSE, PLAY, SHARE,
    NOTE("note"), TIMER("timer"), CAMERA("camera"), PANTRY("pantry"), JOURNAL("journal"), TOWN("town"), GEAR("gear"),
    HELP("help"), CART("cart"), MOON("moon"), SUN("sun"), TREE("tree"), CAR("car"), STAR("star"), BROOM("broom"), GIFT("gift"),
}

@Composable
fun Icon(ic: Ic, color: Color, size: Dp = 22.dp, modifier: Modifier = Modifier) {
    val ctx = LocalContext.current
    val img = ic.painted?.let { remember(it) { Art.get(ctx, "ic_$it") } }
    if (img != null) {
        Image(img, null, modifier.size(size * 1.35f), contentScale = ContentScale.Fit)
        return
    }
    Canvas(modifier.size(size)) {
        val u = this.size.minDimension / 24f
        val st = Stroke(width = 2f * u, cap = StrokeCap.Round, join = StrokeJoin.Round)
        fun line(vararg p: Float) = drawPath(Path().apply { moveTo(p[0] * u, p[1] * u); var i = 2; while (i < p.size) { lineTo(p[i] * u, p[i + 1] * u); i += 2 } }, color, style = st)
        when (ic) {
            Ic.BACK -> line(15f, 5f, 8f, 12f, 15f, 19f)
            Ic.CLOSE -> { line(6f, 6f, 18f, 18f); line(18f, 6f, 6f, 18f) }
            Ic.CHECK -> line(5f, 12.5f, 10f, 17f, 19f, 7f)
            Ic.PLUS -> { line(12f, 5f, 12f, 19f); line(5f, 12f, 19f, 12f) }
            Ic.PAUSE -> { line(9f, 6f, 9f, 18f); line(15f, 6f, 15f, 18f) }
            Ic.PLAY -> drawPath(Path().apply { moveTo(8f * u, 5f * u); lineTo(19f * u, 12f * u); lineTo(8f * u, 19f * u); close() }, color)
            Ic.SHARE -> {
                drawCircle(color, 2.5f * u, Offset(18f * u, 5f * u), style = st); drawCircle(color, 2.5f * u, Offset(6f * u, 12f * u), style = st)
                drawCircle(color, 2.5f * u, Offset(18f * u, 19f * u), style = st); line(8.2f, 10.8f, 15.8f, 6.3f); line(8.2f, 13.2f, 15.8f, 17.7f)
            }
            else -> drawCircle(color, 8f * u, Offset(12f * u, 12f * u), style = st)
        }
    }
}
