# User Authentication Feature

Implemented across `LoginScreen.kt`, `RegisterScreen.kt`, `ForgotPasswordScreen.kt`, `AuthViewModel.kt`, and `AuthRepository.kt`.

## Capabilities
- **Sign In**: Email/password login via `FirebaseAuth.signInWithEmailAndPassword` with Firestore `users/{uid}` profile lookup.
- **Registration**: Collects `fullName`, `email`, `phone`, `address`, and `password`, creates a Firebase Auth user, and persists the `User` record in Firestore `users/{uid}`.
- **Password Reset**: Sends reset instructions via `FirebaseAuth.sendPasswordResetEmail`.
- **Session Routing**: `MainAppScreen` routes directly to `Routes.HOME` when `currentUser != null` and `Routes.LOGIN` otherwise.
