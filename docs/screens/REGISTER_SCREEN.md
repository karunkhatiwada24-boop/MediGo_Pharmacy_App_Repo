# Register Screen

**File**: `app/src/main/java/com/example/medigo_project/ui/screens/auth/RegisterScreen.kt`
**Route**: `Routes.REGISTER` (`"register"`)

## Parameters
- `authViewModel: AuthViewModel`
- `onRegisterSuccess: () -> Unit`
- `onNavigateToLogin: () -> Unit`

## UI Elements & Behavior
- Scrollable form collecting `Full Name`, `Email Address`, `Phone Number`, `Delivery Address`, and `Password`.
- Observes `authViewModel.isLoading` and `authViewModel.errorMessage`.
- `"Register"` button calls `authViewModel.register(fullName, email, phone, address, password, onRegisterSuccess)`.
- Includes a `"Sign In"` link to navigate back to `LoginScreen`.
