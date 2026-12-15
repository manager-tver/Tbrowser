# TBrowser

TBrowser is a native Android browser prototype built with Kotlin, Jetpack Compose, Android WebView, Room, and Preferences DataStore. It is designed around personal, football-inspired styling and easy on-device bookmark management.

## Included

- Android WebView browser with address/search bar, back/forward/reload controls, progress indicator, and a one-tap bookmark star.
- Homepage with large two-column favorite-site cards, searchable bookmark management, folders, add/edit/delete/move actions, and sample football/news bookmarks on first launch.
- Search engine choices: Dzen (default), Yandex, and Google.
- Branded football themes with club names, distinctive badge initials, vivid club color combinations, and club-specific home banners: Zenit, CSKA, Real Madrid, Spartak, Barcelona, Manchester City, Liverpool, Dynamo, and Lokomotiv.
- Custom homepage name, logo, and background image, plus the owner's supplied brand image fixed at the bottom of the start page.
- Starter shortcuts include MAX, WhatsApp Web, and Football on Kulichki. Existing installations migrate away the old Telegram and Real Madrid starter shortcuts while retaining other bookmarks.
- Room persistence for bookmarks/folders and DataStore persistence for appearance/search settings.
- Launcher icon built around the letter T.

## Build and run

Open this folder in Android Studio (Android Gradle Plugin 8.5.2, Kotlin 2.0.20), allow Gradle sync, then run the `app` configuration on an Android 8.0+ device or emulator. The project uses `compileSdk 34` and `minSdk 26`. A JDK 17 and Android SDK Platform 34 are required.

This repository includes the Gradle Wrapper. On a machine with JDK 17 and Android SDK Platform 34 installed, build with:

```sh
./gradlew assembleDebug
```

The debug APK is produced at `app/build/outputs/apk/debug/app-debug.apk`. A GitHub Actions workflow also builds and tests the APK automatically on pushes to the TBrowser working branch and uploads it as a downloadable workflow artifact named `TBrowser-debug-APK`. When manually run from GitHub Actions, it can also publish the APK as a GitHub prerelease so it can be downloaded directly from the repository's Releases page.

## Notes

- The Android WebView is used as the rendering engine; this is a starter browser implementation, not a Chromium fork.
- Dzen search availability/URL behavior can change independently of the app. Search provider URLs are centralized in `SearchEngine.kt`.
- For a production release, configure a signing key, review privacy/data handling, and test sites that rely on downloads, camera/microphone permissions, or popup windows.
