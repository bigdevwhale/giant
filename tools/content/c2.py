# Potter, builder, librarian, lamplighter.
E = []
r = E.append

# ——— potter: clay & dough ———
r(("snails", "potter", "2-5", 15, 1, 0, 1, "hr", "plasticine", "", "hands imagine", "statue",
   "Улитки для сада", "В саду у Ростка завелись улитки, но такие тихие, что их никто не видел. Слепишь парочку?",
   "Покажите, как скатать колбаску|Скрутите её спиралью – это домик|Добавьте ещё одну колбаску – тело с рожками", "Малыши могут просто катать колбаски, а вы сворачивайте.",
   "Garden snails", "Snails have moved into Sprout's garden, but they're so quiet no one's seen them. Could you make a couple?",
   "Show how to roll a sausage|Coil it into a spiral – the shell|Add another sausage for the body with horns", "Little ones can just roll sausages while you coil them."))
r(("dough_cookies", "potter", "1-4", 15, 2, 1, 0, "h", "playdough", "", "hands senses", "cake",
   "Печенье из теста", "Плюшка заболела, а покупатели ждут печенье. Испечёшь из теста для лепки?",
   "Дайте тесто, скалку или бутылку|Пусть ребёнок раскатает лепёшку и вырезает формочкой или стаканом|Разложите «печенье» на тарелке и угощайте игрушки", "Нет формочек – подойдут крышки, стаканчик и пальцы.",
   "Dough cookies", "Bun is ill and customers are waiting for cookies. Will you bake some from play dough?",
   "Hand over dough and a rolling pin or a bottle|Let the child roll it flat and cut with a cutter or a cup|Lay the 'cookies' on a plate and serve the toys", "No cutters – lids, a cup and fingers do."))
r(("hedgehog", "potter", "2-5", 15, 2, 0, 1, "h", "plasticine pasta", "", "hands senses", "statue",
   "Ёжик с иголками", "Ночью кто-то шуршит под кроватью. Наверное, ёжик! Слепишь его, чтобы мы не боялись?",
   "Скатайте шар и вытяните носик|Пусть ребёнок втыкает макаронины-иголки|Сделайте глазки из маленьких шариков", "Вместо макарон – спички без головок или зубочистки, если ребёнок постарше.",
   "Prickly hedgehog", "Something rustles under the bed at night. A hedgehog, surely! Will you make one so we're not scared?",
   "Roll a ball and pull out a nose|Let the child poke in pasta spines|Add eyes from tiny balls", "Older ones can use toothpicks instead of pasta."))
r(("rainbow_balls", "potter", "1-3", 10, 1, 0, 0, "hr", "plasticine", "", "hands color count", "toy",
   "Горошины", "Мне для работы нужны маленькие горошинки, а пальцы у меня толстые. Наскатаешь?",
   "Отщипните кусочек пластилина|Покажите, как катать шарик между ладошками|Складывайте горошины в крышечку и считайте", "Твёрдый пластилин погрейте в руках или в тёплой воде в пакете.",
   "Little peas", "I need tiny peas for my work but my fingers are too big. Could you roll some?",
   "Pinch off a bit of clay|Show how to roll a ball between the palms|Put the peas in a lid and count them", "Warm hard clay in your hands or a bag in warm water."))
r(("pizza", "potter", "2-5", 15, 2, 0, 1, "h", "playdough", "plasticine", "hands imagine speech", "cake",
   "Пицца для города", "Весь город проголодался! Приготовишь большую пиццу из теста?",
   "Раскатайте лепёшку|Пусть ребёнок сделает начинку: кружочки-колбаску, горошек, сыр-полоски|Нарежьте пиццу пластиковым ножом и раздайте игрушкам", "Спрашивайте, кому какой кусок – и сколько всего кусков получилось.",
   "Pizza for town", "The whole town's hungry! Will you make a big pizza from dough?",
   "Roll out a base|Let the child make toppings: sausage circles, peas, cheese strips|Cut it with a plastic knife and serve the toys", "Ask who gets which slice and how many slices there are."))
