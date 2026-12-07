# ProGuard / R8 Keep Rules

**File**: `app/src/main/keepRules/rules.keep`

## Current Configuration
- In `app/build.gradle.kts`, the `release` build type sets:
  ```kotlin
  optimization {
      enable = false
  }
  ```
- AGP combines keep-rule files inside `src/main/keepRules` when R8 optimization is enabled.

## Guidelines
- When enabling `optimization { enable = true }` for production releases, verify Firestore model classes (`Medicine`, `Category`, `CartItem`, `User`, `Order`) remain preserved for reflection/serialization (`toObject(...)`).
