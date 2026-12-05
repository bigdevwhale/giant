package app.giant.domain

/** Craft supplies in the pantry. Pictures are sup_<id> (tools/catalog.py, same order). */
enum class Supply(val ru: String, val en: String, val common: Boolean = false) {
    PENCILS("Цветные карандаши", "Coloured pencils", true),
    CRAYONS("Восковые мелки", "Wax crayons", true),
    MARKERS("Фломастеры", "Felt-tip pens", true),
    WATERCOLOR("Акварель", "Watercolours"),
    GOUACHE("Гуашь", "Poster paint"),
    BRUSHES("Кисточки", "Brushes"),
    FINGER_PAINT("Пальчиковые краски", "Finger paint"),
    PAPER("Бумага для рисования", "Drawing paper", true),
    COLORING("Раскраски", "Colouring pages", true),
    COLOR_PAPER("Цветная бумага", "Coloured paper", true),
    CARDBOARD("Картон", "Cardboard", true),
    GLUE_STICK("Клей-карандаш", "Glue stick", true),
    PVA("Клей ПВА", "White glue"),
    SCISSORS("Детские ножницы", "Child scissors", true),
    TAPE("Малярный скотч", "Masking tape", true),
    PLASTICINE("Пластилин", "Modelling clay", true),
    PLAYDOUGH("Тесто для лепки", "Play dough"),
    FLOUR_SALT("Мука и соль", "Flour and salt", true),
    DUPLO("Крупный конструктор", "Big bricks", true),
    BLOCKS("Кубики", "Wooden blocks", true),
    PUZZLE("Пазлы", "Puzzles", true),
    STICKERS("Наклейки", "Stickers", true),
    FOIL("Фольга", "Kitchen foil", true),
    PASTA("Макароны", "Dry pasta", true),
    GRAIN("Крупа", "Rice and beans", true),
    BUTTONS("Пуговицы", "Buttons"),
    YARN("Пряжа", "Yarn"),
    COTTON("Ватные диски и шарики", "Cotton wool", true),
    ROLLS("Втулки от бумаги", "Cardboard rolls", true),
    BOX("Картонная коробка", "Cardboard box", true),
    PLATES("Бумажные тарелки", "Paper plates"),
    CHALK("Мелки для асфальта", "Street chalk"),
    SPONGE("Губки", "Sponges", true),
    BASIN("Тазик", "Basin", true),
    FOOD_COLOR("Пищевые красители", "Food colouring"),
    POMPOMS("Помпоны", "Pompoms"),
    ;

    val id get() = name.lowercase()
    val title get() = if (Lang.ru) ru else en
    val pic get() = "sup_$id"

    companion object {
        private val byId = entries.associateBy { it.id }
        fun of(id: String) = byId[id]
    }
}
