# HUB WARP

Минимальный Android-каркас на Kotlin и Jetpack Compose. Минимальная версия Android — 10 (API 29).

## Текущий статус

- Главный экран и пустое состояние списка профилей — реализованы.
- Реальная регистрация WARP — не реализована.
- Генератор WARP-профилей и расширенные настройки — не реализованы.
- VPN-туннель и подключение — не реализованы.
- Кнопки действий отключены; фиктивные профили и сетевые статусы не создаются.

## Требования

- JDK 17
- Android SDK Platform 35

Gradle 8.9 фиксируется Gradle Wrapper в репозитории. Отдельно устанавливать Gradle не требуется.

## Локальная сборка

Из корня проекта:

Linux / macOS:
```bash
./gradlew assembleDebug
```

Windows:
```bat
gradlew.bat assembleDebug
```

APK после успешной сборки:

```
app/build/outputs/apk/debug/app-debug.apk
```

## Gradle Wrapper

В репозитории должны храниться все четыре файла Wrapper:

- `gradlew`
- `gradlew.bat`
- `gradle/wrapper/gradle-wrapper.jar`
- `gradle/wrapper/gradle-wrapper.properties`

Версия Gradle Wrapper — 8.9. GitHub Actions проверяет JAR через Gradle Wrapper Validation.

Если Wrapper ещё отсутствует, workflow один раз создаёт его с Gradle 8.9 и коммитит в ветку `main`. Для этого workflow использует `GITHUB_TOKEN` с правом `contents: write`. После появления Wrapper все сборки выполняются командой `./gradlew --no-daemon assembleDebug`.

## GitHub Actions

Workflow запускается при push, pull request или вручную через вкладку Actions. После успешной сборки APK доступен в артефактах workflow. Это не GitHub Release.
