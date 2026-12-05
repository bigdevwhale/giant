package app.giant.data

import app.giant.domain.DAY
import app.giant.domain.Filters
import app.giant.domain.Folk
import app.giant.domain.Past
import app.giant.domain.Requests
import app.giant.domain.ageMonths
import app.giant.domain.dayStart
import app.giant.domain.tr
import app.giant.domain.weekStart
import org.json.JSONArray
import org.json.JSONObject

/** A giant: a child the town plays with. [birth] is the first day of the birth month. */
data class Child(val name: String, val birth: Long, val she: Boolean, val id: Long = 1) {
    /** The catalogue is for 1–6: an older giant gets the six-year-olds' notes. */
    val months get() = ageMonths(birth).coerceAtMost(6 * 12 + 11)
}

/** One finished play. [rating]: 0 didn't go, 1 fine, 2 couldn't tear away. [photo] is a file name in files/crafts. */
data class Session(
    val id: Long,
    val req: String,
    val start: Long,
    val end: Long,
    val away: Long,
    val rating: Int,
    val photo: String = "",
    val note: String = "",
    /** The resident's thank-you note was read. */
    val thanked: Boolean = false,
    /** Who played; empty in plays recorded before there were several giants (= everyone). */
    val kids: Set<Long> = emptySet(),
) {
    fun with(id: Long) = kids.isEmpty() || id in kids
    val active get() = (end - start - away).coerceAtLeast(0)
    val folk get() = Requests.of(req)?.folk
}

/** The play going on right now. [awaySince] > 0 while the child has wandered off. */
data class Running(val req: String, val start: Long, val away: Long = 0, val awaySince: Long = 0) {
    fun active(now: Long) = (now - start - away - (if (awaySince > 0) now - awaySince else 0)).coerceAtLeast(0)
}

data class World(
    val children: List<Child> = emptyList(),
    /** Who plays now: the last choice on the note screen. */
    val who: Set<Long> = emptySet(),
    val pantry: Set<String> = emptySet(),
    val shopping: Set<String> = emptySet(),
    val sessions: List<Session> = emptyList(),
    val running: Running? = null,
    val filters: Filters = Filters(),
    /** Residents whose arrival was already announced. */
    val met: Set<String> = emptySet(),
    /** Monday timestamps of weeks that had a festival. */
    val festivals: Set<Long> = emptySet(),
    /** Hour of the evening note, or -1. */
    val remind: Int = 17,
) {
    val done get() = sessions.size
    val living get() = Folk.living(done).toSet()
    val child get() = children.firstOrNull()
    /** The giants playing now: the chosen ones, or everyone if the choice went stale. */
    val playing get() = children.filter { it.id in who }.ifEmpty { children }
    val ages get() = playing.map { it.months }
    val she get() = playing.size == 1 && playing[0].she
    val names get() = names(playing)
    fun names(cs: List<Child>): String {
        val n = cs.map { it.name.ifBlank { tr("великан", "giant") } }
        return if (n.size <= 1) n.firstOrNull().orEmpty() else n.dropLast(1).joinToString(", ") + tr(" и ", " and ") + n.last()
    }
    fun kidsOf(s: Session) = if (s.kids.isEmpty()) children else children.filter { it.id in s.kids }
    val past get() = sessions.map { Past(it.req, it.end, it.rating) }

    fun crafts(f: Folk) = sessions.filter { it.folk == f }.sortedByDescending { it.end }

    /** Thank-you notes waiting: from the day after a play. */
    fun thanks(now: Long) = sessions.filter { !it.thanked && dayStart(now) > dayStart(it.end) && now - it.end < 14 * DAY }

    /** Distinct days with play in the week of [t]. */
    fun playDays(t: Long): Int {
        val w = weekStart(t)
        return sessions.filter { weekStart(it.end) == w }.map { dayStart(it.end) }.toSet().size
    }

    fun festivalNow(now: Long) = weekStart(now) in festivals

    fun toJson(): JSONObject = JSONObject().apply {
        put("children", JSONArray(children.map { JSONObject().put("id", it.id).put("name", it.name).put("birth", it.birth).put("she", it.she) }))
        put("who", JSONArray(who.toList()))
        put("pantry", JSONArray(pantry.toList()))
        put("shopping", JSONArray(shopping.toList()))
        put("sessions", JSONArray(sessions.map { s ->
            JSONObject().put("id", s.id).put("req", s.req).put("start", s.start).put("end", s.end).put("away", s.away)
                .put("rating", s.rating).put("photo", s.photo).put("note", s.note).put("thanked", s.thanked)
                .put("kids", JSONArray(s.kids.toList()))
        }))
        running?.let { put("running", JSONObject().put("req", it.req).put("start", it.start).put("away", it.away).put("awaySince", it.awaySince)) }
        put("filters", JSONObject().put("time", filters.time).put("energy", filters.energy).put("mess", filters.mess).put("place", filters.place))
        put("met", JSONArray(met.toList()))
        put("festivals", JSONArray(festivals.toList()))
        put("remind", remind)
    }

    companion object {
        private fun JSONArray?.strings() = this?.let { a -> (0 until a.length()).map { a.getString(it) }.toSet() } ?: emptySet()

        private fun JSONArray?.longs() = this?.let { a -> (0 until a.length()).map { a.getLong(it) }.toSet() } ?: emptySet()

        fun from(o: JSONObject): World {
            val cs = o.optJSONArray("children")?.let { a ->
                (0 until a.length()).map { i -> a.getJSONObject(i).let { Child(it.getString("name"), it.getLong("birth"), it.optBoolean("she"), it.getLong("id")) } }
            } ?: listOfNotNull(o.optJSONObject("child")?.let { Child(it.getString("name"), it.getLong("birth"), it.optBoolean("she")) })
            val ss = o.optJSONArray("sessions")?.let { a ->
                (0 until a.length()).map { i ->
                    val s = a.getJSONObject(i)
                    Session(s.getLong("id"), s.getString("req"), s.getLong("start"), s.getLong("end"), s.optLong("away"),
                        s.optInt("rating", 1), s.optString("photo"), s.optString("note"), s.optBoolean("thanked"), s.optJSONArray("kids").longs())
                }
            } ?: emptyList()
            val r = o.optJSONObject("running")?.let { Running(it.getString("req"), it.getLong("start"), it.optLong("away"), it.optLong("awaySince")) }
            val f = o.optJSONObject("filters")?.let { Filters(it.optInt("time"), it.optInt("energy", 1), it.optInt("mess", 1), it.optString("place", "home")) } ?: Filters()
            val fest = o.optJSONArray("festivals")?.let { a -> (0 until a.length()).map { a.getLong(it) }.toSet() } ?: emptySet()
            return World(cs, o.optJSONArray("who").longs(), o.optJSONArray("pantry").strings(), o.optJSONArray("shopping").strings(), ss, r, f,
                o.optJSONArray("met").strings(), fest, o.optInt("remind", 17))
        }
    }
}
