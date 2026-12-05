# Order History Screen

**File**: `app/src/main/java/com/example/medigo_project/ui/screens/orders/OrderHistoryScreen.kt`
**Route**: `Routes.ORDERS` (`"orders"`)

## Parameters
- `orderViewModel: OrderViewModel`
- `authViewModel: AuthViewModel`

## UI Elements & Behavior
- Calls `orderViewModel.fetchOrders(user.uid)` inside `LaunchedEffect(currentUser)`.
- Shows `"No Orders Placed Yet"` when `orderViewModel.orders` is empty.
- Renders a `LazyColumn` of `OrderCard` items displaying `orderId`, color-coded status badge (`Delivered`, `Processing`, etc.), formatted timestamp (`MMM dd, yyyy • hh:mm a`), and ordered items.