r(("footprints", "potter", "1-4", 10, 1, 0, 0, "h", "playdough", "", "senses hands imagine", "road",
   "Следы на тесте", "По городу прошёл кто-то большой, а мы не поняли кто. Покажешь, какие бывают следы?",
   "Раскатайте тесто толстым блином|Шагайте игрушками по тесту и смотрите, какие остаются следы|Отпечатайте пуговицу, вилку, крышку – угадывайте, что это", "Можно лежать на диване и только угадывать.",
   "Footprints in dough", "Someone big walked through town and we couldn't tell who. Will you show us what tracks look like?",
   "Roll the dough into a thick pancake|Walk toys across and look at the prints|Press a button, a fork, a lid – guess what made them", "You can lie on the sofa and just do the guessing."))
r(("clay_family", "potter", "4-6", 20, 1, 0, 1, "h", "plasticine", "", "hands imagine speech", "statue",
   "Скульптура семьи", "Комок открывает музей. Слепишь для него свою семью?",
   "Покажите: голова – шарик, туловище – колбаска, руки и ноги – тонкие колбаски|Пусть ребёнок слепит каждого члена семьи|Устройте им фотосессию", "Не бойтесь смешных пропорций – музей современный.",
   "Family sculpture", "Lump is opening a museum. Will you sculpt your family for it?",
   "Show: head – a ball, body – a sausage, arms and legs – thin sausages|Let the child make each family member|Give them a photo shoot", "Funny proportions are fine – it's a modern museum."))
r(("worms_pasta", "potter", "1-3", 10, 1, 0, 0, "h", "playdough", "", "hands senses", "toy",
   "Червячки", "У Ростка в огороде не хватает червячков, а без них земля сухая. Наделаешь?",
   "Дайте кусок теста|Катайте червячков на столе ладошкой|Сделайте длинного, короткого, толстого – сравните", "Можно резать червячков пластиковым ножом – малышам это очень нравится.",
   "Worms", "Sprout's veggie patch is short of worms and the soil's gone dry. Will you make some?",
   "Hand over a lump of dough|Roll worms on the table with a palm|Make long, short, fat ones – compare", "Toddlers love cutting the worms with a plastic knife."))
r(("dino_eggs", "potter", "3-6", 15, 3, 0, 1, "h", "plasticine", "", "hands imagine", "toy",
   "Яйца с сюрпризом", "Изобретатель Винтик нашёл странные яйца. Что внутри – никто не знает!",
   "Спрячьте мелкие игрушки внутрь пластилиновых шаров|Перемешайте яйца|Пусть ребёнок разламывает и угадывает, кто вылупился", "Потом поменяйтесь: ребёнок прячет, вы ищете.",
   "Surprise eggs", "Cog the inventor found some odd eggs. Nobody knows what's inside!",
   "Hide small toys inside clay balls|Mix the eggs up|Let the child break them open and guess who hatched", "Then swap: the child hides, you find."))
r(("clay_road", "potter", "2-5", 10, 1, 0, 0, "r", "plasticine", "", "hands imagine", "road",
   "Пластилиновые буквы", "Почтальону нужны буквы для вывесок, а они все растерялись. Слепишь первую букву своего имени?",
   "Скатайте длинные колбаски|Выложите из них первую букву имени ребёнка|Добавьте буквы мамы и папы", "Малышам вместо букв – круг, палочка, змейка.",
   "Clay letters", "The postman needs letters for signs and they've all gone missing. Can you make the first letter of your name?",
   "Roll long sausages|Shape the first letter of the child's name|Add mum's and dad's letters", "For toddlers: a circle, a stick, a snake instead."))
