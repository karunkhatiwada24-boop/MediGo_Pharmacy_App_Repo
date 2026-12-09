# Medicine Browsing & Search

Medicine browsing is powered by `HomeScreen`, `ProductViewModel`, and `ProductRepository`.

## Search Filtering
`ProductRepository.searchMedicines(query, categoryName)` filters `medicines` case-insensitively when:
- `query` is blank, OR matches `medicine.name`, `medicine.genericName`, or `medicine.category`.
- `categoryName` is null/blank, equals `"All"`, OR matches `medicine.category`.

## Category Selection
`HomeScreen` renders a horizontal `LazyRow` of `CategoryChip` items starting with `"All"`, followed by all entries from `ProductViewModel.categories`. Selecting a chip updates `selectedCategory` and recomputes `filteredMedicines`.
