# Order Tracking & History

Implemented in `OrderHistoryScreen.kt`, `OrderViewModel.kt`, and `OrderRepository.kt`.

## Order Lifecycle
- `OrderRepository.placeOrder` creates an `Order` with an `"ORD-"` + 8-character uppercase UUID identifier, `"Processing"` initial status, and current `System.currentTimeMillis()` timestamp.
- When Firestore is configured, orders are stored in the `orders` collection and queried via `fetchOrders(userId)` sorted descending by `timestamp`.

## UI Presentation
- `OrderHistoryScreen` triggers `orderViewModel.fetchOrders(user.uid)` when `currentUser` changes.
- Each `OrderCard` displays the order ID, formatted date (`MMM dd, yyyy • hh:mm a`), itemized quantities/prices, and a color-coded status badge (`Delivered` in `#10B981`, `Processing` in `#F59E0B`).
