# Firebase Setup Guide

MediGo Pharmacy App integrates **Firebase Authentication** and **Cloud Firestore** via Firebase BoM `33.9.0`.

## Firestore Collections

- **`users`**: Stores `User` documents keyed by Firebase Auth `uid` (`uid`, `fullName`, `email`, `phone`, `address`).
- **`medicines`**: Optional remote catalog of `Medicine` documents. When empty or unavailable, `ProductRepository` falls back to `SampleData.medicines`.
- **`orders`**: Stores `Order` documents keyed by `orderId` (`ORD-...`) and queried by `userId`.

## Offline / Preview Fallback
`AuthRepository`, `ProductRepository`, and `OrderRepository` initialize Firebase instances inside `runCatching { ... }.getOrNull()`. When `google-services.json` is not configured or Firebase is uninitialized (such as in previews or offline mode), the app safely falls back to in-memory mock data.

## Enabling Firebase
1. Create a Firebase project in the Firebase Console.
2. Register the Android app with package name `com.example.medigo_project`.
3. Download `google-services.json` into the `app/` directory.
4. Enable **Email/Password** sign-in in Firebase Authentication and create a Firestore database.
