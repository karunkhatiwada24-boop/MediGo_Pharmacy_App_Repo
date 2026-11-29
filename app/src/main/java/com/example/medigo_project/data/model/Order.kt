package com.example.medigo_project.data.model

data class Order(
    val orderId: String = "",
    val userId: String = "",
    val items: List<CartItem> = emptyList(),
    val totalAmount: Double = 0.0,
    val deliveryAddress: String = "",
    val paymentMethod: String = "Cash on Delivery",
    val status: String = "Pending",
    val timestamp: Long = System.currentTimeMillis()
)
