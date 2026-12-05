# Painter, postman, tailor. Format: see tools/build_requests.py
E = []
r = E.append

# ——— painter: drawing & painting ———
r(("buns_window", "painter", "2-5", 15, 2, 0, 1, "hr", "paper crayons", "pencils markers", "hands color imagine", "sign",
   "Рисуем булки", "У Плюшки в пекарне совсем пустая витрина. Нарисуешь булки и пироги, чтобы все видели, что там пекут?",
   "Положите лист и мелки|Нарисуйте сами одну круглую булку для примера|Предложите нарисовать ещё: длинный батон, бублик с дыркой, пирог|Спросите, какая булка самая вкусная", "Малышам хватит каракуль – назовите их булками вслух, это и есть игра.",
   "Drawing buns", "Bun the baker's shop window is completely bare. Could you draw some buns and pies so everyone knows what she bakes?",
   "Put out paper and crayons|Draw one round bun yourself as an example|Suggest more: a long loaf, a ring, a pie|Ask which bun is the tastiest", "For little ones scribbles are fine – call them buns out loud, that's the game."))
r(("rain_dots", "painter", "1-4", 10, 2, 1, 0, "h", "paper finger_paint", "", "hands senses color", "mural",
   "Пальчиковый дождик", "У нас в городе засуха, цветы совсем поникли. Нарисуешь пальчиками дождик?",
   "Капните на тарелку синюю краску|Покажите, как ставить точки пальцем сверху вниз|Нарисуйте внизу цветок – пусть дождь его поливает", "Подложите клеёнку и сразу держите влажную салфетку под рукой.",
   "Finger rain", "We have a drought in town and the flowers are drooping. Could you paint some rain with your fingers?",
   "Put a blob of blue paint on a plate|Show how to dab dots with a finger, top to bottom|Draw a flower at the bottom for the rain to water", "Lay down an oilcloth and keep a wet wipe at hand."))
r(("sun_portrait", "painter", "2-6", 15, 3, 1, 1, "h", "paper gouache brushes", "", "hands color", "mural",
   "Солнце для города", "Под кроватью темновато. Нарисуешь нам большое солнце, мы повесим его над площадью?",
   "Налейте немного жёлтой и оранжевой гуаши|Нарисуйте вместе большой круг|Пусть ребёнок дорисует лучи – короткие, длинные, волнистые", "Старшим предложите нарисовать солнцу настроение: весёлое, сонное, удивлённое.",
   "A sun for town", "It's rather dark under the bed. Could you paint us a big sun to hang over the square?",
   "Pour a little yellow and orange paint|Paint a big circle together|Let the child add rays – short, long, wavy", "Older ones can give the sun a mood: happy, sleepy, surprised."))
r(("sponge_flowers", "painter", "1-5", 15, 5, 1, 1, "h", "paper gouache sponge", "", "hands color senses", "garden",
   "Цветы губкой", "Садовник Росток уехал, а клумбы пустые. Напечатаешь цветы губкой?",
   "Разрежьте губку на кусочки|Налейте краску на тарелки, по одному цвету|Покажите, как прижать губку к листу и поднять|Дорисуйте стебли фломастером", "Если губок нет, подойдут пробки, половинка яблока или вилка.",
   "Sponge flowers", "Sprout the gardener is away and the flower beds are empty. Could you print some flowers with a sponge?",
   "Cut a sponge into pieces|Pour paint on plates, one colour each|Show how to press the sponge and lift it|Add stems with a felt-tip", "No sponge? Corks, half an apple or a fork work too."))
r(("night_sky", "painter", "3-6", 20, 3, 1, 1, "h", "paper crayons watercolor brushes", "", "hands color imagine", "lamp",
   "Ночное небо", "Фонарщик Фитиль хочет повесить картину ночного неба в своей башне. Поможешь?",
   "Нарисуйте восковыми мелками звёзды и луну – жёлтым и белым, сильно нажимая|Закрасьте весь лист тёмно-синей акварелью|Смотрите, как звёзды проступают сквозь краску", "Белый мелок на белом листе не видно – вот и чудо, когда появится.",
   "Night sky", "Wick the lamplighter wants a picture of the night sky for his tower. Will you help?",
   "Draw stars and a moon with yellow and white crayons, pressing hard|Paint the whole sheet dark blue|Watch the stars shine through", "White crayon on white paper is invisible – that's the magic when it appears."))
