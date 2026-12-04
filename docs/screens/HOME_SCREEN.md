# Home Screen

**File**: `app/src/main/java/com/example/medigo_project/ui/screens/home/HomeScreen.kt`
**Route**: `Routes.HOME` (`"home"`)

## Parameters
- `productViewModel: ProductViewModel`
- `cartViewModel: CartViewModel`
- `authViewModel: AuthViewModel`
- `onMedicineClick: (Medicine) -> Unit`
- `onCartClick: () -> Unit`

## UI Elements & Behavior
- Top bar showing the MediGo greeting (`"Hello, <fullName>"` or `"Guest"`) and a cart action icon with an item count badge.
- Search field calling `productViewModel.onSearchQueryChange(query)` for live filtering across medicine name, generic name, and category.
- Promotional banner (`"Express Medicine Delivery"`).
- Horizontal `LazyRow` of `CategoryChip` items starting with `"All"` followed by `productViewModel.categories`.
- Product grid rendering `MedicineCard` items for `productViewModel.filteredMedicines`, or an empty-state message when no matches exist.
