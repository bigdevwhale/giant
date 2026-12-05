package app.giant.domain

import org.json.JSONArray
import org.json.JSONObject

/** One activity, written as a townsperson's request (assets/requests.json). */
class Request(
    val id: String,
    val folk: Folk,
    val ageMin: Int, val ageMax: Int,
    val minutes: Int, val prep: Int,
    val mess: Int, val energy: Int,
    val places: Set<String>,
    val needs: List<Supply>, val extra: List<Supply>,
    val skills: Set<Skill>,
    val becomes: String,
    private val ru: Words, private val en: Words,
) {
    class Words(val title: String, val ask: String, val steps: List<String>, val tip: String)

    private val w get() = if (Lang.ru) ru else en
    val title get() = w.title
    val ask get() = w.ask
    val steps get() = w.steps
    val tip get() = w.tip

    fun fitsAge(months: Int) = months >= ageMin * 12 - 3 && months < (ageMax + 1) * 12
}

enum class Skill(val ru: String, val en: String) {
    HANDS("Ловкие руки", "Clever hands"),
    SPEECH("Речь", "Speech"),
    COLOR("Цвет и форма", "Colour and shape"),
    COUNT("Счёт и логика", "Counting and logic"),
    BODY("Тело", "Body"),
    IMAGINE("Фантазия", "Imagination"),
    SENSES("Ощущения", "Senses"),
    ;

    val title get() = if (Lang.ru) ru else en
    val id get() = name.lowercase()
}

object Requests {
    @Volatile private var all: List<Request> = emptyList()
    private var byId: Map<String, Request> = emptyMap()

    val list get() = all
    fun of(id: String) = byId[id]

    fun load(json: String) {
        val arr = JSONArray(json)
        all = (0 until arr.length()).mapNotNull { runCatching { parse(arr.getJSONObject(it)) }.getOrNull() }
        byId = all.associateBy { it.id }
    }

    private fun parse(o: JSONObject): Request {
        fun sup(k: String) = o.optJSONArray(k)?.let { a -> (0 until a.length()).mapNotNull { Supply.of(a.getString(it)) } } ?: emptyList()
        fun words(k: String): Request.Words {
            val w = o.getJSONObject(k)
            val st = w.getJSONArray("steps")
            return Request.Words(w.getString("title"), w.getString("ask"), (0 until st.length()).map { st.getString(it) }, w.optString("tip"))
        }
        val age = o.getJSONArray("age")
        val places = o.optJSONArray("place")?.let { a -> (0 until a.length()).map { a.getString(it) }.toSet() } ?: setOf("home")
        val skills = o.optJSONArray("skills")?.let { a -> (0 until a.length()).mapNotNull { s -> Skill.entries.firstOrNull { it.id == a.getString(s) } }.toSet() } ?: emptySet()
        return Request(
            o.getString("id"), Folk.of(o.getString("folk")), age.getInt(0), age.getInt(1),
            o.optInt("min", 15), o.optInt("prep", 2), o.optInt("mess", 0), o.optInt("energy", 1),
            places, sup("needs"), sup("extra"), skills, o.optString("becomes", "toy"), words("ru"), words("en"),
        )
    }
}
