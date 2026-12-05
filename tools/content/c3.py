# Baker, gardener, musician, firefighter, doctor, inventor, sailor.
E = []
r = E.append

# ——— baker: kitchen & salt dough ———
r(("salt_cookies", "baker", "2-6", 25, 10, 1, 1, "h", "flour_salt", "gouache brushes", "hands senses", "toy",
   "Печенье из солёного теста", "Плюшке заказали сто печенюшек, а руки у неё всего две. Поможешь?",
   "Смешайте стакан муки, полстакана соли и воду до мягкого теста|Раскатайте и вырезайте формочками или стаканом|Высушите в духовке на 100° около часа|На следующий день можно раскрасить", "Есть это печенье нельзя – скажите сразу, оно «для витрины».",
   "Salt-dough cookies", "Bun got an order for a hundred cookies and she's only got two hands. Will you help?",
   "Mix a cup of flour, half a cup of salt and water into soft dough|Roll and cut with cutters or a cup|Dry in a 100°C oven for about an hour|Paint them the next day", "Not for eating – tell them right away, they're 'for the shop window'."))
r(("wash_veg", "baker", "1-4", 10, 2, 1, 1, "h", "basin", "", "senses hands speech", "cake",
   "Моем овощи", "У Плюшки сегодня суп, а овощи все в земле. Помоешь?",
   "Налейте в тазик немного воды|Дайте картошку, морковку и щётку|Мойте вместе и называйте овощи", "Потом эти же овощи пойдут в настоящий суп – ребёнок будет гордиться.",
   "Washing veg", "Bun's making soup today and the veg is all muddy. Will you wash it?",
   "Put a little water in a basin|Hand over potatoes, carrots and a brush|Wash together naming each vegetable", "Then use them in real soup – they'll be so proud."))
r(("sandwich_faces", "baker", "2-6", 15, 5, 1, 1, "h", "", "", "imagine hands color", "cake",
   "Весёлые бутерброды", "В пекарне праздник, а угощение скучное. Сделаешь бутерброды с рожицами?",
   "Нарежьте хлеб, огурец, сыр, помидоры черри|Намажьте хлеб маслом или творожным сыром|Пусть ребёнок выкладывает рожицу: глаза, нос, улыбку", "Это заодно и перекус – двойная польза.",
   "Funny-face sandwiches", "There's a party at the bakery and the food is boring. Will you make sandwiches with faces?",
   "Slice bread, cucumber, cheese, cherry tomatoes|Spread the bread with butter or cream cheese|Let the child lay out a face: eyes, nose, smile", "It's a snack too – two jobs at once."))
r(("pour_cups", "baker", "1-4", 10, 2, 2, 1, "h", "grain basin", "", "hands senses count", "cake",
   "Пересыпаем крупу", "Плюшке привезли мешок крупы, а банки пустые. Пересыплешь?",
   "Насыпьте крупу в тазик|Дайте ложки, стаканчики, воронку|Пусть ребёнок пересыпает из одного в другое", "Подстелите простыню – потом всё соберёте в один угол.",
   "Pouring grain", "Bun got a sack of grain and her jars are empty. Will you fill them?",
   "Pour grain into a basin|Hand over spoons, cups, a funnel|Let the child pour from one to another", "Lay a sheet underneath – easy to gather it all up after."))
r(("pretend_cafe", "baker", "2-6", 20, 2, 0, 0, "h", "", "playdough", "speech imagine count", "show",
   "Кафе «У великана»", "Плюшка хочет открыть кафе, но не знает, как. Поиграешь с ней?",
   "Ребёнок – официант, вы – посетитель (можно с дивана)|Делайте заказы: чай, пирог, мороженое|Пусть он «готовит» из игрушек и приносит, а вы расплачиваетесь пуговицами", "Сложные заказы для старших: «два пирога и один без сахара».",
   "Giant's café", "Bun wants to open a café but doesn't know how. Will you play with her?",
   "The child is the waiter, you're the customer (from the sofa is fine)|Order: tea, pie, ice cream|They 'cook' with toys and serve, you pay in buttons", "Tricky orders for older ones: 'two pies, one without sugar'."))
