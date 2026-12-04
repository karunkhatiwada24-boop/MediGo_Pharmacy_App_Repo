# Product Detail Screen

**File**: `app/src/main/java/com/example/medigo_project/ui/screens/home/ProductDetailScreen.kt`
**Route**: `Routes.PRODUCT_DETAIL` (`"product_detail/{medicineId}"`)

## Parameters
- `medicine: Medicine`
- `cartViewModel: CartViewModel`
- `onNavigateBack: () -> Unit`
- `onNavigateToCart: () -> Unit`

## UI Elements & Behavior
- Top app bar (`"Medicine Details"`) with back navigation.
- Product image banner (`Coil` `AsyncImage`) with a `"Prescription Required (Rx)"` badge when `medicine.isPrescriptionRequired` is `true`.
- Displays medicine name, generic name, rating, manufacturer, description, and recommended dosage.
- Quantity selector initialized to `1` and a sticky bottom bar showing computed total price (`(discountPrice ?: price) * quantity`).
- `"Add to Cart"` button calls `cartViewModel.addToCart(medicine, quantity)` and navigates to `CartScreen`.
