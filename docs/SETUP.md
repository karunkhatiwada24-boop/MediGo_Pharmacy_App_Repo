# Developer Setup Guide

## Prerequisites
- **Android Studio** (compatible with AGP `9.4.1` and Kotlin `2.2.10`)
- **JDK 11** (`JavaVersion.VERSION_11` configured in `app/build.gradle.kts`)
- **Android SDK** with Platform API `37` (`compileSdk = 37`, `targetSdk = 37`, `minSdk = 31`)

## Build & Run

1. Clone the repository:
   ```bash
   git clone https://github.com/karunkhatiwada24-boop/MediGo_Pharmacy_App_Repo.git
   cd MediGo_Pharmacy_App_Repo
   ```
2. Build the debug APK:
   ```bash
   ./gradlew assembleDebug
   ```
3. Run local JVM unit tests:
   ```bash
   ./gradlew testDebugUnitTest
   ```
4. Launch on a connected device or Android emulator (API 31+) from Android Studio.