r(("color_rice", "baker", "2-5", 15, 5, 1, 1, "h", "grain food_color", "", "color senses hands", "garden",
   "Цветной рис", "Плюшке нужен разноцветный рис для торта. Покрасишь?",
   "Насыпьте рис в пакеты с застёжкой|Капните по паре капель красителя и чуть уксуса|Пусть ребёнок трясёт и мнёт пакет|Высушите на подносе", "Потом из цветного риса выйдет отличная сенсорная коробка.",
   "Coloured rice", "Bun needs rainbow rice for a cake. Will you dye some?",
   "Put rice in zip bags|Add a couple of drops of colouring and a splash of vinegar|Let the child shake and squish the bag|Dry on a tray", "It makes a great sensory bin afterwards."))
r(("bake_real", "baker", "3-6", 30, 10, 2, 2, "h", "", "", "hands count senses", "cake",
   "Печём по-настоящему", "Плюшка выпустила свой первый рецепт и ищет помощника. Испечём вместе?",
   "Возьмите простое тесто: блины, сырники или кексы|Дайте ребёнку отмерять, сыпать и мешать|Покажите, как разбивать яйцо|Плиту и духовку оставьте себе", "Пусть всё будет немного криво – так вкуснее.",
   "Real baking", "Bun has published her first recipe and needs a helper. Shall we bake together?",
   "Pick something simple: pancakes or muffins|Let the child measure, pour and stir|Show how to crack an egg|Keep the hob and oven for yourself", "A bit wonky tastes better."))

# ——— gardener: nature & sensory ———
r(("bean_sprout", "gardener", "2-6", 10, 5, 1, 1, "h", "cotton", "", "senses speech", "garden",
   "Растим фасоль", "Ростку нужна волшебная фасоль, чтобы город позеленел. Посадишь?",
   "Положите в банку или стакан влажную вату|Пусть ребёнок положит сверху 2–3 фасолины|Поставьте на окно и поливайте каждый день", "Через пару дней появится росток – вот повод заглядывать каждое утро.",
   "Growing a bean", "Sprout needs a magic bean to make the town green. Will you plant one?",
   "Put damp cotton wool in a jar or glass|Let the child lay 2–3 beans on top|Put it on the windowsill and water daily", "A sprout appears in days – a reason to check every morning."))
r(("sensory_bin", "gardener", "1-4", 15, 3, 1, 0, "h", "grain basin", "", "senses hands", "garden",
   "Клад в крупе", "Росток закопал семечки и забыл где. Поищешь в грядке из крупы?",
   "Насыпьте крупу в тазик|Спрячьте в ней мелкие игрушки|Пусть ребёнок копает руками или ложкой и достаёт клад", "Можно сидеть рядом, ничего не делая, – это нормально.",
   "Treasure in grain", "Sprout buried seeds and forgot where. Will you dig in the grain bed?",
   "Pour grain into a basin|Hide small toys in it|Let the child dig with hands or a spoon for the treasure", "You can sit by doing nothing – that's fine."))
r(("leaf_hunt", "gardener", "1-6", 20, 0, 0, 1, "o", "", "", "senses speech count body", "garden",
   "Охота за листьями", "Ростку нужна коллекция листьев для гербария. Соберёшь на прогулке?",
   "Возьмите пакет на прогулку|Ищите листья разной формы и цвета|Дома разложите их от маленького к большому", "Зимой – шишки, веточки и камешки.",
   "Leaf hunt", "Sprout wants a leaf collection for his album. Will you gather some on a walk?",
   "Take a bag on the walk|Look for leaves of different shapes and colours|At home line them up smallest to biggest", "In winter: cones, twigs and pebbles."))
r(("ice_rescue", "gardener", "2-6", 20, 5, 2, 1, "h", "basin", "food_color", "senses hands", "statue",
   "Спасаем из льда", "Ночью ударил мороз, и игрушки примёрзли! Растопишь лёд?",
   "Накануне заморозьте мелкие игрушки в контейнере с водой|Положите лёд в тазик|Дайте тёплую воду, ложку, пипетку – пусть спасает", "Капля красителя в тёплой воде делает таяние красивым.",
   "Ice rescue", "There was a frost last night and the toys froze! Will you melt the ice?",
   "The night before, freeze small toys in a tub of water|Put the ice in a basin|Hand over warm water, a spoon, a dropper – let them rescue", "A drop of colouring in the warm water makes melting pretty."))
