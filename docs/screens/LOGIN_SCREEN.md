# Login Screen

**File**: `app/src/main/java/com/example/medigo_project/ui/screens/auth/LoginScreen.kt`
**Route**: `Routes.LOGIN` (`"login"`)

## Parameters
- `authViewModel: AuthViewModel`
- `onLoginSuccess: () -> Unit`
- `onNavigateToRegister: () -> Unit`
- `onNavigateToForgotPassword: () -> Unit`

## UI Elements & Behavior
- Displays the MediGo pharmacy icon, `"Welcome to MediGo"` title, and tagline.
- Provides `Email Address` and `Password` `OutlinedTextField` inputs, including a visibility toggle icon on the password field.
- Observes `authViewModel.isLoading` and `authViewModel.errorMessage` via `collectAsState()`.
- `"Sign In"` button triggers `authViewModel.login(email, password, onLoginSuccess)` and displays a `CircularProgressIndicator` while loading.
- Links to `ForgotPasswordScreen` (`"Forgot Password?"`) and `RegisterScreen`.
