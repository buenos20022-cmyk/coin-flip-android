# Орёл или решка — Android

Нативное Android-приложение на Kotlin: нажмите «БРОСИТЬ МОНЕТУ», дождитесь короткой анимации и увидите случайный результат. Интернет, учётная запись и разрешения не нужны.

## Собрать и запустить

1. Установите Android Studio с Android SDK (API 35).
2. Откройте в Android Studio папку `Projects/CoinFlipAndroid` и дождитесь синхронизации Gradle.
3. Подключите телефон с включённой отладкой по USB или запустите эмулятор.
4. Нажмите **Run ▶**. Для APK выберите **Build → Build Bundle(s) / APK(s) → Build APK(s)**.

Нужны JDK 17 и Gradle 8.9 или новее (Android Studio обычно управляет ими сама). Минимальная версия Android — 6.0 (API 23).

Логика подбрасывания отдельно от интерфейса находится в `app/src/main/java/com/example/coinflip/CoinFlip.kt`; тесты — в `app/src/test/java/com/example/coinflip/CoinFlipTest.kt`.
