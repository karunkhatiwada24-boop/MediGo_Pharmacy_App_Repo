# User Profile Feature

Implemented in `ProfileScreen.kt` (`Routes.PROFILE`).

## Displayed Details
- Avatar icon, `currentUser?.fullName` (`"Guest User"` fallback), and `currentUser?.email` (`"guest@medigo.com"` fallback).
- Contact card showing `phone` and `address` (`"Not provided"` when blank).

## Actions
- **"My Orders History"** card navigates to `Routes.ORDERS`.
- **"Sign Out"** button calls `authViewModel.logout()` and navigates to `Routes.LOGIN` with `popUpTo(0) { inclusive = true }` to clear the back stack.
