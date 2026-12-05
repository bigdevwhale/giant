package app.giant.domain

/**
 * The tiny townsfolk. Each has a trade (a kind of play), a house on the rug and a picture
 * (folk_<id>_ask, folk_<id>_joy; house_<id>). Seven live in town from the start, the others move in
 * as the giant finishes requests.
 *
 * [x], [y] place the house on the town picture (fractions of its width and height, the house's foot).
 */
enum class Folk(
    val ruName: String, val enName: String, val ruTrade: String, val enTrade: String,
    val she: Boolean, val arrive: Int, val x: Float, val y: Float,
) {
    PAINTER("Охра", "Ochre", "художница", "the painter", true, 0, 0.25f, 0.31f),
    POSTMAN("Штемпель", "Stamp", "почтальон", "the postman", false, 0, 0.75f, 0.31f),
    TAILOR("Булавка", "Pin", "портниха", "the tailor", true, 0, 0.22f, 0.43f),
    POTTER("Комок", "Lump", "скульптор", "the sculptor", false, 0, 0.48f, 0.42f),
    BUILDER("Каска", "Hardhat", "строительница", "the builder", true, 0, 0.77f, 0.44f),
    LIBRARIAN("Закладка", "Bookmark", "библиотекарь", "the librarian", false, 0, 0.27f, 0.55f),
    LAMPLIGHTER("Фитиль", "Wick", "фонарщик", "the lamplighter", false, 0, 0.79f, 0.56f),
    BAKER("Плюшка", "Bun", "пекарша", "the baker", true, 2, 0.53f, 0.54f),
    GARDENER("Росток", "Sprout", "садовник", "the gardener", false, 4, 0.22f, 0.67f),
    MUSICIAN("Трель", "Trill", "музыкант", "the musician", false, 7, 0.48f, 0.66f),
    FIREFIGHTER("Искра", "Spark", "пожарная", "the firefighter", true, 10, 0.75f, 0.68f),
    DOCTOR("Пилюля", "Pill", "доктор", "the doctor", true, 14, 0.27f, 0.79f),
    INVENTOR("Винтик", "Cog", "изобретатель", "the inventor", false, 18, 0.50f, 0.80f),
    SAILOR("Якорь", "Anchor", "лодочник", "the boatman", false, 23, 0.70f, 0.79f),
    ;

    val id get() = name.lowercase()
    val title get() = if (Lang.ru) "${ruTrade.replaceFirstChar { it.uppercase() }} $ruName" else "$enName ${enTrade}"
    val nameOnly get() = if (Lang.ru) ruName else enName
    val trade get() = if (Lang.ru) ruTrade else enTrade
    val ask get() = "folk_${id}_ask"
    val joy get() = "folk_${id}_joy"
    val house get() = "house_$id"

    /** «переехал» / «переехала». */
    fun g(m: String, f: String) = if (she) f else m

    /** What this trade is about, for the resident's page. */
    val about: String
        get() = when (this) {
            PAINTER -> tr("Рисунки и краски", "Drawing and painting")
            POSTMAN -> tr("Раскраски, наклейки и письма", "Colouring, stickers and letters")
            TAILOR -> tr("Аппликации, клей и бусы", "Gluing, collage and threading")
            POTTER -> tr("Пластилин и тесто для лепки", "Clay and play dough")
            BUILDER -> tr("Конструктор и кубики", "Bricks and blocks")
            LIBRARIAN -> tr("Пазлы, книжки и сортировки", "Puzzles, books and sorting")
            LAMPLIGHTER -> tr("Тихие игры, когда сил нет", "Quiet games for a tired grown-up")
            BAKER -> tr("Кухня и солёное тесто", "Kitchen and salt dough")
            GARDENER -> tr("Природа, крупы и ощущения", "Nature and sensory play")
            MUSICIAN -> tr("Музыка, ритм и танцы", "Music, rhythm and dance")
            FIREFIGHTER -> tr("Подвижные игры", "Moving games")
            DOCTOR -> tr("Ролевые игры", "Pretend play")
            INVENTOR -> tr("Коробки, втулки и всё ненужное", "Boxes, rolls and recycling")
            SAILOR -> tr("Вода и купание", "Water and bath play")
        }

    companion object {
        fun of(id: String) = entries.firstOrNull { it.id == id } ?: PAINTER
        /** Who lives in town after [done] finished requests. */
        fun living(done: Int) = entries.filter { it.arrive <= done }
        fun next(done: Int) = entries.filter { it.arrive > done }.minByOrNull { it.arrive }
    }
}

/** The mayor: he greets the giant, announces newcomers and opens the weekly festival. */
object Mayor {
    val name get() = tr("Мэр Пуговкин", "Mayor Button")
    const val ask = "folk_mayor_ask"
    const val joy = "folk_mayor_joy"
    const val house = "house_mayor"
}

/** The thank-you note a resident leaves the next day, by what the craft became in town. */
fun thanks(becomes: String): String = when (becomes) {
    "sign" -> tr("Вывеска висит над дверью. Прохожие останавливаются и улыбаются!", "The sign hangs over my door. People stop and smile!")
    "mural" -> tr("Мы повесили картину на стену, и вся улица стала веселее.", "We hung the picture on the wall and the whole street looks brighter.")
    "statue" -> tr("Поставили на площади. Голуби в восторге, а я ещё больше!", "It stands on the square now. The pigeons love it, and I love it more!")
    "flag" -> tr("Флажок развевается на крыше. Его видно с самого моста!", "The flag flies on my roof. You can see it from the bridge!")
    "garden" -> tr("Теперь у нас самый красивый садик на всём коврике.", "Now we have the prettiest garden on the whole rug.")
    "bridge" -> tr("Ходим по мосту туда-сюда целый день. Спасибо!", "We walk across the bridge all day long. Thank you!")
    "tower" -> tr("С башни видно даже кровать великана! Ну, почти.", "From the tower you can see the giant's bed! Well, almost.")
    "letter" -> tr("Письмо дошло! Читаю его всем соседям по очереди.", "The letter arrived! I read it to every neighbour in turn.")
    "map" -> tr("По карте больше никто не теряется. Даже я.", "Nobody gets lost with the map. Not even me.")
    "portrait" -> tr("Портрет повесили над камином. Очень похож!", "The portrait hangs over the fireplace. A perfect likeness!")
    "cake" -> tr("Угощение съели за минуту. Все просят ещё!", "The treat was gone in a minute. Everyone wants more!")
    "boat" -> tr("Лодка плавает по пруду, и все хотят покататься.", "The boat sails on the pond and everyone wants a ride.")
    "music" -> tr("Весь вечер танцевали под твою музыку!", "We danced to your music all evening!")
    "show" -> tr("Вот это было представление! Город до сих пор хлопает.", "What a show! The town is still clapping.")
    "machine" -> tr("Машина работает! Гудит, крутится и иногда чихает.", "The machine works! It hums, spins and sometimes sneezes.")
    "lamp" -> tr("Ночью стало светло и уютно. Спалось отлично.", "The night was bright and cosy. I slept wonderfully.")
    "book" -> tr("Книжка стоит на самой главной полке библиотеки.", "The book stands on the very best shelf of the library.")
    "toy" -> tr("Дети в городе играют с ней с утра до вечера.", "The town children play with it from morning till night.")
    "road" -> tr("По новой дороге ездят все тележки города.", "Every cart in town drives along the new road.")
    "parade" -> tr("Устроили парад в твою честь! Жаль, тебя там не было.", "We held a parade for you! Shame you missed it.")
    else -> tr("Спасибо! Это лучший подарок за всю неделю.", "Thank you! The best present all week.")
}
