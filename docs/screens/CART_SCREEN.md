# Cart Screen

**File**: `app/src/main/java/com/example/medigo_project/ui/screens/cart/CartScreen.kt`
**Route**: `Routes.CART` (`"cart"`)

## Parameters
- `cartViewModel: CartViewModel`
- `onNavigateToCheckout: () -> Unit`
- `onNavigateToHome: () -> Unit`

## UI Elements & Behavior
- Observes `cartViewModel.cartItems`.
- When empty, shows an empty-cart view with a `"Browse Medicines"` button navigating to `HomeScreen`.
- When populated, lists `CartItemRow` items with quantity increment/decrement (`updateQuantity`) and delete (`removeFromCart`) controls.
- Bottom summary calculates `subtotal`, fixed `$2.99` `deliveryFee`, and `totalAmount`, with a `"Proceed to Checkout"` action button.
