# ProductRepository

**File**: `app/src/main/java/com/example/medigo_project/data/repository/ProductRepository.kt`

## State
- `medicines: StateFlow<List<Medicine>>` — initialized with `SampleData.medicines`.
- `categories: StateFlow<List<Category>>` — initialized with `SampleData.categories`.

## Methods & Behavior
- **`fetchMedicinesFromFirestore()`**: Runs during `init`, queries Firestore's `medicines` collection, and replaces `_medicines` if non-empty documents are returned.
- **`getMedicineById(id: String): Medicine?`**: Finds a medicine by exact `id` match.
- **`searchMedicines(query: String, categoryName: String? = null): List<Medicine>`**: Filters medicines case-insensitively across `name`, `genericName`, and `category`, combined with optional `categoryName` matching (`"All"` or `null`/blank returns all categories).
