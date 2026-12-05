package app.giant.data

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Matrix
import android.media.ExifInterface
import android.net.Uri
import app.giant.domain.Filters
import app.giant.domain.Folk
import app.giant.domain.Requests
import app.giant.domain.weekStart
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.io.File

/** What a finished play brought: a newcomer moved in, the week's festival began. */
data class Outcome(val session: Session, val arrived: Folk?, val festival: Boolean)

/**
 * The whole state lives in one small JSON file (files/state.json); craft photos in files/crafts.
 * Every change replaces the world and writes it in the background.
 */
class Store(val ctx: Context, private val scope: CoroutineScope) {
    private val file = File(ctx.filesDir, "state.json")
    val crafts = File(ctx.filesDir, "crafts").apply { mkdirs() }
    private val _world = MutableStateFlow(load())
    val world: StateFlow<World> = _world
    private val io = Mutex()

    fun now() = _world.value

    private fun load(): World = runCatching { World.from(JSONObject(file.readText())) }.getOrElse { World() }

    fun update(f: (World) -> World) {
        val w = f(_world.value)
        _world.value = w
        scope.launch(Dispatchers.IO) {
            io.withLock {
                val tmp = File(file.path + ".tmp")
                tmp.writeText(w.toJson().toString())
                tmp.renameTo(file).let { if (!it) { file.delete(); tmp.renameTo(file) } }
            }
        }
    }

    // ——— setup ———
    fun setChild(c: Child) = update { w -> w.copy(children = w.children.map { if (it.id == c.id) c else it }) }
    /** A new giant; they join today's play straight away. */
    fun addChild(c: Child) = update { w ->
        val id = (w.children.maxOfOrNull { it.id } ?: 0) + 1
        w.copy(children = w.children + c.copy(id = id), who = w.playing.map { it.id }.toSet() + id)
    }
    fun removeChild(id: Long) = update { w ->
        if (w.children.size <= 1) w else w.copy(children = w.children.filter { it.id != id }, who = w.who - id)
    }
    fun setWho(ids: Set<Long>) = update { it.copy(who = ids) }
    fun welcome(c: Child, pantry: Set<String>) = update {
        it.copy(children = listOf(c.copy(id = 1)), who = setOf(1L), pantry = pantry, met = Folk.living(0).map { f -> f.id }.toSet())
    }

    // ——— pantry ———
    fun togglePantry(id: String) = update {
        if (id in it.pantry) it.copy(pantry = it.pantry - id) else it.copy(pantry = it.pantry + id, shopping = it.shopping - id)
    }
    /** «It's run out»: off the shelf and onto the shopping list. */
    fun runOut(id: String) = update { it.copy(pantry = it.pantry - id, shopping = it.shopping + id) }
    fun toggleShopping(id: String) = update { if (id in it.shopping) it.copy(shopping = it.shopping - id) else it.copy(shopping = it.shopping + id) }
    /** Bought: from the list into the pantry. */
    fun bought(id: String) = update { it.copy(shopping = it.shopping - id, pantry = it.pantry + id) }

    fun setFilters(f: Filters) = update { it.copy(filters = f) }
    fun setRemind(h: Int) = update { it.copy(remind = h) }

    // ——— play ———
    fun start(req: String, at: Long = System.currentTimeMillis()) = update { it.copy(running = Running(req, at)) }
    fun cancel() = update { it.copy(running = null) }

    /** The child wandered off, or came back. */
    fun away(now: Long = System.currentTimeMillis()) = update { w ->
        val r = w.running ?: return@update w
        w.copy(running = if (r.awaySince > 0) r.copy(away = r.away + (now - r.awaySince), awaySince = 0) else r.copy(awaySince = now))
    }