r(("nature_bracelet", "gardener", "2-6", 15, 2, 0, 1, "o", "tape", "", "senses hands color", "garden",
   "Браслет с прогулки", "Росток мечтает о браслете из всего, что растёт в городе. Соберёшь?",
   "Наденьте на запястье ребёнка скотч липкой стороной наружу|На прогулке прилепляйте листики, травинки, лепестки|Дома посмотрите, что собралось", "Не рвите цветы с клумб – только то, что упало.",
   "Walk bracelet", "Sprout dreams of a bracelet made of everything that grows in town. Will you gather one?",
   "Wrap tape round the child's wrist sticky side out|Stick on leaves, grass, petals as you walk|Look at it together at home", "Only pick up fallen things, not flowers from beds."))
r(("water_plants", "gardener", "1-4", 10, 1, 1, 1, "h", "", "", "senses speech", "garden",
   "Поливаем цветы", "Росток уехал в отпуск и оставил цветы на тебя. Польёшь?",
   "Налейте немного воды в маленькую лейку или кружку|Обойдите вместе все цветы в доме|Здоровайтесь с каждым и проверяйте землю пальцем", "Много воды не давайте – цветы не любят болото.",
   "Watering plants", "Sprout's on holiday and left you in charge of the plants. Will you water them?",
   "Put a little water in a small can or mug|Visit every plant in the house together|Greet each one and check the soil with a finger", "Don't give much water – plants hate a swamp."))
r(("mud_kitchen", "gardener", "2-6", 25, 2, 2, 2, "o", "", "", "senses imagine", "cake",
   "Кухня из грязи", "Ростку нужен суп из луж для его огорода. Сваришь на прогулке?",
   "Возьмите старую кастрюльку и ложки|Найдите песок, лужу, траву и камешки|Пусть ребёнок варит «суп» и угощает", "Наденьте то, что не жалко, и смиритесь с грязью.",
   "Mud kitchen", "Sprout needs puddle soup for his garden. Will you cook some outside?",
   "Bring an old pot and spoons|Find sand, a puddle, grass and pebbles|Let the child cook 'soup' and serve it", "Wear old clothes and make peace with the mud."))

# ——— musician: music & dance ———
r(("freeze_dance", "musician", "2-6", 10, 0, 0, 1, "h", "", "", "body", "music",
   "Замри!", "Трель играет, а город танцует. Но когда музыка стихает – все замирают!",
   "Включите весёлую музыку|Танцуйте, а потом нажмите паузу|Кто пошевелился – смешно наказан щекоткой", "Паузу можно ставить лёжа на диване.",
   "Freeze dance", "Trill plays and the town dances. But when the music stops – everyone freezes!",
   "Put on happy music|Dance, then hit pause|Whoever moves gets a tickle", "You can work the pause button from the sofa."))
r(("shakers", "musician", "1-5", 15, 3, 0, 1, "h", "grain tape", "rolls", "senses hands", "music",
   "Погремушки из крупы", "У Трели сломались все погремушки! Сделаешь новые для оркестра?",
   "Насыпьте в баночки или бутылочки разную крупу|Плотно закройте и замотайте скотчем|Слушайте, какая звучит громче, какая тише", "Пустые втулки с крупой, заклеенные бумагой, тоже гремят.",
   "Grain shakers", "All Trill's shakers broke! Will you make new ones for the band?",
   "Pour different grains into small jars or bottles|Close tight and tape them|Listen: which is loud, which is soft", "Cardboard rolls sealed with paper rattle too."))
