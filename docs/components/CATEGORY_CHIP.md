# CategoryChip Component

**File**: `app/src/main/java/com/example/medigo_project/ui/components/CategoryChip.kt`

## Parameters
- `categoryName: String`
- `isSelected: Boolean`
- `onSelect: () -> Unit`
- `modifier: Modifier = Modifier`

## Behavior
- Wraps Material 3 `FilterChip` with a `20.dp` rounded pill shape.
- Uses `PrimaryTeal` container with white label text when `isSelected` is `true`, and `#E2E8F0` container with `#334155` text when unselected.
