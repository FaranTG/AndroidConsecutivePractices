package ru.urfu.teaguide.data.repository

import ru.urfu.teaguide.domain.model.Drink
import ru.urfu.teaguide.domain.model.DrinkCategory
import ru.urfu.teaguide.domain.repository.DrinkRepository

class MockDrinkRepositoryImpl : DrinkRepository {

    private val mockDrinks = listOf(
        Drink(
            id = 1,
            name = "Молочный улун",
            category = DrinkCategory.TEA,
            shortDescription = "Тайваньский полуферментированный чай со сливочно-карамельным профилем.",
            fullDescription = "Знаменитый тайваньский улун культивара Цзинь Сюань («Огненный цветок»). При заваривании даёт прозрачный золотистый настой с мягким сливочным ароматом, нотами топлёного молока и долгим сладковатым послевкусием без терпкости.",
            brewingTemp = "80–85 °C",
            brewingTime = "1–2 мин",
            ingredients = listOf("Полуферментированный чайный лист Цзинь Сюань", "Натуральный сливочный экстракт"),
            imageUrl = "https://www.cantata.ru/upload/iblock/d04/ulun.jpg"
        ),
        Drink(
            id = 2,
            name = "Серебряные иглы",
            category = DrinkCategory.TEA,
            shortDescription = "Элитный белый чай из весенних почек с нежным цветочно-медовым вкусом.",
            fullDescription = "Самый деликатный сорт белого чая из провинции Фуцзянь. Состоит исключительно из нераскрывшихся чайных почек, покрытых белым ворсом. Настой почти бесцветный, с тонким ароматом луговых трав, берёзового сока и лёгкой сладостью.",
            brewingTemp = "70–75 °C",
            brewingTime = "2–3 мин",
            ingredients = listOf("Отборные почки чайного куста Да Бай Хао"),
            imageUrl = "https://www.cantata.ru/upload/iblock/0db/serebrynie-iglya-chinti.jpg"
        ),
        Drink(
            id = 3,
            name = "Сенча",
            category = DrinkCategory.TEA,
            shortDescription = "Классический японский пропаренный зелёный чай со свежим травянистым вкусом.",
            fullDescription = "Главный зелёный чай Японии. В отличие от китайских сортов, лист не обжаривается, а обрабатывается паром, благодаря чему сохраняет яркий изумрудный цвет, свежесть морского бриза и насыщенный вкус умами.",
            brewingTemp = "70–75 °C",
            brewingTime = "1 мин",
            ingredients = listOf("Пропаренный лист японского зелёного чая"),
            imageUrl = "https://www.cantata.ru/upload/iblock/3d5/kitayskaya_sencha.jpg"
        ),
        Drink(
            id = 4,
            name = "Шу Пуэр Дворцовый",
            category = DrinkCategory.TEA,
            shortDescription = "Выдержанный постферментированный чай с глубоким древесно-ореховым вкусом.",
            fullDescription = "Юньнаньский пуэр из мелкого листа и золотистых почек. Даёт густой, непрозрачный настой цвета горького шоколада с нотами лесного ореха, коры дуба и чернослива. Мягко тонизирует и согревает.",
            brewingTemp = "95–100 °C",
            brewingTime = "2–3 мин",
            ingredients = listOf("Ферментированный лист крупнолистовой юньнаньской камелии"),
            imageUrl = "https://www.cantata.ru/upload/iblock/a43/puer.jpg"
        ),
        Drink(
            id = 5,
            name = "Те Гуань Инь",
            category = DrinkCategory.TEA,
            shortDescription = "Светлый южнофуцзяньский улун с ярким ароматом весенней сирени.",
            fullDescription = "Легендарная «Железная Бодхисаттва Гуаньинь». Скрученные в тугие изумрудные комочки листья при заваривании раскрываются в крупный лист, наполняя чашку свежим ароматом орхидеи, сирени и медовой пыльцы.",
            brewingTemp = "80–85 °C",
            brewingTime = "1–2 мин",
            ingredients = listOf("Светлый улун из уезда Аньси"),
            imageUrl = "https://www.cantata.ru/upload/iblock/6c7/Bez-nazvaniya-_43_.png"
        ),
        Drink(
            id = 6,
            name = "Ассам Меленг",
            category = DrinkCategory.TEA,
            shortDescription = "Крепкий индийский чёрный чай с солодовыми и медовыми нотами.",
            fullDescription = "Классический крупнолистовой чай из долины реки Брахмапутра в Индии. Обладает насыщенным рубиновым настоем, бархатной терпкостью и выраженным солодовым характером. Прекрасно сочетается с молоком.",
            brewingTemp = "90–95 °C",
            brewingTime = "3–4 мин",
            ingredients = listOf("Чёрный индийский чай высшего сорта с золотистыми типсами"),
            imageUrl = "https://www.cantata.ru/vvdevstatic/image-1775597392856.webp?width=800&height=0"
        ),
        Drink(
            id = 7,
            name = "Эфиопия Иргачефф",
            category = DrinkCategory.COFFEE,
            shortDescription = "Спешелти арабика мытой обработки с яркой цитрусовой и жасминовой кислотностью.",
            fullDescription = "Высокогорный кофе с родины арабики. Лёгкое чайное тело сочетается с сочным вкусом бергамота, белого персика и цветов жасмина. Идеально раскрывается в воронке (V60) и фильтр-кофеварке.",
            brewingTemp = "92–94 °C",
            brewingTime = "2.5–3 мин",
            ingredients = listOf("100% арабика Эфиопия Иргачефф", "Светлая обжарка под фильтр"),
            imageUrl = "https://www.cantata.ru/upload/iblock/463/efiopiya_eragachif_okrugloe_zerno.jpg"
        ),
        Drink(
            id = 8,
            name = "Бразилия Можиана",
            category = DrinkCategory.COFFEE,
            shortDescription = "Классическая бразильская арабика с насыщенным шоколадно-ореховым вкусом.",
            fullDescription = "Сорт из региона Можиана на границе штатов Сан-Паулу и Минас-Жерайс. Средняя обжарка раскрывает густую шоколадно-ореховую горчинку, ноты фундука и какао с мягким карамельным послевкусием.",
            brewingTemp = "92–94 °C",
            brewingTime = "2–3 мин",
            ingredients = listOf("100% арабика Бразилия Можиана"),
            imageUrl = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSTw49n9Y5Ap17XqfLR2nLG1mZlM9_5BVqSlxjBk4qxaA&s"
        ),
        Drink(
            id = 9,
            name = "Да Хун Пао",
            category = DrinkCategory.TEA,
            shortDescription = "Легендарный утесный улун с глубоким пряно-древесным ароматом и нотами печёного ореха.",
            fullDescription = "Знаменитый тёмный улун с гор Уишань. Медленная прожарка на древесных углях придаёт настою янтарный цвет, тёплый аромат корицы, карамели и сухофруктов с долгим бархатистым послевкусием.",
            brewingTemp = "90–95 °C",
            brewingTime = "1–2 мин",
            ingredients = listOf("Тёмный утесный улун с гор Уишань"),
            imageUrl = "https://www.cantata.ru/upload/iblock/2d8/dahumpao.jpg"
        ),
        Drink(
            id = 10,
            name = "Эрл Грей",
            category = DrinkCategory.TEA,
            shortDescription = "Классический чёрный чай с ярким цитрусово-цветочным ароматом бергамота.",
            fullDescription = "Благородный купаж крупнолистового чёрного чая, ароматизированный натуральным эфирным маслом сицилийского бергамота. Даёт насыщенный рубиново-янтарный настой с освежающим цитрусовым шлейфом и мягкой терпкостью.",
            brewingTemp = "90–95 °C",
            brewingTime = "3–4 мин",
            ingredients = listOf("Крупнолистовой чёрный чай", "Натуральное масло бергамота"),
            imageUrl = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTs_IKkeL1DI0hqYH03ldhvyDJ7-MPk7ut1Xf3d6OqXOirRf_RWwAsQsMc&s=10"
        )
    )

    override suspend fun getDrinks(): List<Drink> {
        return mockDrinks
    }

    override suspend fun getDrinkById(id: Int): Drink? {
        return mockDrinks.find { it.id == id }
    }
}