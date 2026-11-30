# Navigation Architecture

Navigation is configured in `ui/navigation/NavGraph.kt` and `ui/navigation/BottomNavigationBar.kt`.

## `Routes`

| Constant | Route Pattern | Destination |
| --- | --- | --- |
| `Routes.LOGIN` | `"login"` | `LoginScreen` |
| `Routes.REGISTER` | `"register"` | `RegisterScreen` |
| `Routes.FORGOT_PASSWORD` | `"forgot_password"` | `ForgotPasswordScreen` |
| `Routes.HOME` | `"home"` | `HomeScreen` |
| `Routes.PRODUCT_DETAIL` | `"product_detail/{medicineId}"` | `ProductDetailScreen` |
| `Routes.CART` | `"cart"` | `CartScreen` |
| `Routes.CHECKOUT` | `"checkout"` | `CheckoutScreen` |
| `Routes.ORDERS` | `"orders"` | `OrderHistoryScreen` |
| `Routes.PROFILE` | `"profile"` | `ProfileScreen` |

## Start Destination
`MainAppScreen` sets the start destination dynamically based on `authViewModel.currentUser`:
- Authenticated (`currentUser != null`) -> `Routes.HOME`
- Unauthenticated (`currentUser == null`) -> `Routes.LOGIN`

## Bottom Navigation Bar
`BottomNavigationBar` is shown only when the active route is one of:
- `Routes.HOME`
- `Routes.CART` (displays a badge with total cart item quantity when `cartItemCount > 0`)
- `Routes.ORDERS`
- `Routes.PROFILE`
