package app.giant.domain

import kotlin.random.Random

/** What the grown-up has right now. */
data class Filters(
    /** Minutes there are: 10, 20, 40, or 0 for «any». */
    val time: Int = 0,
    /** 0 «no strength left», 1 «fine», 2 «let's go». */
    val energy: Int = 1,
    /** How much mess is all right: 0 clean, 1 a little, 2 bath afterwards. */
    val mess: Int = 1,
    /** home, out or road. */
    val place: String = "home",
)

/** One past play, as the picker needs it. */
class Past(val req: String, val at: Long, val rating: Int)

/**
 * Chooses the next request so nobody has to. Only requests that fit the child's age, the place,
 * the mess, the strength and the time, from folk who live in town, with every needed supply in the pantry.
 * Among them it leans to what this child loved, away from what was done in the last days and from
 * what didn't go, and towards skills that have been quiet this week.
 */
object Picker {
    /**
     * Games that are better with two or more: turns, roles, races, one hides and one seeks.
     * With several giants playing they come up more often.
     */
    val TOGETHER = setOf(
        "tower_sky", "knock_bowling", "zoo", "train", "tape_city", "copy_build", "bridge_pond", "puzzle_map",
        "memory_cards", "socks_pairs", "what_missing", "book_hunt", "sleeping_bunnies", "touch_guess", "back_drawing",
        "whisper_orders", "blanket_tent", "massage_story", "sound_guess", "toy_hide", "pretend_cafe", "shop_play",
        "toy_clinic", "doctor_patient", "phone_call", "picnic", "hairdresser", "freeze_dance", "pot_drums",
        "animal_walk", "animal_race", "pillow_course", "floor_lava", "hopscotch", "ball_basket", "balloon_up",
        "ribbon_dance", "sing_song", "fishing", "chalk_town", "torn_paper_quilt", "box_house", "mud_kitchen",
        "leaf_hunt", "torch_shadows", "find_draw", "ice_rescue", "puddle_jump",
    )

    /** Fits every giant playing; an empty [ages] means no age is known. */
    fun fitsAges(r: Request, ages: List<Int>) = ages.all { r.fitsAge(it) }

    fun fits(r: Request, f: Filters, ages: List<Int>, pantry: Set<String>, living: Set<Folk>): Boolean =
        r.folk in living &&
            fitsAges(r, ages) &&
            f.place in r.places &&
            r.mess <= f.mess &&
            r.energy <= f.energy &&
            (f.time == 0 || r.minutes <= f.time + 5) &&
            r.needs.all { it.id in pantry }

    /**
     * Requests for now. Several giants far apart in age may share few notes: then whatever suits
     * the youngest comes too – the older one shows how and helps.
     */
    fun candidates(all: List<Request>, f: Filters, ages: List<Int>, pantry: Set<String>, living: Set<Folk>, folk: Folk? = null): List<Request> {
        val ff = if (folk != null) f.copy(energy = 2, mess = 2, time = 0) else f
        fun pool(a: List<Int>) = all.filter { (folk == null || it.folk == folk) && fits(it, ff, a, pantry, living) }
        val both = pool(ages)
        if (ages.size < 2 || both.size >= 3) return both
        return (both + pool(listOf(ages.min()))).distinct()
    }

    fun weight(r: Request, past: List<Past>, now: Long, together: Boolean = false): Double {
        val mine = past.filter { it.req == r.id }
        var w = 1.0
        if (together && r.id in TOGETHER) w *= 1.8
        if (mine.isEmpty()) w *= 1.3
        val best = mine.maxOfOrNull { it.rating } ?: -1
        val last = mine.maxByOrNull { it.at }
        when (last?.rating ?: -1) {
            2 -> w *= 2.4
            0 -> w *= 0.3
        }
        if (best == 2 && (last?.rating ?: 2) != 0) w *= 1.2
        last?.let {
            val d = (now - it.at) / DAY
            if (d < 1) w *= 0.05 else if (d < 3) w *= 0.25 else if (d < 7) w *= 0.7
        }
        // skills nobody has touched for a week get a nudge
        val week = past.filter { now - it.at < 7 * DAY }.mapNotNull { Requests.of(it.req) }
        val quiet = r.skills.count { s -> week.none { s in it.skills } }
        if (quiet > 0) w *= 1.0 + 0.25 * quiet
        // a resident who asked in the last two plays waits a bit
        val lastFolk = past.sortedByDescending { it.at }.take(2).mapNotNull { Requests.of(it.req)?.folk }
        if (r.folk in lastFolk) w *= 0.6
        return w
    }

    fun pick(pool: List<Request>, past: List<Past>, exclude: Set<String>, now: Long, together: Boolean = false, rnd: Random = Random.Default): Request? {
        val list = pool.filter { it.id !in exclude }.ifEmpty { return null }
        val ws = list.map { weight(it, past, now, together) }
        var x = rnd.nextDouble() * ws.sum()
        for ((i, r) in list.withIndex()) { x -= ws[i]; if (x <= 0) return r }
        return list.last()
    }

    /** How many more requests a missing supply would open (the rest of their needs being at home). */
    fun opens(s: Supply, all: List<Request>, pantry: Set<String>, living: Set<Folk>, ages: List<Int>) =
        all.count { r -> r.folk in living && fitsAges(r, ages) && s in r.needs && r.needs.all { it == s || it.id in pantry } }
}
