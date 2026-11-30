# ViewModels

All ViewModels extend `androidx.lifecycle.ViewModel` and live in `com.example.medigo_project.viewmodel`.

## `AuthViewModel`
- **State**: `currentUser: StateFlow<User?>`, `isLoading: StateFlow<Boolean>`, `errorMessage: StateFlow<String?>`
- **Actions**:
  - `login(email, pass, onSuccess)`
  - `register(fullName, email, phone, address, pass, onSuccess)`
  - `logout()`
  - `resetPassword(email, onSuccess)`
  - `clearError()`

## `ProductViewModel`
- **State**: `categories: StateFlow<List<Category>>`, `searchQuery: StateFlow<String>`, `selectedCategory: StateFlow<String>` (default `"All"`), `filteredMedicines: StateFlow<List<Medicine>>`
- **Actions**:
  - `onSearchQueryChange(query)`
  - `onCategorySelect(categoryName)`
  - `getMedicineById(id): Medicine?`

## `CartViewModel`
- **State**: `cartItems: StateFlow<List<CartItem>>`
- **Actions**:
  - `addToCart(medicine, quantity = 1)`
  - `updateQuantity(medicineId, newQuantity)`
  - `removeFromCart(medicineId)`
  - `clearCart()`
  - `getTotalAmount(): Double`

## `OrderViewModel`
- **State**: `orders: StateFlow<List<Order>>`, `isPlacingOrder: StateFlow<Boolean>`, `orderError: StateFlow<String?>`
- **Actions**:
  - `placeOrder(userId, items, totalAmount, deliveryAddress, paymentMethod, onSuccess)`
  - `fetchOrders(userId)`
  - `clearError()`
