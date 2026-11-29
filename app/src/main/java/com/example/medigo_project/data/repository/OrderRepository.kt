package com.example.medigo_project.data.repository

import com.example.medigo_project.data.model.CartItem
import com.example.medigo_project.data.model.Order
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.UUID

class OrderRepository {
    private val _orders = MutableStateFlow<List<Order>>(emptyList())
    val orders: StateFlow<List<Order>> = _orders.asStateFlow()

    private val firestore: FirebaseFirestore? = runCatching { FirebaseFirestore.getInstance() }.getOrNull()

    fun placeOrder(
        userId: String,
        items: List<CartItem>,
        totalAmount: Double,
        deliveryAddress: String,
        paymentMethod: String,
        onResult: (Boolean, String?) -> Unit
    ) {
        if (items.isEmpty()) {
            onResult(false, "Cart is empty.")
            return
        }
        if (deliveryAddress.isBlank()) {
            onResult(false, "Please provide a valid delivery address.")
            return
        }

        val orderId = "ORD-" + UUID.randomUUID().toString().take(8).uppercase()
        val newOrder = Order(
            orderId = orderId,
            userId = userId,
            items = items,
            totalAmount = totalAmount,
            deliveryAddress = deliveryAddress,
            paymentMethod = paymentMethod,
            status = "Processing",
            timestamp = System.currentTimeMillis()
        )

        if (firestore != null) {
            firestore.collection("orders").document(orderId).set(newOrder)
                .addOnSuccessListener {
                    val currentList = _orders.value.toMutableList()
                    currentList.add(0, newOrder)
                    _orders.value = currentList
                    onResult(true, null)
                }
                .addOnFailureListener { exc ->
                    onResult(false, exc.localizedMessage ?: "Failed to place order.")
                }
        } else {
            val currentList = _orders.value.toMutableList()
            currentList.add(0, newOrder)
            _orders.value = currentList
            onResult(true, null)
        }
    }

    fun fetchOrders(userId: String) {
        if (firestore != null) {
            firestore.collection("orders")
                .whereEqualTo("userId", userId)
                .get()
                .addOnSuccessListener { snapshot ->
                    if (snapshot != null) {
                        val fetchedList = snapshot.documents.mapNotNull { it.toObject(Order::class.java) }
                        _orders.value = fetchedList.sortedByDescending { it.timestamp }
                    }
                }
        }
    }
}