    fun finish(rating: Int, photo: String, note: String, now: Long = System.currentTimeMillis()): Outcome? {
        val w0 = now()
        val r = w0.running ?: return null
        val away = r.away + (if (r.awaySince > 0) now - r.awaySince else 0)
        val s = Session(now, r.req, r.start, now, away, rating, photo, note, kids = w0.kidsNow())
        val before = w0.living
        val w1 = w0.copy(running = null, sessions = w0.sessions + s)
        val arrived = (w1.living - before).firstOrNull()
        val week = weekStart(now)
        val festival = week !in w1.festivals && w1.playDays(now) >= 4
        update { w1.copy(festivals = if (festival) w1.festivals + week else w1.festivals, met = if (arrived != null) w1.met + arrived.id else w1.met) }
        return Outcome(s, arrived, festival)
    }

    fun thanked(id: Long) = update { w -> w.copy(sessions = w.sessions.map { if (it.id == id) it.copy(thanked = true) else it }) }
    fun setPhoto(id: Long, photo: String) = update { w -> w.copy(sessions = w.sessions.map { if (it.id == id) it.copy(photo = photo) else it }) }
    fun setRating(id: Long, rating: Int) = update { w -> w.copy(sessions = w.sessions.map { if (it.id == id) it.copy(rating = rating) else it }) }
    fun delete(id: Long) = update { w ->
        w.sessions.firstOrNull { it.id == id }?.photo?.takeIf { it.isNotEmpty() }?.let { File(crafts, it).delete() }
        w.copy(sessions = w.sessions.filter { it.id != id })
    }

    /** Adds a play after the fact (forgot to start the timer). */
    /** Only worth recording who played when there's a choice. */
    private fun World.kidsNow() = if (children.size > 1) playing.map { it.id }.toSet() else emptySet()

    fun addPast(req: String, start: Long, minutes: Int, rating: Int) = update { w ->
        val s = Session(start + minutes * 60_000L, req, start, start + minutes * 60_000L, 0, rating, kids = w.kidsNow())
        w.copy(sessions = (w.sessions + s).sortedBy { it.end })
    }

    // ——— photos ———
    /** A fresh file for the camera to write into. */
    fun newShot(): File = File(crafts, "c${System.currentTimeMillis()}.jpg")

    /** Shrinks a photo to 1600 px, upright, and keeps it in crafts. Returns its file name. */
    suspend fun keep(src: File): String? = withContext(Dispatchers.IO) {
        runCatching { shrink(BitmapFactory.decodeFile(src.path), ExifInterface(src.path), src) }.getOrNull()
    }

    suspend fun keep(uri: Uri): String? = withContext(Dispatchers.IO) {
        runCatching {
            val tmp = File(ctx.cacheDir, "pick.jpg")
            ctx.contentResolver.openInputStream(uri)!!.use { i -> tmp.outputStream().use { i.copyTo(it) } }
            val dst = newShot()
            tmp.copyTo(dst, true); tmp.delete()
            shrink(BitmapFactory.decodeFile(dst.path), ExifInterface(dst.path), dst)
        }.getOrNull()
    }

    private fun shrink(bm: Bitmap, exif: ExifInterface, dst: File): String {
        val rot = when (exif.getAttributeInt(ExifInterface.TAG_ORIENTATION, 1)) {
            ExifInterface.ORIENTATION_ROTATE_90 -> 90f
            ExifInterface.ORIENTATION_ROTATE_180 -> 180f
            ExifInterface.ORIENTATION_ROTATE_270 -> 270f
            else -> 0f
        }
        val s = minOf(1f, 1600f / maxOf(bm.width, bm.height))
        val m = Matrix().apply { postScale(s, s); postRotate(rot) }
        val out = Bitmap.createBitmap(bm, 0, 0, bm.width, bm.height, m, true)
        dst.outputStream().use { out.compress(Bitmap.CompressFormat.JPEG, 86, it) }
        return dst.name
    }

    fun photo(name: String) = File(crafts, name)

    fun request(id: String) = Requests.of(id)
}