r(("pot_drums", "musician", "1-4", 10, 1, 0, 1, "h", "", "", "body senses count", "music",
   "Кастрюльный оркестр", "В городе концерт, а барабанщик опаздывает. Заменишь его?",
   "Поставьте кастрюли и миски вверх дном|Дайте деревянные ложки|Играйте громко-тихо, быстро-медленно, повторяйте ритм друг за другом", "Соседей предупредите заранее.",
   "Pot drums", "There's a concert in town and the drummer's late. Will you stand in?",
   "Set pots and bowls upside down|Hand over wooden spoons|Play loud-soft, fast-slow, copy each other's rhythm", "Warn the neighbours first."))
r(("animal_walk", "musician", "1-5", 10, 0, 0, 1, "h", "", "", "body imagine", "parade",
   "Парад зверей", "Трель устраивает парад, и все должны пройти, как звери. Покажешь?",
   "Включите музыку|Называйте зверя: медведь, зайка, лиса, змея|Ребёнок ходит, как он, а вы угадываете или командуете", "Можно командовать сидя – хватит голоса.",
   "Animal parade", "Trill's putting on a parade and everyone must walk like animals. Will you show us?",
   "Put on music|Call out an animal: bear, bunny, fox, snake|The child moves like it while you guess or call", "You can call from a chair – your voice is enough."))
r(("sing_song", "musician", "1-6", 10, 0, 0, 0, "hr", "", "", "speech body", "music",
   "Песенка с движениями", "Трель сочиняет гимн города, но слов не хватает. Споёшь с ним?",
   "Пойте знакомую песенку|Добавьте к каждой строчке движение: хлопок, прыжок, кивок|На втором куплете пропускайте слова – пусть ребёнок вставляет", "В машине – без движений, только пение.",
   "Action song", "Trill is writing the town anthem but runs out of words. Will you sing with him?",
   "Sing a familiar song|Add a movement to each line: clap, jump, nod|In the second verse leave gaps for the child to fill", "In the car – no actions, just singing."))
r(("ribbon_dance", "musician", "2-6", 10, 2, 0, 1, "h", "yarn", "", "body color", "show",
   "Танец с лентами", "В городе праздник, а лент для танца нет! Сделаешь и станцуешь?",
   "Привяжите к палочке или карандашу длинную нитку или ленту|Включите музыку|Крутите ленты кругами, восьмёрками, волнами", "Нет ленты – подойдёт шарф или полоска бумаги.",
   "Ribbon dance", "It's a festival in town and there are no ribbons to dance with! Will you make some and dance?",
   "Tie long yarn or ribbon to a stick or pencil|Put on music|Swirl in circles, figure eights, waves", "No ribbon? A scarf or paper strip works."))

# ——— firefighter: moving games ———
r(("pillow_course", "firefighter", "2-6", 15, 5, 0, 2, "h", "", "", "body", "parade",
   "Полоса препятствий", "Искра тренирует новых пожарных. Пройдёшь полосу препятствий?",
   "Разложите подушки, стулья, плед-туннель|Покажите маршрут: перепрыгнуть, пролезть, пройти по линии|Засекайте время и проходите ещё раз", "Каждый раз меняйте один элемент.",
   "Obstacle course", "Spark is training new firefighters. Can you get through the course?",
   "Lay out pillows, chairs, a blanket tunnel|Show the route: jump over, crawl under, walk the line|Time it and go again", "Change one obstacle each time."))
r(("floor_lava", "firefighter", "3-6", 10, 1, 0, 2, "h", "", "", "body imagine", "show",
   "Пол – это лава!", "В городе извержение! Искра просит перебраться на ту сторону, не касаясь пола.",
   "Разложите подушки, книги, полотенца – это камни|Скажите: «Пол – это лава!»|Ребёнок переходит по «камням» на ту сторону", "Расставьте камни так, чтобы приходилось тянуться и прыгать.",
   "Floor is lava", "Eruption in town! Spark asks you to cross without touching the floor.",
   "Lay out pillows, books, towels as stepping stones|Call out 'The floor is lava!'|The child crosses on the 'stones'", "Space them so they have to stretch and jump."))
