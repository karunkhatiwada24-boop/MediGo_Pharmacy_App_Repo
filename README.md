# MediGo - Online Pharmacy & Medicine Delivery App

MediGo is an Android application for ordering medicines, healthcare products, and medical supplies online. Built using modern Android development tools including Kotlin, Jetpack Compose, Material 3, and Firebase.

## Features
- **User Authentication:** Email and password sign-up, sign-in, and password reset.
- **Medicine Catalog & Search:** Search medicines by name, generic composition, or category.
- **Product Details:** View medicine details, dosage recommendations, manufacturer info, and prescription (Rx) requirements.
- **Shopping Cart:** Add/remove items, adjust quantities, and calculate subtotal and delivery fees in Nepalese Rupees (Rs.).
- **Checkout & Order Management:** Place orders with delivery address details and view past order history with real-time status updates.

## Tech Stack & Architecture
- **Language:** Kotlin
- **UI Framework:** Jetpack Compose (Material 3)
- **Architecture:** MVVM (Model-View-ViewModel) + Repository Pattern
- **Async & Reactive State:** Kotlin Coroutines & StateFlow
- **Navigation:** Jetpack Navigation Compose
- **Image Loading:** Coil Compose
- **Backend Services:** Firebase Authentication & Cloud Firestore

## Project Structure
```
com.example.medigo_project/
├── data/
│   ├── model/         # User, Medicine, Category, CartItem, Order data classes
│   └── repository/    # AuthRepository, ProductRepository, CartRepository, OrderRepository
├── ui/
│   ├── components/    # Reusable Compose components (MedicineCard, CategoryChip)
│   ├── navigation/    # NavGraph, Routes, BottomNavigationBar
│   ├── screens/       # Auth, Home, Product Details, Cart, Checkout, Orders, Profile screens
│   └── theme/         # Color, Type, Theme definitions
└── viewmodel/         # AuthViewModel, ProductViewModel, CartViewModel, OrderViewModel
```

## How to Run
1. Clone this repository:
   ```bash
   git clone https://github.com/karunkhatiwada24-boop/MediGo_Pharmacy_App_Repo.git
   ```
2. Open the project in **Android Studio**.
3. Sync Gradle dependencies.
4. Run on an Android Emulator or connected physical device (Android 12+ / SDK 31+).
