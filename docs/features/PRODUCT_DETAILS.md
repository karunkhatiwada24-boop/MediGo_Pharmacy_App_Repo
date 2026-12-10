# Product Details Feature

Implemented in `ProductDetailScreen.kt` and navigated via `Routes.PRODUCT_DETAIL` (`"product_detail/{medicineId}"`).

## Displayed Information
- Full-width product image via Coil `AsyncImage` (`medicine.imageUrl`).
- `"Prescription Required (Rx)"` badge when `medicine.isPrescriptionRequired` is `true`.
- `medicine.name`, `medicine.genericName`, `medicine.rating`, and `medicine.manufacturer`.
- `medicine.description` and `medicine.dosage` instructions.

## Quantity & Add to Cart
- Users adjust `quantity` (minimum `1`) in the detail screen.
- Sticky bottom bar shows `(medicine.discountPrice ?: medicine.price) * quantity`.
- Tapping `"Add to Cart"` calls `cartViewModel.addToCart(medicine, quantity)` and navigates to `Routes.CART`.
