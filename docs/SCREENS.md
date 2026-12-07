# UI Screens

Screens are organized by feature package under `com.example.medigo_project.ui.screens`.

## Authentication (`ui/screens/auth/`)
- **[`LoginScreen`](screens/LOGIN_SCREEN.md)**: Email/password sign-in, navigation to registration and password reset.
- **[`RegisterScreen`](screens/REGISTER_SCREEN.md)**: Account creation with full name, email, phone, address, and password.
- **[`ForgotPasswordScreen`](screens/FORGOT_PASSWORD_SCREEN.md)**: Password reset email request flow.

## Home & Catalog (`ui/screens/home/`)
- **[`HomeScreen`](screens/HOME_SCREEN.md)**: Medicine search bar, category chips ([`CategoryChip`](components/CATEGORY_CHIP.md)), and product grid/list ([`MedicineCard`](components/MEDICINE_CARD.md)).
- **[`ProductDetailScreen`](screens/PRODUCT_DETAIL_SCREEN.md)**: Detailed medicine view (description, dosage, manufacturer, prescription indicator, add-to-cart action).

## Cart & Checkout (`ui/screens/cart/`)
- **[`CartScreen`](screens/CART_SCREEN.md)**: Review selected `CartItem` entries, adjust quantities, remove items, and proceed to checkout.
- **[`CheckoutScreen`](screens/CHECKOUT_SCREEN.md)**: Enter delivery address, choose payment method, and submit an order via `OrderViewModel`.

## Orders & Profile
- **[`OrderHistoryScreen`](screens/ORDER_HISTORY_SCREEN.md)** (`ui/screens/orders/`): Displays user orders retrieved by `OrderViewModel`.
- **[`ProfileScreen`](screens/PROFILE_SCREEN.md)** (`ui/screens/profile/`): Shows logged-in user details, shortcut to order history, and logout action.