r(("salt_handprint", "potter", "1-6", 15, 10, 1, 1, "h", "flour_salt", "gouache", "senses hands", "statue",
   "Отпечаток ладошки", "На площади есть Аллея великанов, но твоего отпечатка там ещё нет!",
   "Смешайте стакан муки, полстакана соли и немного воды – получится тесто|Раскатайте лепёшку толщиной с палец|Пусть ребёнок прижмёт ладошку|Высушите на батарее или в духовке на 100°", "Через пару дней отпечаток можно раскрасить – хороший подарок бабушке.",
   "Handprint keepsake", "There's a Giants' Walk on the square, but your print isn't there yet!",
   "Mix a cup of flour, half a cup of salt and some water into dough|Roll it a finger thick|Let the child press a hand in|Dry it on a radiator or in a 100°C oven", "Paint it in a couple of days – a lovely present for granny."))

# ——— builder: bricks & blocks ———
r(("tower_sky", "builder", "1-5", 10, 0, 0, 1, "h", "blocks", "duplo", "hands count body", "tower",
   "Башня до неба", "Мне нужна высокая-высокая башня, чтобы видеть весь город. Построишь?",
   "Высыпьте кубики|Стройте по очереди: кубик вы, кубик ребёнок|Считайте этажи, а когда упадёт – радуйтесь вместе", "Падение – главная часть игры. Пусть рушит сам.",
   "Tower to the sky", "I need a tall, tall tower to see the whole town. Will you build one?",
   "Tip out the blocks|Take turns: one block you, one the child|Count the floors and cheer when it falls", "The crash is the best bit. Let them knock it down."))
r(("garage", "builder", "2-5", 20, 0, 0, 1, "h", "duplo", "", "hands imagine", "machine",
   "Гараж для машинок", "Машинки в городе ночуют прямо на улице. Построишь им гараж?",
   "Достаньте конструктор и пару машинок|Постройте вместе стены и крышу|Загоняйте машинки и выгоняйте по очереди: кто первый на работу?", "Добавьте ворота из одной детали – их интересно открывать.",
   "A garage", "The town's cars sleep out in the street. Will you build them a garage?",
   "Get out the bricks and a few cars|Build walls and a roof together|Drive the cars in and out in turn: who's off to work first?", "Add a one-brick gate – it's fun to open."))
r(("bridge_pond", "builder", "2-6", 15, 1, 0, 1, "h", "blocks", "duplo", "hands count imagine", "bridge",
   "Мост через речку", "Через речку не пройти! Без моста Каска не может доставить кирпичи.",
   "Положите на пол синее полотенце или шарф – это речка|Постройте два столбика по берегам|Положите сверху длинный кубик или книжку, проверьте машинкой", "Сделайте речку шире – мост придётся придумывать.",
   "A bridge", "No way across the river! Hardhat can't deliver bricks without a bridge.",
   "Lay a blue towel or scarf on the floor for a river|Build two pillars on the banks|Put a long block or a book across and test it with a car", "Widen the river and they'll have to invent a longer bridge."))
r(("color_tower", "builder", "2-4", 10, 0, 0, 0, "h", "duplo", "", "color count hands", "tower",
   "Башни по цветам", "Каска перепутала все кирпичи! Разберёшь их по цветам?",
   "Высыпьте детали|Начните три башни: красную, синюю, жёлтую|Пусть ребёнок достраивает каждую своим цветом", "Можно сидеть рядом и только называть цвета.",
   "Colour towers", "Hardhat mixed up all her bricks! Will you sort them by colour?",
   "Tip out the bricks|Start three towers: red, blue, yellow|Let the child add to each in its colour", "You can sit nearby and just name the colours."))
r(("zoo", "builder", "2-6", 20, 0, 0, 1, "h", "blocks", "duplo", "imagine speech hands", "toy",
   "Зоопарк для игрушек", "Игрушечные звери разбежались по всему коврику! Построишь им зоопарк?",
   "Соберите игрушечных зверей|Постройте каждому вольер из кубиков|Проведите экскурсию: кто что ест, кто как кричит", "Голоса зверей можно изображать лёжа – тоже работает.",
   "A toy zoo", "The toy animals ran all over the rug! Will you build them a zoo?",
   "Gather the toy animals|Build each one a pen from blocks|Give a tour: who eats what, who makes what noise", "Doing the animal noises lying down works too."))
