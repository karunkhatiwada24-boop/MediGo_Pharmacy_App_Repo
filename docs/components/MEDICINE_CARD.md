# MedicineCard Component

**File**: `app/src/main/java/com/example/medigo_project/ui/components/MedicineCard.kt`

## Parameters
- `medicine: Medicine`
- `onMedicineClick: () -> Unit`
- `onAddToCartClick: () -> Unit`
- `modifier: Modifier = Modifier`

## Behavior
- Renders a rounded `Card` clickable via `onMedicineClick`.
- Loads `medicine.imageUrl` using Coil's `AsyncImage` with `ContentScale.Crop`.
- Shows an `"Rx Required"` badge in `#E11D48` when `medicine.isPrescriptionRequired` is `true`.
- Displays `medicine.name`, `medicine.genericName`, star rating, effective price (`discountPrice ?: price`), strikethrough original price when discounted, and an add-to-cart `IconButton`.
