# Profile Screen

**File**: `app/src/main/java/com/example/medigo_project/ui/screens/profile/ProfileScreen.kt`
**Route**: `Routes.PROFILE` (`"profile"`)

## Parameters
- `authViewModel: AuthViewModel`
- `onNavigateToOrders: () -> Unit`
- `onLogoutSuccess: () -> Unit`

## UI Elements & Behavior
- Displays user avatar icon, `fullName`, and `email` (with `"Guest User"` / `"guest@medigo.com"` fallback).
- Shows phone number and delivery address inside a summary card using `ProfileInfoRow`.
- Provides a `"My Orders History"` navigation card calling `onNavigateToOrders`.
- `"Sign Out"` button invokes `authViewModel.logout()` and calls `onLogoutSuccess` to clear the back stack and return to `LoginScreen`.
