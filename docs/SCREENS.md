# UI Screens

Screens are organized by feature package under `com.example.medigo_project.ui.screens`.

## Authentication (`ui/screens/auth/`)
- **`LoginScreen`**: Email/password sign-in, navigation to registration and password reset.
- **`RegisterScreen`**: Account creation with full name, email, phone, address, and password.
- **`ForgotPasswordScreen`**: Password reset email request flow.

## Home & Catalog (`ui/screens/home/`)
- **`HomeScreen`**: Medicine search bar, category chips (`CategoryChip`), and product grid/list (`MedicineCard`).
- **`ProductDetailScreen`**: Detailed medicine view (description, dosage, manufacturer, prescription indicator, add-to-cart action).

## Cart & Checkout (`ui/screens/cart/`)
- **`CartScreen`**: Review selected `CartItem` entries, adjust quantities, remove items, and proceed to checkout.
- **`CheckoutScreen`**: Enter delivery address, choose payment method, and submit an order via `OrderViewModel`.

## Orders & Profile
- **`OrderHistoryScreen`** (`ui/screens/orders/`): Displays user orders retrieved by `OrderViewModel`.
- **`ProfileScreen`** (`ui/screens/profile/`): Shows logged-in user details, shortcut to order history, and logout action.
