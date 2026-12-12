# Authentication User Journey

Navigation flow for user sign-in, registration, password reset, and sign-out in `NavGraph.kt`:

1. **App Launch (`MainAppScreen`)**: Starts at `Routes.HOME` if `authViewModel.currentUser` is non-null, otherwise `Routes.LOGIN`.
2. **Sign In (`LoginScreen`)**: Successful login navigates to `Routes.HOME` with `popUpTo(Routes.LOGIN) { inclusive = true }`.
3. **Register (`RegisterScreen`)**: Tapping `"Sign Up"` navigates to `Routes.REGISTER`; successful registration navigates to `Routes.HOME` clearing the auth screen from the back stack.
4. **Forgot Password (`ForgotPasswordScreen`)**: Accessible from `LoginScreen` via `"Forgot Password?"`, returns via `navController.popBackStack()`.
5. **Sign Out (`ProfileScreen`)**: Calls `authViewModel.logout()` and navigates to `Routes.LOGIN` with `popUpTo(0) { inclusive = true }`.