r(("rainbow_bridge", "painter", "2-5", 15, 2, 0, 1, "hr", "paper markers", "pencils crayons", "color count", "bridge",
   "Радужный мост", "Ручей разлился, и нам не перейти на ту сторону. Нарисуешь радугу – по ней и пойдём?",
   "Нарисуйте первую дугу сами|Пусть ребёнок выбирает следующий цвет и ведёт дугу рядом|Считайте полоски вслух", "Порядок цветов не важен – у нас в городе радуга какая хочет.",
   "Rainbow bridge", "The stream has flooded and we can't get across. Draw a rainbow and we'll walk over it!",
   "Draw the first arch yourself|Let the child pick the next colour and draw beside it|Count the stripes out loud", "Colour order doesn't matter – our town's rainbow does as it likes."))
r(("handprint_tree", "painter", "1-4", 15, 3, 2, 1, "h", "paper gouache", "brushes", "senses color hands", "garden",
   "Дерево из ладошек", "Нам нужно дерево для тени на площади. Самое быстрое – вырастить его из твоих ладошек!",
   "Нарисуйте коричневый ствол|Намажьте ладошку зелёной краской кисточкой|Пусть ребёнок прижмёт ладонь над стволом – раз, другой, третий", "Сразу ведите мыть руки, пока краска не разошлась по квартире.",
   "Handprint tree", "We need a shady tree on the square. The fastest way is to grow it from your handprints!",
   "Draw a brown trunk|Brush green paint onto a palm|Let the child press it above the trunk, again and again", "Head straight to the sink before the paint travels round the house."))
r(("portrait_folk", "painter", "3-6", 15, 1, 0, 1, "hr", "paper pencils", "markers", "imagine speech hands", "portrait",
   "Портрет соседа", "Охра хочет устроить выставку портретов. Нарисуешь кого-нибудь из нашего города?",
   "Выберите вместе, кого рисовать: маму, папу, кота или жителя города|Нарисуйте круг – голова, дальше пусть ребёнок решает|Подпишите имя героя", "Спросите, что герой любит, и дорисуйте это рядом.",
   "A portrait", "Ochre wants to put on a portrait show. Could you draw someone from our town?",
   "Choose together who to draw: mum, dad, the cat or a townsperson|Draw a circle for the head, let the child go on|Write the name underneath", "Ask what they like and draw it beside them."))
r(("blot_monster", "painter", "3-6", 15, 2, 1, 1, "h", "paper gouache", "markers", "imagine color", "portrait",
   "Кляксы-чудики", "В город прилетели странные гости – кляксы! Помоги разглядеть, кто они такие.",
   "Капните краску на половину листа|Сложите лист пополам и прогладьте ладонью|Разверните, посмотрите, на кого похоже|Дорисуйте глаза и ножки фломастером", "Придумайте каждому чудику имя.",
   "Blot creatures", "Strange guests flew into town – blots! Help us see who they are.",
   "Drop paint on half a sheet|Fold it in half and press flat|Open and see what it looks like|Add eyes and legs with a felt-tip", "Give each creature a name."))
r(("chalk_town", "painter", "2-6", 20, 0, 1, 2, "o", "chalk", "", "hands imagine body", "road",
   "Город на асфальте", "Хотим посмотреть, какой город построил бы великан. Нарисуешь мелом на улице?",
   "Нарисуйте дорогу и пару домиков|Пусть ребёнок дорисует свои: магазин, речку, мост|Пройдитесь по дорогам ногами, как машинки", "Возьмите мелкую игрушечную машинку – по меловой дороге её интересно катать.",
   "Chalk town", "We'd love to see what town a giant would build. Draw one in chalk outside?",
   "Draw a road and a couple of houses|Let the child add their own: a shop, a river, a bridge|Walk the roads like cars", "Bring a toy car – it's fun to drive it along chalk roads."))
