# Offline & Preview Mode Behavior

MediGo is designed to run smoothly even before Firebase credentials (`google-services.json`) are configured.

## How Fallback Works
- `AuthRepository`, `ProductRepository`, and `OrderRepository` obtain `FirebaseAuth.getInstance()` and `FirebaseFirestore.getInstance()` inside `runCatching { ... }.getOrNull()`.
- When Firebase is uninitialized:
  - **Authentication**: `login` succeeds with a mock `User` (`mock_user_123`), `register` creates an in-memory mock user, and `resetPassword` completes locally.
  - **Catalog**: `ProductRepository` serves the 6 categories and 6 medicines from `SampleData.kt`.
  - **Orders**: `OrderRepository.placeOrder` records orders in local in-memory `StateFlow` so `OrderHistoryScreen` reflects newly placed orders immediately.
