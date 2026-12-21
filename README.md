# Создание приложений на Android Studio 

## Официальная документация
Это база, на которую стоит опираться в первую очередь.
* **[developer.android.com/kotlin](https://developer.android.com/kotlin/learn)** — раздел для разработчиков Android. Здесь есть гайды по работе с Kotlin в Android: как настроить проект, использовать языковые фишки, взаимодействовать с Android API. Отдельно советую страницу **[«Add Kotlin to an existing Android project»](https://developer.android.com/kotlin/add-kotlin?hl=ru)** — если нужно добавить Kotlin в проект, где уже есть Java-код, или конвертировать его. [```1```](https://developer.android.com/kotlin/learn)[```9```](https://developer.android.com/kotlin/add-kotlin?hl=ru)
* **[kotlinlang.org/docs](https://kotlinlang.org/docs/getting-started.html)** — общая документация по языку Kotlin. Если в Android-разработке встретите непонятную конструкцию языка, загляните сюда — там подробно разобраны все возможности. [```2```](https://kotlinlang.org/docs/getting-started.html)

## Пошаговые туториалы
Подойдут, чтобы плавно погрузиться в тему и сразу писать код.
* **[Metanit.com](https://metanit.com/kotlin/jetpack/1.2.php)** — есть раздел «Первый проект на Jetpack Compose». Там пошагово показано, как создать проект в Android Studio, разобрать структуру сгенерированных файлов (MainActivity.kt, activity_main.xml) и написать первую логику. [```8```](https://metanit.com/kotlin/jetpack/1.2.php)
* **[GeeksforGeeks](https://www.geeksforgeeks.org/kotlin/kotlin-android-tutorial/)** — в разделе Kotlin Android Tutorial материал подаётся структурированно: от настройки среды до ключевых паттернов и работы с компонентами Android. [```5```](https://www.geeksforgeeks.org/kotlin/kotlin-android-tutorial/)
* **[Kodeco](https://www.kodeco.com/6994782-android-networking-with-kotlin-tutorial-getting-started)** — если захотите углубиться в конкретные темы (например, работа с сетью в Android с использованием Kotlin и корутин), здесь есть тематические туториалы с практическими примерами. [```22```](https://www.kodeco.com/6994782-android-networking-with-kotlin-tutorial-getting-started)

## Видеоуроки
Если удобнее воспринимать информацию визуально, посмотрите плейлисты на YouTube:
* **[«Android Studio and Kotlin Usage Tutorial» от hobbycoderXY](https://www.youtube.com/playlist?list=PLDZHdglGj9NpjPH2c5IBaflmjCmhA0rf3)** — серия уроков, где автор последовательно показывает, как работать в Android Studio с Kotlin: от базовых вещей до более сложных тем (Room, SharedPreferences и др.). [```16```](https://www.youtube.com/playlist?list=PLDZHdglGj9NpjPH2c5IBaflmjCmhA0rf3)
* **[«Kotlin Android Studio» от itProger](https://www.youtube.com/watch?v=-uJVPAmqCuM)** — курс для начинающих: создание простых приложений (список дел, магазин), разбор базовых концепций. [```12```](https://www.youtube.com/watch?v=-uJVPAmqCuM)
* **[Канал Kotlin Tutorials](https://www.youtube.com/channel/UC8Xa_fEhtxMBSrvl9fU_8rA)** — подборка уроков для разных уровней, включая продвинутые темы. [```17```](https://www.youtube.com/channel/UC8Xa_fEhtxMBSrvl9fU_8rA)

## Практический подход
Чтобы не просто читать теорию, сразу применяйте знания:
* Ищите репозитории на **[GitHub с тегом kotlin-android-tutorial](https://github.com/topics/kotlin-android-tutorial)**. Там часто лежат готовые проекты-примеры с комментариями — можно клонировать, изучать код и даже использовать как основу для своих задач. [```19```](https://github.com/topics/kotlin-android-tutorial)
* Попробуйте реализовать небольшой проект по ходу изучения: например, приложение-список дел, погодный клиент или простой калькулятор. Так вы быстрее запомните нюансы.


# Создание приложений на React Native
Собрала проверенные источники — от официальной документации до русскоязычных курсов. Начну с тех, что ведут по шагам ровно так, как мы с вами шли.

## Официальные туториалы (лучший старт)

- **[Официальный туториал Expo: собираем приложение StickerSmash](https://docs.expo.dev/tutorial/introduction/)** — большой учебник на 8 глав: два экрана с навигацией, flexbox-вёрстка, выбор картинок, жесты, эмодзи-пикер. Рассчитан примерно на два часа, весь исходный код есть на GitHub.
- **[Создание первого приложения — глава 1 того же курса](https://docs.expo.dev/tutorial/create-your-first-app/)** — если хочется идти маленькими шагами: инициализация проекта, запуск на телефоне, первый экран. К каждой главе есть [видео на YouTube](https://www.youtube.com/watch?v=m1-bc53EGh8), где те же шаги показаны наглядно.
- **[Справочник React Native «Learn the Basics»](https://reactnative.dev/docs/tutorial)** — не туториал, а «книга»: компоненты, props, state — читается линейно и полезна как настольный справочник. Кстати, на [главной странице документации](https://reactnative.dev/docs/getting-started) есть интерактивные примеры прямо в браузере.
- **[Документация Expo целиком](https://docs.expo.dev/)** — там же есть Snack: можно писать код в браузере и сразу видеть результат на телефоне без установки чего-либо. Для студентов без мощных ноутбуков — находка.

## На русском

- **[Учебник React Native на CodeChick — 23 бесплатных урока](https://codechick.io/tutorials/react-native)** — самый системный русскоязычный материал, который я нашла: от установки через Expo до FlatList, навигации, AsyncStorage и мини-проекта «To-Do» с публикацией через EAS. По структуре почти совпадает с тем, что мы с вами разобрали, — удобно давать студентам как теорию.
- **[Подборка из 25 туториалов на ProgLib](https://proglib.io/p/react-native-tutorials)** — более продвинутые статьи: карты, анимации, Redux. Пригодится, когда база освоена.
- **[Статья на Timeweb о настройке окружения](https://timeweb.com/ru/community/articles/delaem-mobilnoe-prilozhenie-na-react-native-chast-1)** — старая (утилита `react-native init` уже устарела), но подробно описывает грабли при настройке. Читайте только ради раздела «Исправление ошибок», сам процесс создания проекта делайте по Expo-документации.


## Ссылка на статью про c++ 
[habr c++](https://habr.com/ru/companies/otus/articles/701324/)