r(("car_doodle", "painter", "2-6", 10, 0, 0, 0, "r", "paper pencils", "", "hands imagine", "sign",
   "Дорисуй каракулю", "Почтальон уронил письмо, и все буквы перепутались в каракули. Превратишь их во что-нибудь?",
   "Нарисуйте случайную закорючку|Попросите ребёнка превратить её в зверя, дом или машину|Поменяйтесь: теперь закорючку рисует он", "Отлично работает в очереди и в кафе – нужен только листок.",
   "Finish the squiggle", "The postman dropped a letter and the letters turned to squiggles. Can you turn them into something?",
   "Draw a random squiggle|Ask the child to turn it into an animal, a house or a car|Swap: now the child draws the squiggle", "Great in a queue or a café – you only need a scrap of paper."))

# ——— postman: colouring, stickers, letters ———
r(("color_post", "postman", "2-6", 15, 1, 0, 0, "hr", "coloring pencils", "crayons", "hands color", "letter",
   "Раскраска для почты", "Мне нужны открытки, а все чёрно-белые! Раскрасишь одну?",
   "Дайте раскраску и карандаши|Сядьте рядом и раскрасьте свою картинку|Хвалите выбор цветов, а не аккуратность", "Если устали, можно лежать рядом и только подсказывать цвета.",
   "Colour a postcard", "I need postcards, but they're all black and white! Could you colour one?",
   "Hand over a colouring page and pencils|Sit next to them and colour your own|Praise the colours, not the neatness", "If you're tired, lie nearby and just suggest colours."))
r(("sticker_street", "postman", "1-4", 10, 1, 0, 0, "hr", "stickers paper", "", "hands speech", "map",
   "Улица из наклеек", "Я развожу письма, а адресов не знаю. Наклеишь, кто где живёт?",
   "Нарисуйте длинную дорогу через лист|Дайте наклейки и попросите разложить их вдоль дороги|Спрашивайте: кто тут живёт? а куда он идёт?", "Для самых маленьких отклейте у наклеек уголок – так им легче.",
   "Sticker street", "I deliver letters but don't know the addresses. Could you stick down who lives where?",
   "Draw a long road across the sheet|Hand over stickers and ask to place them along the road|Ask: who lives here? where are they going?", "For the littlest, peel back a corner of each sticker first."))
r(("letter_granny", "postman", "2-6", 15, 1, 0, 1, "h", "paper markers", "stickers", "speech hands", "letter",
   "Письмо бабушке", "У меня в сумке пусто, а так хочется отнести кому-нибудь настоящее письмо!",
   "Спросите, кому написать: бабушке, другу, коту|Пусть ребёнок нарисует письмо, а вы запишите его слова|Сложите и отправьте – по почте или фото в мессенджер", "Запишите слова дословно, со всеми смешными оборотами. Это потом самое ценное.",
   "A letter to granny", "My bag is empty and I'd love to deliver a real letter to someone!",
   "Ask who to write to: granny, a friend, the cat|Let the child draw it while you write down their words|Fold it and send – by post or a photo in a chat", "Write their words exactly, funny bits included. That's what you'll treasure later."))
r(("dot_stickers", "postman", "1-3", 10, 2, 0, 0, "hr", "stickers paper", "markers", "hands count color", "letter",
   "Наклейки по кружочкам", "Я рассыпал марки! Поможешь положить каждую на свой кружок?",
   "Нарисуйте фломастером кружки размером с наклейку|Дайте круглые наклейки|Пусть ребёнок закрывает кружки, а вы считаете вслух", "Нарисуйте кружки цветами наклеек – получится игра на цвета.",
   "Dot stickers", "I spilled my stamps! Will you put each one on its circle?",
   "Draw circles the size of the stickers|Hand over round stickers|Let the child cover the circles while you count", "Draw the circles in the sticker colours for a colour game."))