r(("copy_build", "builder", "3-6", 15, 0, 0, 1, "h", "duplo", "", "count color hands", "machine",
   "Построй как у меня", "Мне нужно десять одинаковых домиков. Повторишь за мной?",
   "Соберите простую фигуру из 3–4 деталей|Пусть ребёнок соберёт такую же|Поменяйтесь ролями: теперь вы повторяете за ним", "Ошибайтесь иногда нарочно – пусть он вас поправляет.",
   "Build like me", "I need ten identical houses. Can you copy mine?",
   "Build a simple shape from 3–4 bricks|Let the child build the same|Swap roles: now you copy theirs", "Make mistakes on purpose sometimes – let them correct you."))
r(("house_folk", "builder", "3-6", 20, 0, 0, 1, "h", "duplo", "blocks", "imagine hands speech", "tower",
   "Дом для нового жителя", "К нам в город кто-то переезжает, а дом ещё не готов! Построишь?",
   "Решите, кто переезжает: игрушка, кукла, зверь|Постройте дом с дверью и окном|Заселите жильца и устройте новоселье", "Спросите, что жильцу нужно в доме: кровать, кухня, бассейн?",
   "A house for a newcomer", "Someone is moving to town and the house isn't ready! Will you build it?",
   "Decide who's moving in: a toy, a doll, an animal|Build a house with a door and a window|Move them in and throw a housewarming", "Ask what they need: a bed, a kitchen, a pool?"))
r(("knock_bowling", "builder", "1-5", 10, 1, 0, 1, "h", "blocks", "", "body count", "show",
   "Кегли из кубиков", "Каска строит, а Искра проверяет, крепко ли. Сбей башенки мячиком!",
   "Поставьте 3–5 башенок из кубиков|Отойдите на пару шагов|Катите мячик и считайте, сколько упало", "Пусть ребёнок сам и расставляет – это половина игры.",
   "Block bowling", "Hardhat builds, Spark tests how sturdy it is. Knock the towers down with a ball!",
   "Stand 3–5 little towers|Step back a few paces|Roll a ball and count how many fall", "Let the child set them up – that's half the game."))
r(("tape_city", "builder", "2-6", 20, 5, 0, 1, "h", "tape blocks", "", "imagine body hands", "road",
   "Город на полу", "Нам тесно на коврике. Построим новый район прямо на полу?",
   "Наклейте малярным скотчем на пол дороги и перекрёстки|Поставьте дома из кубиков|Катайте машинки и придумывайте, кто куда едет", "Скотч легко снимается с ламината и плитки, с ковра хуже.",
   "Floor city", "We're cramped on the rug. Shall we build a new district right on the floor?",
   "Tape roads and crossings on the floor|Put up block houses|Drive cars about and make up where they go", "Tape lifts easily from laminate and tiles, less so from carpet."))
r(("train", "builder", "1-4", 10, 0, 0, 0, "h", "duplo", "blocks", "count imagine speech", "machine",
   "Поезд в гости", "Жители хотят съездить в гости к бабушке на другой конец коврика. Нужен поезд!",
   "Выложите кубики в ряд – вагоны|Посадите в каждый вагон игрушку|Возите поезд по комнате и объявляйте остановки", "Можно лежать и только объявлять: «Станция Диван!»",
   "A train", "The townsfolk want to visit granny at the far end of the rug. They need a train!",
   "Line up blocks as carriages|Put a toy in each|Drive the train round the room calling out stops", "You can lie down and just announce: 'Sofa Station!'"))
r(("ship_build", "builder", "3-6", 15, 0, 0, 1, "h", "duplo", "", "imagine hands", "boat",
   "Корабль из деталей", "Лодочнику Якорю нужен корабль побольше лодки. Построишь?",
   "Соберите вместе дно и борта|Пусть ребёнок добавит мачту, капитанский мостик и пушку|Отправьтесь в плавание по ковру", "Старшим предложите построить и порт.",
   "A brick ship", "Anchor the boatman needs something bigger than a rowing boat. Will you build a ship?",
   "Build the hull and sides together|Let the child add a mast, a bridge and a cannon|Set sail across the rug", "Older ones can build a harbour too."))

