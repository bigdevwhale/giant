package app.giant.data

import app.giant.domain.DAY
import app.giant.domain.Folk
import app.giant.domain.Lang
import app.giant.domain.Supply
import app.giant.domain.dayStart
import java.io.File
import java.util.Calendar

/** Demo builds: a three-year-old giant with three weeks of play, for screenshots. */
object Demo {
    private val PLAYS = listOf(
        // days ago, hour, request, minutes, rating, demo photo (assets/demo/<name>.jpg) or ""
        Triple(20, 10, "tower_sky") to (12 to 2), Triple(19, 17, "buns_window") to (16 to 1), Triple(18, 11, "snails") to (21 to 2),
        Triple(16, 18, "doctor_patient") to (14 to 2), Triple(15, 10, "torn_paper_quilt") to (18 to 1), Triple(13, 16, "puzzle_map") to (11 to 0),
        Triple(12, 11, "garage") to (25 to 2), Triple(11, 17, "rain_dots") to (9 to 1), Triple(9, 10, "dough_cookies") to (17 to 2),
        Triple(8, 18, "car_mountain") to (12 to 2), Triple(7, 11, "sun_portrait") to (19 to 2), Triple(6, 17, "sticker_street") to (13 to 1),
        Triple(5, 10, "pizza") to (22 to 2), Triple(3, 11, "night_sky") to (24 to 2), Triple(2, 17, "bridge_pond") to (18 to 1),
        Triple(1, 10, "salt_cookies") to (31 to 2),
    )

    fun seedIfEmpty(store: Store) {
        if (store.now().child != null) return
        val now = System.currentTimeMillis()
        val birth = Calendar.getInstance().apply { add(Calendar.YEAR, -3); add(Calendar.MONTH, -4); set(Calendar.DAY_OF_MONTH, 1) }.timeInMillis
        val sessions = PLAYS.mapIndexed { i, (a, b) ->
            val (ago, hour, req) = a
            val (mins, rating) = b
            val start = dayStart(now - ago * DAY) + hour * 3_600_000L + 12 * 60_000L
            val photo = copyPhoto(store, req)
            Session(start + mins * 60_000L, req, start, start + mins * 60_000L, if (i % 4 == 1) 3 * 60_000L else 0, rating, photo,
                if (req == "snails") (if (Lang.ru) "Это улитка-папа, он на работу ползёт" else "That's the daddy snail, he's crawling to work") else "",
                thanked = ago > 1, kids = if (i % 3 == 0) setOf(1L, 2L) else setOf(1L))
        }
        val pantry = Supply.entries.filter { it.common }.map { it.id }.toSet() + setOf("gouache", "brushes", "watercolor", "finger_paint")
        store.update {
            World(
                children = listOf(
                    Child(if (Lang.ru) "Миша" else "Sam", birth, false, 1),
                    Child(if (Lang.ru) "Аня" else "Annie", Calendar.getInstance().apply { add(Calendar.YEAR, -1); add(Calendar.MONTH, -8); set(Calendar.DAY_OF_MONTH, 1) }.timeInMillis, true, 2),
                ),
                who = setOf(1L, 2L),
                pantry = pantry - setOf("foil", "pasta"),
                shopping = setOf("foil", "pva", "pompoms"),
                sessions = sessions,
                met = Folk.living(sessions.size).map { f -> f.id }.toSet(),
                festivals = setOf(app.giant.domain.weekStart(now - 7 * DAY)),
                remind = 17,
            )
        }
    }

    private fun copyPhoto(store: Store, req: String): String {
        val ctx = store.ctx
        val name = "demo_$req.jpg"
        return runCatching {
            ctx.assets.open("demo/$req.jpg").use { i -> File(store.crafts, name).outputStream().use { i.copyTo(it) } }
            name
        }.getOrDefault("")
    }
}
