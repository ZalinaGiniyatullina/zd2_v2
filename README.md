# Правильное питание (умные часы)

Учебное Android-приложение для умных часов на Wear OS. Вариант: «Правильное питание», Spoonacular API.

## Экраны (все на Fragment'ах)

1. **Вход** (`LoginFragment`) — приветствие, имя и пароль, проверка на пустоту.
   Информация о пользователе сохраняется в SharedPreferences в формате JSON.
2. **Меню** (`MenuFragment`) — меню со значками: добавить блюдо, мои блюда, выход.
3. **Форма** (`FormFragment`) — ввод названия и калорий блюда.
   Кнопка «Узнать калории» получает калории и БЖУ из Spoonacular API.
4. **Список** (`ListFragment`) — блюда из базы данных ROOM, добавление и удаление.

## API-ключ

Откройте `app/src/main/java/com/example/zd2_v2_giniyatullina/network/SpoonacularApi.kt`
и замените строку:

```kotlin
private const val API_KEY = "ВСТАВЬТЕ_СВОЙ_КЛЮЧ"
```

Ключ выдаётся на https://spoonacular.com/food-api.

## Стек

- Kotlin, XML-разметка
- Fragment (`androidx.fragment`)
- SharedPreferences + JSON
- ROOM (kapt)
- RecyclerView
- Volley (Spoonacular API)
