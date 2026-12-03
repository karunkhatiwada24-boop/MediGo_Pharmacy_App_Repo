# MediGo Pharmacy App

An Android pharmacy and medicine ordering application built with **Kotlin** and **Jetpack Compose** following an **MVVM** architecture.

## Features

- **Authentication**: User login, registration, and password recovery (`LoginScreen`, `RegisterScreen`, `ForgotPasswordScreen`).
- **Home & Product Discovery**: Browse medicines by category, view product listings, and inspect medicine details (`HomeScreen`, `ProductDetailScreen`, `MedicineCard`, `CategoryChip`).
- **Cart & Checkout**: Manage cart items and complete checkout (`CartScreen`, `CheckoutScreen`).
- **Order History**: View past and active medicine orders (`OrderHistoryScreen`).
- **User Profile**: Manage user account information (`ProfileScreen`).
- **Bottom Navigation**: Quick navigation across Home, Cart (with item count badge), Orders, and Profile (`BottomNavigationBar`, `NavGraph`).

## Tech Stack

- **Language**: Kotlin (`2.2.10`)
- **UI**: Jetpack Compose & Material 3 (Compose BOM `2026.02.01`)
- **Navigation**: Navigation Compose (`2.10.2`)
- **Architecture**: MVVM with `ViewModel` & `StateFlow` (`lifecycle-viewmodel-compose`)
- **Image Loading**: Coil Compose (`2.7.0`)
- **Backend Services**: Firebase BoM (`33.9.0` — Authentication & Cloud Firestore)
- **Min SDK**: 31 | **Target / Compile SDK**: 37

## Project Structure

```text
app/src/main/java/com/example/medigo_project/
├── MainActivity.kt
├── data/
│   ├── model/         # Medicine, CartItem, User, Order
│   └── repository/    # AuthRepository, ProductRepository, CartRepository, OrderRepository, SampleData
├── ui/
│   ├── components/    # MedicineCard, CategoryChip
│   ├── navigation/    # NavGraph, BottomNavigationBar
│   ├── screens/       # auth, home, cart, orders, profile
│   └── theme/         # Color, Theme, Type
└── viewmodel/         # AuthViewModel, ProductViewModel, CartViewModel, OrderViewModel
```

## Getting Started

1. Clone the repository:
   ```bash
   git clone https://github.com/karunkhatiwada24-boop/MediGo_Pharmacy_App_Repo.git
   ```
2. Open the project in **Android Studio**.
3. Let Gradle sync all dependencies (`./gradlew build`).
4. Run the `app` configuration on an Android emulator or physical device (API 31+).

## Documentation

| Guide | Description |
| --- | --- |
| [Architecture](docs/ARCHITECTURE.md) | MVVM layers and reactive `StateFlow` data flow |
| [Data Models](docs/DATA_MODELS.md) | `Medicine`, `Category`, `CartItem`, `User`, and `Order` schemas |
| [Repositories](docs/REPOSITORIES.md) | Repository layer and offline fallback behavior |
| [ViewModels](docs/VIEWMODELS.md) | Exposed UI state and actions |
| [Navigation](docs/NAVIGATION.md) | `Routes`, `NavGraph`, and `BottomNavigationBar` |
| [Screens](docs/SCREENS.md) | Feature screens across auth, home, cart, orders, and profile |
| [Theme](docs/THEME.md) | Material 3 light/dark palette and `MediGoTheme` |
| [Firebase Setup](docs/FIREBASE_SETUP.md) | Firebase Auth & Cloud Firestore setup |
| [Developer Setup](docs/SETUP.md) | SDK versions and Gradle build commands |
| [Sample Catalog](docs/SAMPLE_CATALOG.md) | Bundled sample categories and medicines |
| [Testing Checklist](docs/TESTING_CHECKLIST.md) | Manual QA checklist for core flows |
| [Roadmap](docs/ROADMAP.md) | Planned enhancements |
| [Contributing](CONTRIBUTING.md) | Branching, commit conventions, and PR checklist |
| [Changelog](CHANGELOG.md) | Release notes |
