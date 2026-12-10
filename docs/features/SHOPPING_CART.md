# Shopping Cart Feature

Implemented across `CartScreen.kt`, `CartViewModel.kt`, and `CartRepository.kt`.

## Cart Operations
- **Add**: If a `Medicine` with the same `id` is already in `cartItems`, its `quantity` is incremented; otherwise a new `CartItem` is added.
- **Update Quantity**: `updateQuantity(medicineId, newQuantity)` updates the count or removes the item when `newQuantity <= 0`.
- **Remove / Clear**: `removeFromCart(medicineId)` removes a specific item; `clearCart()` resets the cart after checkout.

## Totals & UI
- `CartScreen` displays `subtotal` (`cartItems.sumOf { it.totalPrice }`), a `$2.99` `deliveryFee` when non-empty, and `totalAmount`.
- `BottomNavigationBar` and `HomeScreen` display a badge with `cartItems.sumOf { it.quantity }`.
