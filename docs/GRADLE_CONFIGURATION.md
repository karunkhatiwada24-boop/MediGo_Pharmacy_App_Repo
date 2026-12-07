# Gradle Configuration

## Root Build & Settings
- **`settings.gradle.kts`**: Sets `rootProject.name = "MEDIGO_Project"`, includes `:app`, configures `RepositoriesMode.FAIL_ON_PROJECT_REPOS` with `google()` and `mavenCentral()`, and applies `org.gradle.toolchains.foojay-resolver-convention` (`1.0.0`).
- **`build.gradle.kts`**: Declares plugin aliases (`android.application`, `kotlin.compose`, `google.services`) with `apply false`.

## Gradle Properties & Wrapper
- **`gradle.properties`**:
  - `org.gradle.jvmargs=-Xmx2048m -Dfile.encoding=UTF-8`
  - `org.gradle.configuration-cache=true`
  - `kotlin.code.style=official`
- **`gradle/wrapper/gradle-wrapper.properties`**: Uses Gradle distribution `gradle-9.6.0-bin.zip` with wrapper SHA-256 verification enabled.
