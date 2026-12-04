# Checkout Screen

**File**: `app/src/main/java/com/example/medigo_project/ui/screens/cart/CheckoutScreen.kt`
**Route**: `Routes.CHECKOUT` (`"checkout"`)

## Parameters
- `cartViewModel: CartViewModel`
- `authViewModel: AuthViewModel`
- `orderViewModel: OrderViewModel`
- `onNavigateBack: () -> Unit`
- `onOrderPlacedSuccess: (Order) -> Unit`

## UI Elements & Behavior
- Pre-fills `deliveryAddress` from `currentUser?.address`.
- Lets users select a payment method from:
  - `"Cash on Delivery"`
  - `"Credit / Debit Card"`
  - `"Mobile Wallet (eSewa/Khalti)"`
- Displays order items summary and total payable (`subtotal + 2.99` delivery fee).
- `"Confirm & Place Order"` triggers `orderViewModel.placeOrder(...)`, clears the cart via `cartViewModel.clearCart()`, and navigates to `OrderHistoryScreen`.
