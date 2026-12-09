# State Management Patterns

MediGo uses unidirectional data flow powered by Kotlin `StateFlow` and Jetpack Compose state observation.

## Conventions
- **Repositories** own `MutableStateFlow` backing properties and expose immutable `StateFlow` via `.asStateFlow()`.
- **ViewModels** either forward repository `StateFlow` properties directly (e.g., `AuthViewModel.currentUser`, `CartViewModel.cartItems`, `OrderViewModel.orders`) or maintain UI-specific state (`isLoading`, `errorMessage`, `searchQuery`, `selectedCategory`).
- **Composables** collect flows using `collectAsState()` and delegate user actions back to ViewModel methods (`onSearchQueryChange`, `addToCart`, `placeOrder`, `login`).
