package com.example.medigo_project.data.model

data class Medicine(
    val id: String = "",
    val name: String = "",
    val genericName: String = "",
    val category: String = "",
    val price: Double = 0.0,
    val discountPrice: Double? = null,
    val imageUrl: String = "",
    val description: String = "",
    val dosage: String = "",
    val manufacturer: String = "",
    val isPrescriptionRequired: Boolean = false,
    val stock: Int = 50,
    val rating: Double = 4.5
)

data class Category(
    val id: String = "",
    val name: String = "",
    val iconName: String = ""
)
