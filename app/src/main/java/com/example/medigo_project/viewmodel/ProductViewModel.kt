package com.example.medigo_project.viewmodel

import androidx.lifecycle.ViewModel
import com.example.medigo_project.data.model.Category
import com.example.medigo_project.data.model.Medicine
import com.example.medigo_project.data.repository.ProductRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ProductViewModel(private val productRepository: ProductRepository = ProductRepository()) : ViewModel() {
    val categories: StateFlow<List<Category>> = productRepository.categories

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedCategory = MutableStateFlow("All")
    val selectedCategory: StateFlow<String> = _selectedCategory.asStateFlow()

    private val _filteredMedicines = MutableStateFlow<List<Medicine>>(productRepository.medicines.value)
    val filteredMedicines: StateFlow<List<Medicine>> = _filteredMedicines.asStateFlow()

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
        updateFilter()
    }

    fun onCategorySelect(categoryName: String) {
        _selectedCategory.value = categoryName
        updateFilter()
    }

    private fun updateFilter() {
        _filteredMedicines.value = productRepository.searchMedicines(
            query = _searchQuery.value,
            categoryName = _selectedCategory.value
        )
    }

    fun getMedicineById(id: String): Medicine? {
        return productRepository.getMedicineById(id)
    }
}