r(("tape_balance", "firefighter", "2-5", 10, 2, 0, 1, "h", "tape", "", "body", "road",
   "Канат для пожарных", "Пожарные ходят по узким мостикам. Пройдёшь, не оступившись?",
   "Наклейте на пол полоску скотча: прямую, потом зигзагом|Пусть ребёнок пройдёт по ней, как по канату|Усложняйте: спиной вперёд, на носочках, с книгой на голове", "Можно командовать с дивана.",
   "Tightrope", "Firefighters walk narrow bridges. Can you cross without slipping?",
   "Tape a line on the floor: straight, then zigzag|Let the child walk it like a tightrope|Make it harder: backwards, on tiptoe, a book on their head", "You can give orders from the sofa."))
r(("hopscotch", "firefighter", "3-6", 15, 2, 0, 2, "o", "chalk", "", "body count", "parade",
   "Классики", "Искра расчертила площадь для тренировки. Попрыгаешь?",
   "Нарисуйте классики мелом и цифры|Покажите, как прыгать на одной и двух ногах|Бросайте камешек и прыгайте по очереди", "Малышам – просто прыгать из клетки в клетку.",
   "Hopscotch", "Spark marked out the square for training. Will you hop?",
   "Chalk a hopscotch grid with numbers|Show hopping on one foot and two|Toss a pebble and take turns", "For toddlers: just jump square to square."))
r(("ball_basket", "firefighter", "1-5", 10, 1, 0, 1, "h", "", "", "body count", "show",
   "Попади в корзину", "Искра тушит пожар мячиками-каплями! Поможешь попасть в цель?",
   "Поставьте корзину или кастрюлю|Скатайте носки в мячики|Бросайте по очереди и считайте попадания, отходя всё дальше", "Носки не разобьют ни вазу, ни телевизор.",
   "Into the basket", "Spark puts out fires with ball 'drops'! Will you help hit the target?",
   "Set out a basket or pot|Roll socks into balls|Take turns throwing, counting hits, stepping further back", "Socks won't break a vase or the TV."))
r(("animal_race", "firefighter", "2-6", 10, 0, 0, 2, "ho", "", "", "body", "parade",
   "Гонки зверей", "Пожарные бегают на тренировке, как звери. Обгонишь меня?",
   "Отметьте старт и финиш|Бегите наперегонки: как зайцы, как крабы, как пингвины|Пусть ребёнок выигрывает почаще", "Кто устал – становится судьёй.",
   "Animal races", "Firefighters run like animals in training. Can you beat me?",
   "Mark a start and finish|Race: like rabbits, like crabs, like penguins|Let the child win often", "Whoever's tired becomes the referee."))
r(("balloon_up", "firefighter", "1-6", 10, 1, 0, 1, "h", "", "", "body", "show",
   "Не урони шарик", "Над городом летит шарик! Если упадёт на крышу – лопнет. Удержишь в воздухе?",
   "Надуйте воздушный шарик|Подбрасывайте его руками, головой, коленками|Считайте, сколько раз удалось не уронить", "Лопнувший шарик уберите сразу – кусочки опасны для малышей.",
   "Keep it up", "A balloon is floating over town! If it lands on a roof it'll pop. Can you keep it up?",
   "Blow up a balloon|Tap it up with hands, head, knees|Count how many times before it drops", "Clear up a popped balloon at once – bits are a choking risk."))

# ——— doctor: pretend play ———
r(("toy_clinic", "doctor", "2-6", 15, 2, 0, 1, "h", "", "tape", "speech imagine", "show",
   "Больница для игрушек", "У доктора Пилюли очередь из игрушек! Примешь пациентов?",
   "Посадите игрушки в очередь|Дайте ребёнку бинт, ложку-градусник, коробочку «лекарств»|Пусть расспрашивает, что болит, и лечит", "Пластырь из малярного скотча – самое любимое лечение.",
   "Toy hospital", "Doctor Pill has a queue of toys! Will you see the patients?",
   "Line the toys up|Give the child a bandage, a spoon thermometer, a box of 'medicine'|Let them ask what hurts and treat it", "Masking-tape plasters are the favourite treatment."))