r(("trace_roads", "postman", "3-6", 10, 3, 0, 0, "hr", "paper markers", "", "hands", "road",
   "Дорожки почтальона", "Мне нужно развезти письма по домам, но я всё время сбиваюсь с дороги. Проведёшь меня?",
   "Нарисуйте слева почтальона, справа домики|Соедините их пунктиром: прямым, волнистым, зигзагом|Пусть ребёнок обведёт дорожки карандашом", "Положите лист в прозрачный файл – маркером можно рисовать снова и снова.",
   "Postman paths", "I have letters to deliver but I keep losing my way. Will you guide me?",
   "Draw the postman on the left and houses on the right|Join them with dotted lines: straight, wavy, zigzag|Let the child trace the paths", "Put the sheet in a clear sleeve to draw again and again."))
r(("mail_box", "postman", "2-5", 15, 5, 0, 1, "h", "box scissors", "paper markers", "hands imagine speech", "toy",
   "Почтовый ящик", "Для почты нужен ящик! Сделаешь, а потом поиграем в почту?",
   "Вырежьте в коробке прорезь|Пусть ребёнок разрисует ящик|Нарисуйте маленькие «письма» и бросайте их в щель по очереди", "Опускать открытки в щель – отличная тренировка для рук у малышей.",
   "A post box", "The post needs a box! Will you make one, and then we'll play post?",
   "Cut a slot in a box|Let the child decorate it|Draw little 'letters' and post them in turn", "Posting cards through a slot is great hand practice for toddlers."))
r(("color_by_shape", "postman", "4-6", 15, 5, 0, 0, "hr", "paper pencils", "", "color count", "map",
   "Раскраска по значкам", "Карта города совсем выцвела. Раскрасишь её по значкам?",
   "Нарисуйте простую картинку, поделите на части|В каждой части поставьте значок: кружок, звёздочку, черту|Внизу напишите: кружок – синий, звезда – жёлтая", "Начните с двух-трёх значков, потом можно больше.",
   "Colour by symbol", "The town map has faded. Could you colour it in by the symbols?",
   "Draw a simple picture divided into parts|Mark each part: a circle, a star, a line|Write a key below: circle – blue, star – yellow", "Start with two or three symbols, add more later."))
r(("stamps_marks", "postman", "2-5", 10, 1, 0, 0, "r", "stickers", "paper", "speech imagine", "letter",
   "Наклейки на маме", "Мне нужно спрятать марки, где их никто не найдёт. Может, на тебе или на маме?",
   "Дайте наклейки|Пусть ребёнок наклеивает их на вас и называет места: нос, локоть, коленка|Потом ищите их по очереди с закрытыми глазами", "Можно сидеть или лежать – играть будет ребёнок.",
   "Stickers on mum", "I need to hide some stamps where no one will find them. On you, or on mum, perhaps?",
   "Hand over stickers|Let the child stick them on you, naming the places: nose, elbow, knee|Then take turns finding them with eyes shut", "You can sit or lie down – the child does the playing."))
r(("birthday_card", "postman", "3-6", 20, 3, 1, 1, "h", "cardboard markers glue_stick", "color_paper stickers", "hands imagine", "letter",
   "Открытка другу", "У Комка завтра день рождения, а открытки нет! Сделаешь?",
   "Сложите картон пополам|Пусть ребёнок украсит обложку: рисунок, наклейки, бумажки|Внутри запишите его пожелание", "Такую открытку можно подарить и по-настоящему – бабушке или другу.",
   "A card for a friend", "It's Lump's birthday tomorrow and there's no card! Will you make one?",
   "Fold a piece of card in half|Let the child decorate the front: a drawing, stickers, scraps|Write their wish inside", "You can give it for real – to granny or a friend."))
r(("find_draw", "postman", "3-6", 10, 0, 0, 0, "r", "paper pencils", "", "speech count", "letter",
   "Что я вижу", "Опиши мне, что ты видишь вокруг, а я отправлю это письмом в город!",
   "Попросите назвать три вещи одного цвета вокруг|Нарисуйте их вместе на листе|Потом ищите что-то круглое, мягкое, высокое", "Без бумаги тоже работает – просто вслух.",
   "What I see", "Tell me what you see around you and I'll post it to town!",
   "Ask for three things of one colour nearby|Draw them together on the sheet|Then hunt for something round, soft, tall", "Works without paper too – just out loud."))

