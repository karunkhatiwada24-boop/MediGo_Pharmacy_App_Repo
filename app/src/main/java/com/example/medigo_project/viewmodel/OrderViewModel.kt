package com.example.medigo_project.viewmodel

import androidx.lifecycle.ViewModel
import com.example.medigo_project.data.model.CartItem
import com.example.medigo_project.data.model.Order
import com.example.medigo_project.data.repository.OrderRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class OrderViewModel(private val orderRepository: OrderRepository = OrderRepository()) : ViewModel() {
    val orders: StateFlow<List<Order>> = orderRepository.orders

    private val _isPlacingOrder = MutableStateFlow(false)
    val isPlacingOrder: StateFlow<Boolean> = _isPlacingOrder.asStateFlow()

    private val _orderError = MutableStateFlow<String?>(null)
    val orderError: StateFlow<String?> = _orderError.asStateFlow()

    fun placeOrder(
        userId: String,
        items: List<CartItem>,
        totalAmount: Double,
        deliveryAddress: String,
        paymentMethod: String,
        onSuccess: (Order) -> Unit
    ) {
        _isPlacingOrder.value = true
        _orderError.value = null

        orderRepository.placeOrder(
            userId = userId,
            items = items,
            totalAmount = totalAmount,
            deliveryAddress = deliveryAddress,
            paymentMethod = paymentMethod
        ) { success, error ->
            _isPlacingOrder.value = false
            if (success) {
                val createdOrder = orderRepository.orders.value.firstOrNull() ?: Order()
                onSuccess(createdOrder)
            } else {
                _orderError.value = error
            }
        }
    }

    fun fetchOrders(userId: String) {
        orderRepository.fetchOrders(userId)
    }

    fun clearError() {
        _orderError.value = null
    }
}