r(("shop_play", "doctor", "3-6", 20, 3, 0, 1, "h", "", "buttons", "count speech imagine", "show",
   "Магазин", "Пилюля открыла в городе лавку. Кто будет продавцом?",
   "Разложите на столе игрушки и продукты из холодильника|Ребёнок – продавец, вы – покупатель|Платите пуговицами или бумажками и считайте сдачу", "Потом поменяйтесь: продавец может стать покупателем.",
   "Shop", "Pill opened a shop in town. Who'll be the shopkeeper?",
   "Lay out toys and food from the fridge|The child sells, you buy|Pay in buttons or paper money and count the change", "Then swap roles."))
r(("phone_call", "doctor", "2-6", 10, 0, 0, 0, "hr", "", "", "speech imagine", "letter",
   "Звонок в город", "Доктору Пилюле звонят жители и рассказывают новости. Ответишь на звонок?",
   "Возьмите игрушечный телефон или кубик|«Звоните» от жителей: Плюшка что-то испекла, Искра потеряла каску|Пусть ребёнок отвечает и советует", "Хорошо развивает речь, а вы можете лежать.",
   "Calling town", "The townsfolk phone Doctor Pill with news. Will you answer?",
   "Use a toy phone or a block|'Call' as the townsfolk: Bun baked something, Spark lost her helmet|Let the child answer and advise", "Great for speech, and you can lie down."))
r(("doll_bath", "doctor", "1-4", 15, 3, 2, 1, "h", "basin sponge", "", "senses speech", "show",
   "Купаем куклу", "Кукла вернулась с прогулки вся грязная. Искупаешь?",
   "Налейте в тазик тёплую воду|Дайте куклу, губку, полотенце|Пусть ребёнок моет и называет части тела", "Играйте в ванной – меньше уборки.",
   "Doll's bath", "The doll came back from a walk all muddy. Will you bath her?",
   "Fill a basin with warm water|Hand over the doll, a sponge, a towel|Let the child wash her and name the body parts", "Play in the bathroom – less mopping."))
r(("picnic", "doctor", "2-6", 15, 2, 0, 0, "h", "", "playdough", "speech imagine count", "cake",
   "Пикник для игрушек", "Жители устали работать. Устроим им пикник на ковре?",
   "Расстелите плед или полотенце|Рассадите игрушки|Раздавайте «еду» каждому поровну и спрашивайте, кто что любит", "Можно лежать на пледе – вы тоже на пикнике.",
   "Toy picnic", "The townsfolk are tired of working. Shall we give them a picnic on the rug?",
   "Spread a blanket or towel|Seat the toys|Share out 'food' equally and ask who likes what", "Lie on the blanket – you're at the picnic too."))
r(("hairdresser", "doctor", "3-6", 15, 1, 0, 0, "h", "", "", "speech hands imagine", "show",
   "Парикмахерская", "В городе открылась парикмахерская, а клиентов нет. Будешь мастером?",
   "Сядьте – вы клиент|Дайте расчёску, резинки, заколки|Пусть ребёнок делает вам причёску и рассказывает, что делает", "Ножницы только воображаемые.",
   "Hairdresser", "A hairdresser opened in town but there are no customers. Will you be the stylist?",
   "Sit down – you're the customer|Hand over a comb, hair ties, clips|Let the child do your hair and narrate", "Imaginary scissors only."))

# ——— inventor: boxes & recycling ———
r(("box_car", "inventor", "2-6", 25, 5, 0, 1, "h", "box markers", "plates tape", "imagine hands", "machine",
   "Машина из коробки", "Винтик изобретает автомобиль для великанов. Испытаешь?",
   "Возьмите коробку, в которую влезет ребёнок|Приклейте тарелки-колёса и нарисуйте фары|Покатайте его по квартире, как на машине", "Разрисовывать можно прямо внутри, сидя в «машине».",
   "Box car", "Cog is inventing a car for giants. Will you test-drive it?",
   "Take a box the child fits in|Tape on plate wheels and draw headlights|Push them round the flat like a car", "They can decorate it sitting inside."))