# ——— tailor: gluing, collage, threading ———
r(("torn_paper_quilt", "tailor", "2-5", 15, 2, 0, 1, "h", "color_paper glue_stick paper", "", "hands color senses", "mural",
   "Лоскутное одеяло", "Зимой у нас холодно. Сделаешь лоскутное одеяло из бумаги?",
   "Покажите, как рвать бумагу на кусочки|Намажьте лист клеем|Пусть ребёнок прижимает кусочки ладошкой, где хочет", "Рвать бумагу – отличная работа для пальцев. Ножницы не нужны.",
   "Paper quilt", "It's cold in town in winter. Could you make a patchwork quilt out of paper?",
   "Show how to tear paper into bits|Spread glue on a sheet|Let the child press the bits down anywhere", "Tearing paper is great finger work. No scissors needed."))
r(("pasta_necklace", "tailor", "3-6", 20, 2, 0, 0, "h", "pasta yarn", "food_color", "hands count color", "toy",
   "Бусы из макарон", "Плюшка из пекарни идёт на праздник и мечтает о бусах. Нанижешь?",
   "Обмотайте кончик нитки скотчем – будет иголка|Завяжите узел на другом конце|Нанизывайте макароны-трубочки, считайте вслух", "Макароны можно заранее покрасить пищевым красителем в пакете.",
   "Pasta necklace", "Bun the baker is off to a party and dreams of a necklace. Will you thread one?",
   "Wrap the end of the yarn in tape – that's the needle|Knot the other end|Thread tube pasta, counting out loud", "Colour the pasta in a bag with food colouring beforehand."))
r(("cotton_sheep", "tailor", "2-5", 15, 3, 0, 1, "h", "cotton pva paper", "markers", "senses hands", "statue",
   "Пушистая овечка", "Нам бы овечку на луг, но живая не помещается под кровать. Сделаешь пушистую?",
   "Нарисуйте овал – туловище, и голову|Намажьте туловище клеем|Пусть ребёнок облепит его ватными шариками|Дорисуйте ножки", "Вату можно отрывать от диска маленькими кусочками – это тоже работа.",
   "Fluffy sheep", "We'd love a sheep for the meadow, but a real one won't fit under the bed. Could you make a fluffy one?",
   "Draw an oval body and a head|Spread glue on the body|Let the child cover it with cotton balls|Add legs", "Pulling bits off a cotton pad is good work too."))
r(("tape_rip", "tailor", "1-3", 10, 3, 0, 0, "hr", "tape", "", "hands senses", "toy",
   "Отклей полоски", "Ко мне в мастерскую принесли ткань, всю в полосках! Поможешь их отклеить?",
   "Наклейте на стол или поднос полоски малярного скотча|Подогните у каждой кончик|Пусть малыш отклеивает и складывает в кучку", "Наклейте полоски на игрушки – их можно «освобождать».",
   "Peel the strips", "Someone brought cloth to my shop covered in strips! Help me peel them off?",
   "Stick strips of masking tape on a table or tray|Fold back the end of each|Let the toddler peel them into a pile", "Tape toys down so they can be 'rescued'."))
r(("button_flower", "tailor", "3-6", 15, 2, 0, 1, "h", "buttons pva cardboard", "markers", "hands color count", "garden",
   "Цветы из пуговиц", "У меня целая коробка пуговиц, а клумба пустая. Посадишь пуговичные цветы?",
   "Нарисуйте стебли на картоне|Капните клей там, где будут цветы|Пусть ребёнок выкладывает пуговицы: в середину одна, вокруг лепестки", "Мелкие пуговицы – только под присмотром и для тех, кто уже не тянет всё в рот.",
   "Button flowers", "I have a whole box of buttons and an empty flower bed. Will you plant button flowers?",
   "Draw stems on cardboard|Dot glue where the flowers go|Let the child place buttons: one in the middle, petals round it", "Small buttons only with supervision, for children who no longer mouth things."))
