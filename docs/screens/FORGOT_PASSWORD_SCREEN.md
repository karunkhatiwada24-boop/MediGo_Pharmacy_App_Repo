# Forgot Password Screen

**File**: `app/src/main/java/com/example/medigo_project/ui/screens/auth/ForgotPasswordScreen.kt`
**Route**: `Routes.FORGOT_PASSWORD` (`"forgot_password"`)

## Parameters
- `authViewModel: AuthViewModel`
- `onNavigateBack: () -> Unit`

## UI Elements & Behavior
- Top app bar with `"Reset Password"` title and back navigation button.
- Email input field (`Email Address`) with `KeyboardType.Email`.
- `"Send Reset Link"` button calls `authViewModel.resetPassword(email)` and shows a confirmation card (`"Password reset instructions sent to your email!"`) on success.
- Displays `authViewModel.errorMessage` if validation or reset fails.