# ——— librarian: puzzles, books, sorting ———
r(("puzzle_map", "librarian", "2-6", 15, 0, 0, 0, "hr", "puzzle", "", "count color hands", "map",
   "Пазл для библиотеки", "Картина в библиотеке рассыпалась на кусочки! Соберёшь?",
   "Выберите пазл по возрасту|Найдите сначала уголки и края|Называйте, что на кусочке: глаз, небо, колесо", "Если трудно, подложите под пазл картинку с коробки.",
   "Library puzzle", "The picture in the library fell to pieces! Will you put it back together?",
   "Pick a puzzle for their age|Find the corners and edges first|Name what's on each piece: an eye, sky, a wheel", "If it's hard, lay the box picture underneath."))
r(("book_hunt", "librarian", "2-6", 10, 0, 0, 0, "hr", "", "", "speech count", "book",
   "Найди на картинке", "Закладка потерял очки, и теперь ничего не видит. Поищешь за него?",
   "Откройте книжку с большими картинками|Просите найти: кошку, что-нибудь красное, три яблока|Потом пусть ребёнок загадывает вам", "Работает даже лёжа – нужна только книжка.",
   "Find in the picture", "Bookmark lost his glasses and can't see a thing. Will you look for him?",
   "Open a book with big pictures|Ask them to find: a cat, something red, three apples|Then let the child set you puzzles", "Works lying down – all you need is a book."))
r(("socks_pairs", "librarian", "2-5", 10, 1, 0, 0, "h", "", "", "count color speech", "toy",
   "Найди пару носкам", "Великанские носки перепутались, и в городе от них никакой пользы! Разберёшь по парам?",
   "Высыпьте кучу чистых носков|Найдите вместе первую пару|Пусть ребёнок ищет остальные, а вы складываете", "Заодно и бельё разобрали.",
   "Sock pairs", "The giant's socks are all muddled and no use to anyone! Will you pair them up?",
   "Tip out a heap of clean socks|Find the first pair together|Let the child find the rest while you fold", "Laundry sorted too."))
r(("memory_cards", "librarian", "3-6", 15, 5, 0, 0, "hr", "paper markers", "", "count speech", "book",
   "Найди пару", "В библиотеке перепутались карточки. Найдёшь одинаковые?",
   "Нарисуйте на карточках по две одинаковые картинки: 4–6 пар|Переверните и перемешайте|Открывайте по две – совпало, забираете", "Малышам хватит трёх пар картинками вверх.",
   "Memory pairs", "The library cards got mixed up. Can you find the matching ones?",
   "Draw pairs of pictures on cards: 4–6 pairs|Turn them over and shuffle|Flip two at a time – a match, you keep them", "Three face-up pairs is enough for toddlers."))
r(("sort_spoons", "librarian", "1-3", 10, 1, 0, 0, "h", "", "", "count hands", "toy",
   "Ложки и крышки", "Закладке подарили целую кухню посуды, а он не знает, что куда. Поможешь?",
   "Насыпьте в миску ложки, крышечки, прищепки|Поставьте пару пустых мисок|Попросите разложить: ложки сюда, крышки туда", "Самые маленькие просто перекладывают – это тоже здорово.",
   "Spoons and lids", "Someone gave Bookmark a whole kitchen of dishes and he doesn't know where things go. Will you help?",
   "Fill a bowl with spoons, lids, pegs|Set out a couple of empty bowls|Ask: spoons here, lids there", "The littlest just move things – that's great too."))
r(("story_time", "librarian", "1-6", 15, 0, 0, 0, "hr", "", "", "speech imagine", "book",
   "Сказка с продолжением", "В библиотеке тихий час. Почитаешь вслух нашим жителям?",
   "Возьмите любимую книжку|Читайте, а на интересном месте спрашивайте: а что дальше?|Пусть ребёнок досочиняет конец", "Отлично подходит, когда силы на нуле.",
   "Story with a twist", "It's quiet hour at the library. Will you read to our townsfolk?",
   "Take a favourite book|Read, and at the exciting bit ask: what happens next?|Let the child invent the ending", "Perfect when you're out of energy."))
