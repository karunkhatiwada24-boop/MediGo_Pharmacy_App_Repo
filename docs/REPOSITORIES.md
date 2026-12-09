# Repositories & Data Sources

All repositories live under `com.example.medigo_project.data.repository` and expose reactive `StateFlow` properties.

Detailed guides: [AuthRepository](repositories/AUTH_REPOSITORY.md) · [ProductRepository](repositories/PRODUCT_REPOSITORY.md) · [CartRepository](repositories/CART_REPOSITORY.md) · [OrderRepository](repositories/ORDER_REPOSITORY.md)

## `AuthRepository`
- Exposes `currentUser: StateFlow<User?>`.
- Uses `FirebaseAuth` and `FirebaseFirestore` (`users` collection) when initialized, with `runCatching` guards and a mock offline user fallback (`mock_user_123`) when Firebase is unavailable.
- Methods: `login`, `register`, `logout`, `resetPassword`.

## `ProductRepository`
- Exposes `medicines: StateFlow<List<Medicine>>` (initialized with `SampleData.medicines`) and `categories: StateFlow<List<Category>>` (initialized with `SampleData.categories`).
- Attempts to sync medicines from the Firestore `medicines` collection on initialization.
- Methods: `getMedicineById(id)`, `searchMedicines(query, categoryName)`.

## `CartRepository`
- Manages in-memory shopping cart state via `cartItems: StateFlow<List<CartItem>>`.
- Methods: `addToCart(medicine, quantity)`, `updateQuantity(medicineId, newQuantity)`, `removeFromCart(medicineId)`, `clearCart()`, `getTotalAmount()`.
- Updating quantity to `<= 0` automatically removes the item from the cart.

## `OrderRepository`
- Exposes `orders: StateFlow<List<Order>>`.
- Generates `ORD-` prefixed order IDs using `UUID`.
- Validates that `items` is non-empty and `deliveryAddress` is non-blank before creating an order with status `"Processing"`.
- Persists orders to the Firestore `orders` collection when available and prepends new orders to local state.
- Methods: `placeOrder(...)`, `fetchOrders(userId)`.