r(("binoculars", "inventor", "2-6", 15, 3, 0, 1, "h", "rolls tape", "markers stickers", "hands imagine", "machine",
   "Бинокль", "Винтику нужен бинокль, чтобы видеть далёкие уголки коврика. Сделаешь?",
   "Скрепите две втулки скотчем|Пусть ребёнок разрисует их и украсит|Ищите через бинокль: что-то зелёное, кошку, окно", "Привяжите нитку – бинокль можно носить на шее.",
   "Binoculars", "Cog needs binoculars to see the far corners of the rug. Will you make some?",
   "Tape two rolls together|Let the child decorate them|Look through and spot: something green, the cat, a window", "Add a string to wear it round the neck."))
r(("plate_mask", "inventor", "3-6", 20, 5, 0, 1, "h", "plates scissors markers", "glue_stick color_paper", "imagine hands", "show",
   "Маска из тарелки", "На карнавале все в масках, кроме тебя! Винтик придумал, из чего сделать.",
   "Вырежьте в тарелке дырки для глаз|Пусть ребёнок превратит тарелку в зверя: нарисует, приклеит уши|Прикрепите палочку или резинку", "Сыграйте сценку от лица зверя.",
   "Plate mask", "Everyone's masked at the carnival except you! Cog knows what to use.",
   "Cut eye holes in a plate|Let the child turn it into an animal: draw, glue on ears|Attach a stick or elastic", "Act out a scene as the animal."))
r(("roll_marble_run", "inventor", "4-6", 25, 5, 0, 2, "h", "rolls tape", "box", "hands count imagine", "machine",
   "Горка для шарика", "Винтик строит машину, по которой бегают шарики. Поможешь?",
   "Разрежьте втулки вдоль – получатся жёлобы|Приклейте их скотчем к стене или коробке зигзагом|Пускайте шарик или помпон сверху", "Каждый раз что-нибудь меняйте и смотрите, что выйдет.",
   "Marble run", "Cog is building a machine for balls to run down. Will you help?",
   "Cut rolls lengthways into chutes|Tape them in a zigzag to a wall or box|Drop a ball or pompom in at the top", "Change something each time and see what happens."))
r(("box_house", "inventor", "2-6", 25, 5, 0, 1, "h", "box markers", "scissors", "imagine hands", "tower",
   "Домик великана", "Великан, у нас у всех есть дома, а у тебя? Винтик хочет тебе построить!",
   "Возьмите большую коробку|Вырежьте окно и дверь|Пусть ребёнок разрисует стены и заселится", "В домик потом хорошо прятаться с книжкой.",
   "Giant's house", "Giant, we all have houses – what about you? Cog wants to build you one!",
   "Take a big box|Cut a window and a door|Let the child decorate the walls and move in", "Great for hiding in with a book later."))
r(("robot_box", "inventor", "3-6", 20, 3, 0, 1, "h", "box rolls tape", "foil markers", "imagine hands", "machine",
   "Робот", "Винтик собирает робота-помощника, но не хватает деталей. Добавишь свои?",
   "Дайте коробки, втулки, крышки, фольгу и скотч|Собирайте робота вместе|Придумайте, что он умеет, и поиграйте", "Чем больше хлама, тем интереснее робот.",
   "Robot", "Cog is building a helper robot but he's short of parts. Will you add yours?",
   "Hand over boxes, rolls, lids, foil and tape|Build the robot together|Decide what it can do and play", "The more junk, the better the robot."))
r(("fishing", "inventor", "3-6", 15, 10, 0, 0, "h", "cardboard scissors yarn", "markers", "hands count", "boat",
   "Магнитная рыбалка", "Винтик изобрёл удочку, которая ловит без червяков! Проверишь?",
   "Вырежьте из картона рыбок и прицепите к каждой скрепку|Привяжите к палочке нитку с магнитом или крючком из скрепки|Ловите рыбок из «пруда» на полу и считайте улов", "Нет магнита – крючок из разогнутой скрепки цепляет скрепки на рыбках.",
   "Fishing game", "Cog invented a rod that catches fish without worms! Will you test it?",
   "Cut fish from cardboard and clip a paper clip to each|Tie string with a magnet or clip-hook to a stick|Fish from a 'pond' on the floor and count your catch", "No magnet? A bent paper-clip hook catches the clips."))