r(("what_missing", "librarian", "3-6", 10, 0, 0, 0, "hr", "", "", "count speech", "book",
   "Что пропало", "В библиотеке завёлся воришка – всё время что-то пропадает! Поймаешь его?",
   "Разложите 4–5 игрушек или предметов|Ребёнок закрывает глаза, вы убираете один|Угадывает, что пропало, потом меняетесь", "В кафе подойдут сахарницы, ложки и салфетки.",
   "What's missing", "There's a thief in the library – things keep vanishing! Will you catch them?",
   "Set out 4–5 toys or objects|The child shuts their eyes, you take one away|They guess what's gone, then swap", "In a café use sugar packets, spoons and napkins."))
r(("shadow_match", "librarian", "4-6", 15, 5, 0, 0, "h", "paper pencils", "", "count hands", "map",
   "Найди тень", "Тени в городе отклеились от своих хозяев! Вернёшь каждую на место?",
   "Обведите на листе 4–5 предметов: ложку, ключ, кубик|Закрасьте контуры карандашом – это тени|Пусть ребёнок положит каждый предмет на свою тень", "Обведите и игрушки, и ладошку ребёнка.",
   "Match the shadow", "The town's shadows came unstuck from their owners! Can you put each back?",
   "Trace 4–5 objects on paper: a spoon, a key, a block|Shade the outlines in – those are shadows|Let the child lay each object on its shadow", "Trace toys and the child's hand too."))
r(("big_small", "librarian", "2-4", 10, 0, 0, 0, "hr", "", "", "count speech", "book",
   "Большой и маленький", "Великан, ты огромный, а мы крошечные! Покажешь, что ещё бывает большим и маленьким?",
   "Найдите вокруг пару: большая ложка и маленькая, большая и маленькая чашка|Расставьте их по росту|Спрашивайте: а кто ещё большой?", "Без всякой подготовки, хоть в очереди.",
   "Big and small", "Giant, you're huge and we're tiny! Show us what else comes big and small?",
   "Find pairs nearby: a big spoon and a small one, a big cup and a small one|Line them up by size|Ask: who else is big?", "No prep at all – even in a queue."))
r(("pasta_count", "librarian", "3-6", 10, 1, 0, 0, "h", "pasta paper markers", "", "count hands", "book",
   "Макароны по счёту", "Закладка пишет учебник для городской школы. Поможешь посчитать?",
   "Напишите на бумажных кружках цифры от 1 до 5|Пусть ребёнок положит на каждый столько макарон, сколько написано|Проверяйте вместе вслух", "Малышам – только от 1 до 3, с точками вместо цифр.",
   "Pasta counting", "Bookmark is writing a textbook for the town school. Will you help him count?",
   "Write numbers 1 to 5 on paper circles|Let the child put that many pasta pieces on each|Check together out loud", "For toddlers: just 1 to 3, with dots instead of numbers."))

# ——— lamplighter: quiet games for a tired grown-up (energy 0) ———
r(("doctor_patient", "lamplighter", "2-6", 15, 0, 0, 0, "hr", "", "", "speech imagine", "show",
   "Лечим пациента", "Фитиль совсем устал и заболел. Подлечишь его? Только пациентом будет мама или папа.",
   "Ложитесь на диван – вы пациент|Пусть ребёнок слушает, мажет, бинтует и даёт «лекарство»|Жалуйтесь на смешные болячки: пятка чихает, ухо скрипит", "Можно закрыть глаза – это называется «пациент спит».",
   "Treat the patient", "Wick is worn out and poorly. Will you nurse him? Mum or dad will play the patient.",
   "Lie on the sofa – you're the patient|Let the child listen, rub in cream, bandage and give 'medicine'|Complain of silly ills: a sneezing heel, a squeaky ear", "You may close your eyes – that's called 'the patient is asleep'."))
