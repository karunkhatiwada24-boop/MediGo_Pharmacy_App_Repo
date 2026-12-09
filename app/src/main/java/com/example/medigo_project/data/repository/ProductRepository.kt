package com.example.medigo_project.data.repository

import com.example.medigo_project.data.model.Category
import com.example.medigo_project.data.model.Medicine
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ProductRepository {
    private val _medicines = MutableStateFlow<List<Medicine>>(SampleData.medicines)
    val medicines: StateFlow<List<Medicine>> = _medicines.asStateFlow()

    private val _categories = MutableStateFlow<List<Category>>(SampleData.categories)
    val categories: StateFlow<List<Category>> = _categories.asStateFlow()

    private val firestore: FirebaseFirestore? = runCatching { FirebaseFirestore.getInstance() }.getOrNull()

    init {
        fetchMedicinesFromFirestore()
    }

    private fun fetchMedicinesFromFirestore() {
        firestore?.collection("medicines")?.get()
            ?.addOnSuccessListener { snapshot ->
                if (snapshot != null && !snapshot.isEmpty) {
                    val list = snapshot.documents.mapNotNull { it.toObject(Medicine::class.java) }
                    if (list.isNotEmpty()) {
                        _medicines.value = list
                    }
                }
            }
    }

    fun getMedicineById(id: String): Medicine? {
        return _medicines.value.find { it.id == id }
    }

    fun searchMedicines(query: String, categoryName: String? = null): List<Medicine> {
        return _medicines.value.filter { medicine ->
            val matchesQuery = query.isBlank() ||
                    medicine.name.contains(query, ignoreCase = true) ||
                    medicine.genericName.contains(query, ignoreCase = true) ||
                    medicine.category.contains(query, ignoreCase = true)

            val matchesCategory = categoryName.isNullOrBlank() ||
                    categoryName.equals("All", ignoreCase = true) ||
                    medicine.category.equals(categoryName, ignoreCase = true)

            matchesQuery && matchesCategory
        }
    }
}
