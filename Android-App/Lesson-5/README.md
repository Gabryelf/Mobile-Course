## Шаг 1. Установите Node.js
```powershell
    node --version
    npm --version
```
## Шаг 2. Подготовьте VS Code

> Откройте VS Code → Extensions (Ctrl+Shift+X) и поставьте два расширения:

> ESLint — подсказки по ошибкам

> Prettier — Code formatter — форматирование кода.

## Шаг 3. Установите Expo Go на телефон

> Найдите Expo Go в Google Play (Android) — это приложение-песочница, которое запускает ваши проекты без установки APK. 

## Шаг 4. Создайте проект

1. Запустите команду в папке с проектом:

```powershell
    npx create-expo-app@latest FirstApp --template blank-typescript
```
2. Когда появится вопрос Ok to proceed? (y) — введите только y и нажмите Enter.

3. Дождитесь окончания установки. Появится строка вроде «Your project is ready!» и список файлов. Установка занимает пару минут — качаются зависимости.

4. И потом переходите в папку отдельной командой:

```powershell
    cd FirstApp
```

5. Запуск:

```powershell
    npx expo start
```

## Шаг 5. В терминале появится QR-код и меню команд. Дальше: 

Откройте Expo Go на телефоне.

На Android: нажмите «Scan QR code» и наведите камеру на QR в терминале.

Через несколько секунд приложение откроется на телефоне — пока это просто «Welcome to Expo».