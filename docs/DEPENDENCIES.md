# Dependencies Reference

Versions are managed centrally in `gradle/libs.versions.toml` and applied in `app/build.gradle.kts`.

## Build Plugins
- **Android Gradle Plugin (`agp`)**: `9.4.1`
- **Kotlin Compose Plugin (`kotlin`)**: `2.2.10`
- **Google Services (`googleServices`)**: `4.6.0`

## Core & Compose
- `androidx.core:core-ktx`: `1.19.1`
- `androidx.lifecycle:lifecycle-runtime-ktx`: `2.11.1`
- `androidx.lifecycle:lifecycle-viewmodel-compose`: `2.11.1`
- `androidx.activity:activity-compose`: `1.13.0`
- `androidx.compose:compose-bom`: `2026.02.01`
- `androidx.navigation:navigation-compose`: `2.10.2`
- `androidx.compose.material:material-icons-extended`: `1.7.8`

## Media & Cloud
- `io.coil-kt:coil-compose`: `2.7.0`
- `com.google.firebase:firebase-bom`: `33.9.0` (`firebase-auth`, `firebase-firestore`)

## Testing
- `junit:junit`: `4.13.2`
- `androidx.test.ext:junit`: `1.3.0`
- `androidx.test.espresso:espresso-core`: `3.7.0`
