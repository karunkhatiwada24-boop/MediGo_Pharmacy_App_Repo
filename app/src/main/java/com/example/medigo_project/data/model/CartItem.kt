package com.example.medigo_project.data.model

data class CartItem(
    val medicine: Medicine = Medicine(),
    val quantity: Int = 1
) {
    val totalPrice: Double
        get() = (medicine.discountPrice ?: medicine.price) * quantity
}