# ——— sailor: water ———
r(("float_sink", "sailor", "2-6", 15, 2, 2, 1, "h", "basin", "", "senses count speech", "boat",
   "Тонет – не тонет", "Якорь выбирает, из чего строить новую лодку. Проверишь, что плавает?",
   "Налейте воду в тазик|Соберите ложку, пробку, камешек, губку, кубик|Угадывайте сначала, потом проверяйте", "Играйте в ванной или на клеёнке.",
   "Sink or float", "Anchor is choosing what to build his new boat from. Will you test what floats?",
   "Fill a basin with water|Gather a spoon, a cork, a pebble, a sponge, a block|Guess first, then test", "Play in the bath or on an oilcloth."))
r(("foil_boat", "sailor", "3-6", 15, 2, 2, 1, "h", "foil basin", "", "hands count", "boat",
   "Лодка из фольги", "Якорю нужна лодка, которая выдержит груз. Сделаешь самую крепкую?",
   "Сделайте из фольги лодочку|Спустите на воду|Кладите по одной монетке или макаронине – сколько выдержит?", "Пусть сделает две разные лодки и сравнит.",
   "Foil boat", "Anchor needs a boat that can carry cargo. Will you make the sturdiest one?",
   "Shape a boat from foil|Launch it|Add coins or pasta one at a time – how many can it hold?", "Make two different boats and compare."))
r(("bath_paint", "sailor", "1-5", 15, 2, 1, 0, "h", "", "finger_paint", "senses color", "mural",
   "Рисуем в ванной", "Якорь красит лодки прямо на воде. Порисуешь на стенках ванной?",
   "Смешайте пену для бритья или детский гель с каплей красителя|Пусть ребёнок рисует на стенках ванной|Смывайте душем – тоже весело", "Вы можете сидеть на бортике и только смотреть.",
   "Bath painting", "Anchor paints boats right on the water. Will you paint the bath walls?",
   "Mix shaving foam or kids' gel with a drop of colouring|Let the child paint the bath walls|Rinse with the shower – that's fun too", "You can sit on the edge and just watch."))
r(("sponge_squeeze", "sailor", "1-3", 10, 2, 2, 0, "h", "sponge basin", "", "senses hands", "boat",
   "Перенеси воду губкой", "Наводнение в городе! Якорь просит вычерпать воду губкой.",
   "Поставьте две миски: одна с водой, другая пустая|Покажите, как намочить губку и выжать над пустой|Смотрите, как поднимается вода", "Отличная игра для ладошек и пальцев.",
   "Sponge squeeze", "Flood in town! Anchor asks you to bail out the water with a sponge.",
   "Set two bowls: one with water, one empty|Show how to soak a sponge and squeeze it over the empty one|Watch the water rise", "Great for hands and fingers."))
r(("ice_paint", "sailor", "2-6", 15, 5, 2, 1, "h", "food_color paper", "", "color senses", "mural",
   "Рисуем льдом", "Якорь привёз с севера цветной лёд. Попробуешь им рисовать?",
   "Накануне заморозьте воду с красителем в формочках для льда|Дайте ребёнку кубик и лист бумаги|Рисуйте, пока лёд тает", "Наденьте старую футболку – краситель отстирывается не сразу.",
   "Ice painting", "Anchor brought coloured ice from the north. Will you paint with it?",
   "The night before, freeze water with colouring in an ice tray|Give the child a cube and a sheet of paper|Paint while it melts", "Wear an old T-shirt – colouring takes a while to wash out."))
r(("puddle_jump", "sailor", "1-6", 20, 0, 2, 2, "o", "", "", "body senses", "boat",
   "Прыжки по лужам", "Якорь меряет глубину луж. Поможешь? Нужно прыгнуть в каждую!",
   "Наденьте сапоги|Ищите лужи и прыгайте: маленькая, большая, самая брызгучая|Бросайте камешки и смотрите на круги", "Сменная одежда в пакете – и никаких переживаний.",
   "Puddle jumping", "Anchor is measuring puddle depths. Will you help? You have to jump in every one!",
   "Put on wellies|Hunt for puddles and jump: small, big, splashiest|Throw pebbles and watch the rings", "Spare clothes in a bag and no worries."))
