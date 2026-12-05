package app.giant.domain

import java.util.Calendar
import kotlin.math.abs

/** The language the app speaks right now (set from the activity's locale). */
object Lang { @Volatile var ru = true }

fun tr(ru: String, en: String) = if (Lang.ru) ru else en

fun plural(n: Long, one: String, few: String, many: String): String {
    val a = abs(n) % 100; val b = a % 10
    return if (a in 11..14) many else when (b) { 1L -> one; 2L, 3L, 4L -> few; else -> many }
}

fun minutes(n: Int) = if (Lang.ru) "$n мин" else "$n min"

/** «1 ч 20 мин», «35 мин». */
fun duration(ms: Long): String {
    val m = (ms / 60_000).toInt()
    if (m < 60) return minutes(m)
    val h = m / 60; val r = m % 60
    return if (Lang.ru) (if (r == 0) "$h ч" else "$h ч $r мин") else (if (r == 0) "$h h" else "$h h $r min")
}

/** «3:07» for the running timer. */
fun clock(ms: Long): String {
    val s = (ms / 1000).coerceAtLeast(0)
    val h = s / 3600; val m = (s % 3600) / 60; val sec = s % 60
    return if (h > 0) "%d:%02d:%02d".format(h, m, sec) else "%d:%02d".format(m, sec)
}

fun times(n: Int) = if (Lang.ru) "$n ${plural(n.toLong(), "раз", "раза", "раз")}" else if (n == 1) "once" else "$n times"
fun crafts(n: Int) = if (Lang.ru) "$n ${plural(n.toLong(), "поделка", "поделки", "поделок")}" else "$n ${if (n == 1) "craft" else "crafts"}"
fun days(n: Int) = if (Lang.ru) "$n ${plural(n.toLong(), "день", "дня", "дней")}" else "$n ${if (n == 1) "day" else "days"}"

const val DAY = 86_400_000L

/** Midnight of the day [t] falls in, local time. */
fun dayStart(t: Long): Long = Calendar.getInstance().apply {
    timeInMillis = t; set(Calendar.HOUR_OF_DAY, 0); set(Calendar.MINUTE, 0); set(Calendar.SECOND, 0); set(Calendar.MILLISECOND, 0)
}.timeInMillis

/** Monday 00:00 of the week [t] falls in. */
fun weekStart(t: Long): Long = Calendar.getInstance().apply {
    timeInMillis = dayStart(t)
    val dow = (get(Calendar.DAY_OF_WEEK) + 5) % 7 // Monday = 0
    add(Calendar.DAY_OF_YEAR, -dow)
}.timeInMillis

fun hourOf(t: Long) = Calendar.getInstance().apply { timeInMillis = t }.get(Calendar.HOUR_OF_DAY)

/** «сегодня», «вчера», «12 марта». */
fun dayName(t: Long, now: Long = System.currentTimeMillis()): String {
    val d = ((dayStart(now) - dayStart(t)) / DAY).toInt()
    if (d == 0) return tr("сегодня", "today")
    if (d == 1) return tr("вчера", "yesterday")
    val c = Calendar.getInstance().apply { timeInMillis = t }
    val day = c.get(Calendar.DAY_OF_MONTH); val m = c.get(Calendar.MONTH)
    return if (Lang.ru) "$day ${MONTHS_OF[m]}" else "${MONTHS_EN[m]} $day"
}

/** «2 года 3 месяца», «1 year 5 months». */
fun ageText(birth: Long, now: Long = System.currentTimeMillis()): String {
    val months = ageMonths(birth, now)
    val y = months / 12; val m = months % 12
    val ys = if (Lang.ru) "$y ${plural(y.toLong(), "год", "года", "лет")}" else "$y ${if (y == 1) "year" else "years"}"
    val ms = if (Lang.ru) "$m ${plural(m.toLong(), "месяц", "месяца", "месяцев")}" else "$m ${if (m == 1) "month" else "months"}"
    return when { y == 0 -> ms; m == 0 -> ys; else -> "$ys $ms" }
}

fun ageMonths(birth: Long, now: Long = System.currentTimeMillis()): Int {
    val b = Calendar.getInstance().apply { timeInMillis = birth }
    val n = Calendar.getInstance().apply { timeInMillis = now }
    var m = (n.get(Calendar.YEAR) - b.get(Calendar.YEAR)) * 12 + n.get(Calendar.MONTH) - b.get(Calendar.MONTH)
    if (n.get(Calendar.DAY_OF_MONTH) < b.get(Calendar.DAY_OF_MONTH)) m--
    return m.coerceAtLeast(0)
}

val MONTHS_OF = listOf("января", "февраля", "марта", "апреля", "мая", "июня", "июля", "августа", "сентября", "октября", "ноября", "декабря")
val MONTHS_RU = listOf("Январь", "Февраль", "Март", "Апрель", "Май", "Июнь", "Июль", "Август", "Сентябрь", "Октябрь", "Ноябрь", "Декабрь")
val MONTHS_EN = listOf("January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December")
fun monthName(m: Int) = if (Lang.ru) MONTHS_RU[m] else MONTHS_EN[m]
