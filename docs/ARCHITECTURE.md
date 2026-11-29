# Architecture Overview

MediGo Pharmacy App follows the **MVVM (Model-View-ViewModel)** architectural pattern using Jetpack Compose for the UI layer and Kotlin `StateFlow` for reactive state management.

## Layers

1. **UI Layer (`ui/`)**
   - **Screens (`ui/screens/`)**: Composable screens grouped by feature (`auth`, `home`, `cart`, `orders`, `profile`).
   - **Components (`ui/components/`)**: Reusable UI components (`MedicineCard`, `CategoryChip`).
   - **Navigation (`ui/navigation/`)**: `MainAppScreen`, `NavGraph` (`Routes`), and `BottomNavigationBar`.
   - **Theme (`ui/theme/`)**: `MediGoTheme`, Material 3 light/dark color schemes, and typography.

2. **ViewModel Layer (`viewmodel/`)**
   - `AuthViewModel`: Manages authentication state (`currentUser`, `isLoading`, `errorMessage`).
   - `ProductViewModel`: Manages medicine catalog search, category filtering, and lookup.
   - `CartViewModel`: Exposes cart items and delegates add, update, remove, clear, and total calculations.
   - `OrderViewModel`: Manages order placement state (`isPlacingOrder`, `orderError`) and order history.

3. **Data Layer (`data/`)**
   - **Models (`data/model/`)**: `Medicine`, `Category`, `CartItem`, `User`, `Order`.
   - **Repositories (`data/repository/`)**: `AuthRepository`, `ProductRepository`, `CartRepository`, `OrderRepository`, and `SampleData`.

## Data Flow

```text
Composable Screen -> ViewModel -> Repository -> Firebase (Auth / Firestore) or SampleData fallback
        ^                                               |
        +---------------- StateFlow<T> -----------------+
```
