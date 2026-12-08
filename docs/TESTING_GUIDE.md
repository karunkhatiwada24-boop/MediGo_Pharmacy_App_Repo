# Testing Guide

The project configures both local JVM unit tests and Android instrumented tests in `app/build.gradle.kts`.

## Local Unit Tests (`app/src/test/`)
- Runner/Framework: JUnit 4 (`junit:4.13.2`).
- Existing file: `ExampleUnitTest.kt`.
- Run command:
  ```bash
  ./gradlew testDebugUnitTest
  ```

## Instrumented Tests (`app/src/androidTest/`)
- Test Runner: `androidx.test.runner.AndroidJUnitRunner`.
- Libraries: `androidx.test.ext:junit` (`1.3.0`), `androidx.test.espresso:espresso-core` (`3.7.0`), `androidx.compose.ui:ui-test-junit4`.
- Existing file: `ExampleInstrumentedTest.kt` (verifies target context package name `com.example.medigo_project`).
- Run command (with device/emulator connected):
  ```bash
  ./gradlew connectedDebugAndroidTest
  ```
