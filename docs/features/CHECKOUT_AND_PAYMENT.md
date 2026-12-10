# Checkout & Payment Feature

Implemented in `CheckoutScreen.kt`, `OrderViewModel.kt`, and `OrderRepository.kt`.

## Checkout Inputs
- **Delivery Address**: Pre-populated from `currentUser?.address` and editable via `OutlinedTextField`.
- **Payment Options**:
  - `Cash on Delivery`
  - `Credit / Debit Card`
  - `Mobile Wallet (eSewa/Khalti)`

## Order Submission
- Displays an item summary and total payable (`subtotal + 2.99`).
- Clicking `"Confirm & Place Order"` calls `orderViewModel.placeOrder(...)` using `currentUser?.uid ?: "guest_user"`.
- On success, `cartViewModel.clearCart()` clears the cart and navigates to `Routes.ORDERS`.
