# Security & Data Handling Guidelines

## Credentials & Configuration
- Do not commit `google-services.json`, keystore files (`.jks` / `.keystore`), or API secrets to Git.
- Local SDK paths in `local.properties` are excluded via `.gitignore`.

## Authentication & Firestore
- `AuthRepository` delegates credential verification and password resets to `FirebaseAuth` when configured.
- User profiles (`users/{uid}`) and orders (`orders/{orderId}`) should be protected in production using Firestore Security Rules scoped to `request.auth.uid`.
- Offline/preview mock fallback (`mock_user_123`) is intended solely for local preview/development when Firebase is not initialized.