r(("paper_plate_fish", "tailor", "3-6", 20, 5, 1, 1, "h", "plates scissors glue_stick color_paper", "markers", "hands color", "boat",
   "Рыбка из тарелки", "Лодочник Якорь грустит: в пруду ни одной рыбки. Сделаешь?",
   "Вырежьте из тарелки треугольник – это рот, а сам кусок приклейте сзади хвостом|Нарежьте цветную бумагу на кружочки-чешую|Пусть ребёнок наклеит чешую и нарисует глаз", "Старшие могут сами вырезать кружочки ножницами.",
   "Paper-plate fish", "Anchor the boatman is sad: there's not a single fish in the pond. Will you make one?",
   "Cut a triangle from a plate for the mouth and glue that piece on the back as a tail|Cut coloured paper into scales|Let the child glue on the scales and draw an eye", "Older ones can cut the scales themselves."))
r(("lacing_card", "tailor", "3-6", 15, 5, 0, 0, "hr", "cardboard yarn", "tape", "hands", "toy",
   "Шнуровка", "Я учу подмастерьев шить. Покажешь им, как это делается?",
   "Нарисуйте на картоне простую фигуру и проткните по контуру дырочки|Обмотайте кончик нитки скотчем|Пусть ребёнок продевает нитку в дырочки как угодно", "Не поправляйте путаницу – шить «неправильно» тоже полезно.",
   "Lacing card", "I'm teaching my apprentices to sew. Will you show them how?",
   "Draw a simple shape on cardboard and punch holes round it|Wrap the yarn end in tape|Let the child lace it any way they like", "Don't fix the tangles – 'wrong' sewing is useful too."))
r(("collage_animal", "tailor", "4-6", 20, 3, 0, 1, "h", "color_paper scissors glue_stick paper", "", "hands imagine color", "portrait",
   "Зверь из кусочков", "В город приехал зверинец, но звери разбежались! Склеишь хотя бы одного?",
   "Нарежьте вместе цветную бумагу на полоски и треугольники|Пусть ребёнок соберёт из них зверя на листе|Приклейте и дорисуйте глаза", "Придумайте зверю имя и что он ест.",
   "Cut-paper animal", "A menagerie came to town but the animals ran off! Could you glue together at least one?",
   "Cut coloured paper into strips and triangles together|Let the child build an animal on the sheet|Glue it down and add eyes", "Give the animal a name and decide what it eats."))
r(("pompom_snow", "tailor", "1-3", 10, 1, 0, 0, "h", "pompoms", "", "hands senses count color", "toy",
   "Помпоны по стаканчикам", "У меня рассыпались клубочки разных цветов! Разложишь по корзинкам?",
   "Поставьте 2–3 стаканчика или миски|Высыпьте помпоны|Попросите разложить по цветам, можно руками или ложкой", "Помпоны маленькие – играйте, только когда вы рядом.",
   "Pompom sorting", "My little balls of wool got all mixed up! Will you sort them into baskets?",
   "Set out 2–3 cups or bowls|Tip out the pompoms|Ask to sort by colour, by hand or with a spoon", "Pompoms are small – play only with you right there."))
r(("foil_crown", "tailor", "3-6", 15, 3, 0, 1, "h", "cardboard foil tape", "stickers", "hands imagine", "show",
   "Корона для мэра", "Мэр Пуговкин потерял корону перед праздником! Сделаешь новую?",
   "Вырежьте из картона полосу с зубцами по размеру головы|Пусть ребёнок обернёт её фольгой и украсит|Скрепите скотчем и устройте коронацию", "Корону потом можно носить самому – великану тоже положено.",
   "A crown for the mayor", "Mayor Button lost his crown right before the festival! Will you make a new one?",
   "Cut a zigzag strip of cardboard to fit a head|Let the child wrap it in foil and decorate|Tape it closed and hold a coronation", "The giant can wear it afterwards too."))
