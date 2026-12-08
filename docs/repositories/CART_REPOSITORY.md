# CartRepository

**File**: `app/src/main/java/com/example/medigo_project/data/repository/CartRepository.kt`

## State
- `cartItems: StateFlow<List<CartItem>>` — in-memory list of active cart entries.

## Methods
- **`addToCart(medicine: Medicine, quantity: Int = 1)`**: Increments `quantity` if `medicine.id` already exists in the cart; otherwise appends a new `CartItem`.
- **`updateQuantity(medicineId: String, newQuantity: Int)`**: Removes the item if `newQuantity <= 0`; otherwise updates the matching item's `quantity`.
- **`removeFromCart(medicineId: String)`**: Filters out the item matching `medicineId`.
- **`clearCart()`**: Empties `_cartItems`.
- **`getTotalAmount(): Double`**: Sums `totalPrice` across all items in `_cartItems`.
