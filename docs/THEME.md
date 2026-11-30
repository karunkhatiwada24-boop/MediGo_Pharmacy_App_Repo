# Theme & Design System

The app uses Material 3 theming defined in `ui/theme/Color.kt`, `ui/theme/Theme.kt`, and `ui/theme/Type.kt`.

## `MediGoTheme`
- Supports both light and dark themes (`isSystemInDarkTheme()` by default).
- Includes an optional `dynamicColor` parameter (default `false`) for Android 12+ (`Build.VERSION_CODES.S`).

## Color Palette

### Light Theme
- `PrimaryTeal`: `#007A7C`
- `SecondaryTeal`: `#00A896`
- `TertiaryBlue`: `#028090`
- `BackgroundLight`: `#F8FAFC`
- `SurfaceLight`: `#FFFFFF`
- `OnSurfaceLight`: `#1E293B`
- `ErrorRed`: `#E11D48`

### Dark Theme
- `PrimaryTealDark`: `#4DCECB`
- `SecondaryTealDark`: `#2EC4B6`
- `TertiaryBlueDark`: `#52B788`
- `BackgroundDark`: `#0F172A`
- `SurfaceDark`: `#1E293B`
- `OnSurfaceDark`: `#F1F5F9`
