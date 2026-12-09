# OrderRepository

**File**: `app/src/main/java/com/example/medigo_project/data/repository/OrderRepository.kt`

## State
- `orders: StateFlow<List<Order>>` — list of orders for the active session/user.

## Methods
- **`placeOrder(userId, items, totalAmount, deliveryAddress, paymentMethod, onResult)`**:
  - Validates that `items` is not empty and `deliveryAddress` is not blank.
  - Generates an `orderId` formatted as `ORD-<8-char-UUID>` with status `"Processing"`.
  - Saves the `Order` document to Firestore's `orders` collection when available and prepends it to `_orders`.
- **`fetchOrders(userId: String)`**: Queries Firestore `orders` where `userId` matches and sorts results descending by `timestamp`.
