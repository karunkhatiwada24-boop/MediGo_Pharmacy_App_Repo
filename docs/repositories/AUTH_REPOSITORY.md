# AuthRepository

**File**: `app/src/main/java/com/example/medigo_project/data/repository/AuthRepository.kt`

## State
- `currentUser: StateFlow<User?>` — emits the signed-in `User`, or `null` when signed out.

## Initialization
- Safely acquires `FirebaseAuth` and `FirebaseFirestore` via `runCatching { ... }.getOrNull()`.
- If `firebaseAuth?.currentUser` exists on startup, initializes `currentUser` and refreshes additional profile fields from `users/{uid}` in Firestore.

## Methods
- **`login(email, pass, onResult)`**: Validates non-blank email/password, authenticates via `signInWithEmailAndPassword`, loads the Firestore `users` document, or falls back to a mock user (`mock_user_123`) when Firebase is unavailable.
- **`register(fullName, email, phone, address, pass, onResult)`**: Validates required fields (`fullName`, `email`, `pass`), creates a Firebase Auth user, and writes the `User` profile to Firestore `users/{uid}`.
- **`logout()`**: Signs out of `FirebaseAuth` and resets `currentUser` to `null`.
- **`resetPassword(email, onResult)`**: Validates non-blank email and sends a password reset email via `FirebaseAuth`.
