# Release Checklist

Current app configuration in `app/build.gradle.kts`:
- `applicationId`: `com.example.medigo_project`
- `versionCode`: `1`
- `versionName`: `1.0`
- `release` build type currently has `optimization { enable = false }`.

## Before Publishing a Release Build
- [ ] Increment `versionCode` and update `versionName`.
- [ ] Verify `google-services.json` points to the production Firebase project.
- [ ] Review release `optimization` / R8 rules (`app/src/main/keepRules/rules.keep`) if enabling code shrinking.
- [ ] Configure release signing config locally outside version control.
- [ ] Run `./gradlew assembleRelease` and smoke-test on a physical Android device (API 31+).