r(("car_mountain", "lamplighter", "1-5", 10, 0, 0, 0, "h", "", "", "body senses imagine", "road",
   "Я гора, ты машинка", "Фитилю нужно проверить горную дорогу. А гора – это ты, взрослый!",
   "Ложитесь на пол или диван|Пусть ребёнок катает по вам машинку: по спине, по ногам, через плечо|Иногда устраивайте «землетрясение»", "Машинка на спине – почти массаж. Взрослым тоже полезно.",
   "I'm a mountain", "Wick needs to test the mountain road. And the mountain is you, grown-up!",
   "Lie on the floor or sofa|Let the child drive a toy car over you: back, legs, shoulder|Now and then cause an 'earthquake'", "A car on your back is almost a massage. Good for grown-ups too."))
r(("torch_shadows", "lamplighter", "2-6", 15, 1, 0, 0, "h", "", "", "imagine speech senses", "lamp",
   "Театр теней", "Вечером Фитиль показывает спектакль. Сыграешь в нём главную роль?",
   "Выключите свет и включите фонарик|Покажите тени руками: зайчика, собаку, птицу|Пусть ребёнок показывает свои, а вы угадываете", "Фонарь можно держать лёжа, направив на стену.",
   "Shadow theatre", "Wick puts on a show in the evening. Will you play the lead?",
   "Turn off the light and switch on a torch|Make hand shadows: a rabbit, a dog, a bird|Let the child make theirs while you guess", "You can hold the torch lying down, aimed at the wall."))
r(("sleeping_bunnies", "lamplighter", "1-5", 10, 0, 0, 0, "h", "", "", "body speech", "music",
   "Спящие зайчики", "В городе пора спать, а зайчики не спят! Проверишь, кто как притворяется?",
   "Ребёнок ложится и замирает – зайчик спит|Вы тихо считаете до десяти|«Зайчики, проснитесь!» – и он скачет, пока вы снова не скажете «спать»", "Вы при этом можете лежать рядом.",
   "Sleeping bunnies", "It's bedtime in town but the bunnies won't sleep! Can you check who's pretending?",
   "The child lies still – a sleeping bunny|You quietly count to ten|'Wake up, bunnies!' – and they hop until you say 'sleep' again", "You can lie beside them the whole time."))
r(("touch_guess", "lamplighter", "2-6", 10, 1, 0, 0, "hr", "", "", "senses speech", "book",
   "Угадай на ощупь", "Ночью в городе темно, и Фитиль всё узнаёт на ощупь. Сможешь так же?",
   "Положите в мешок или наволочку 4–5 знакомых вещей|Ребёнок трогает, не глядя, и угадывает|Потом пусть он прячет для вас", "Ложка, мячик, носок, кубик – что угодно из-под руки.",
   "Guess by touch", "It's dark in town at night and Wick knows everything by touch. Can you?",
   "Put 4–5 familiar things in a bag or pillowcase|The child feels without looking and guesses|Then they hide things for you", "A spoon, a ball, a sock, a block – whatever's to hand."))
r(("back_drawing", "lamplighter", "3-6", 10, 0, 0, 0, "hr", "", "", "senses speech", "letter",
   "Рисунок на спине", "Фитиль пишет записки прямо на спинах жителей. Угадаешь, что он нарисовал?",
   "Ложитесь на живот – ребёнок рисует пальцем у вас на спине|Угадывайте: солнце? домик?|Поменяйтесь", "Можно лежать с закрытыми глазами – так даже честнее.",
   "Drawing on backs", "Wick writes notes right on people's backs. Can you guess what he drew?",
   "Lie on your tummy – the child draws on your back with a finger|Guess: a sun? a house?|Swap", "Eyes closed is fine – fairer, even."))
