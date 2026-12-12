# Category: Personal Care

Defined in `SampleData.kt` (`Category(id = "6", name = "Personal Care", iconName = "clean_hands")`).

## Catalog Behavior
- Appears as a selectable `CategoryChip` in `HomeScreen` alongside the other categories.
- Currently has no bundled sample items in `SampleData.medicines`; selecting it filters for medicines whose `category` equals `"Personal Care"` (populated via Firestore `medicines` collection).