r(("whisper_orders", "lamplighter", "2-6", 10, 0, 0, 0, "hr", "", "", "speech body", "show",
   "Тихие поручения", "Тсс, жители спят! Фитиль передаёт поручения только шёпотом.",
   "Шепчите ребёнку поручение: принеси что-то синее, обними кота, прыгни три раза|Он выполняет и шепчет вам своё|Вы выполняете его лёжа – как сможете", "Кто заговорил громко – тот проиграл и смеётся.",
   "Whispered errands", "Shh, the town's asleep! Wick only gives errands in a whisper.",
   "Whisper an errand: bring something blue, hug the cat, jump three times|They do it and whisper you one|You do theirs lying down, as best you can", "Whoever talks out loud loses – and laughs."))
r(("blanket_tent", "lamplighter", "2-6", 20, 3, 0, 0, "h", "", "", "imagine speech", "lamp",
   "Ночной шалаш", "Фитиль ночует в походном шалаше. Построите такой же под столом?",
   "Накиньте плед на стол или стулья|Залезайте внутрь с фонариком и подушками|Рассказывайте шёпотом истории или просто лежите", "Шалаш – лучшее место, чтобы взрослому полежать.",
   "Night den", "Wick sleeps in a camping den. Will you build one under the table?",
   "Throw a blanket over a table or chairs|Crawl in with a torch and pillows|Whisper stories or just lie there", "A den is the best place for a grown-up to lie down."))
r(("massage_story", "lamplighter", "1-6", 10, 0, 0, 0, "h", "", "", "senses speech", "show",
   "Массаж-сказка", "Фитилю нужна сказка, а рассказывать её будут пальцы!",
   "Ребёнок ложится на живот|Рассказывайте: шёл дождик (стучите пальцами), прошёл слон (ладонями), проползла змейка|Потом пусть он «рассказывает» на вашей спине", "Самая расслабляющая игра для обоих.",
   "Massage story", "Wick needs a story – and fingers will tell it!",
   "The child lies on their tummy|Tell it: rain fell (tap fingers), an elephant walked by (palms), a snake slid past|Then they 'tell' it on your back", "The most relaxing game for both of you."))
r(("sound_guess", "lamplighter", "2-6", 10, 0, 0, 0, "hro", "", "", "senses speech", "music",
   "Что за звук?", "Ночью Фитиль слышит каждый шорох. А ты услышишь?",
   "Лягте и закройте глаза вместе|Слушайте минуту тишины|Называйте по очереди всё, что услышали: машина, часы, птица", "На улице и в машине тоже работает.",
   "What's that sound?", "At night Wick hears every rustle. Can you?",
   "Lie down and close your eyes together|Listen to a minute of quiet|Take turns naming everything you heard: a car, a clock, a bird", "Works outside and in the car too."))
r(("toy_hide", "lamplighter", "2-5", 10, 0, 0, 0, "h", "", "", "count speech body", "toy",
   "Горячо-холодно", "Фитиль спрятал фонарь и не помнит где! Найдёшь по подсказкам?",
   "Спрячьте игрушку, не вставая с дивана|Подсказывайте: холодно, теплее, горячо!|Потом прячет ребёнок, а вы ищете глазами", "Можно прятать даже на себе – под подушкой, в рукаве.",
   "Hot and cold", "Wick hid his lantern and forgot where! Can you find it with clues?",
   "Hide a toy without leaving the sofa|Give clues: cold, warmer, hot!|Then the child hides and you search with your eyes", "You can even hide it on yourself – under a cushion, up a sleeve."))
r(("audio_tale", "lamplighter", "2-6", 20, 1, 0, 0, "hr", "", "", "speech imagine", "book",
   "Сказка в темноте", "В городе погасили фонари, а спать ещё рано. Послушаешь сказку?",
   "Включите аудиосказку или расскажите свою|Лягте рядом, можно под пледом|После – спросите, кто там был самый смешной", "Своя сказка про жителей города – самый лучший вариант.",
   "Tale in the dark", "The streetlights are off in town but it's too early for bed. Will you listen to a story?",
   "Play an audio story or tell your own|Lie together, under a blanket if you like|Afterwards ask who was funniest", "Your own tale about the townsfolk is the best of all."))
