package com.example.medigo_project.data.repository

import com.example.medigo_project.data.model.CartItem
import com.example.medigo_project.data.model.Medicine
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class CartRepository {
    private val _cartItems = MutableStateFlow<List<CartItem>>(emptyList())
    val cartItems: StateFlow<List<CartItem>> = _cartItems.asStateFlow()

    fun addToCart(medicine: Medicine, quantity: Int = 1) {
        val currentList = _cartItems.value.toMutableList()
        val existingIndex = currentList.indexOfFirst { it.medicine.id == medicine.id }

        if (existingIndex >= 0) {
            val existingItem = currentList[existingIndex]
            currentList[existingIndex] = existingItem.copy(quantity = existingItem.quantity + quantity)
        } else {
            currentList.add(CartItem(medicine = medicine, quantity = quantity))
        }
        _cartItems.value = currentList
    }

    fun updateQuantity(medicineId: String, newQuantity: Int) {
        if (newQuantity <= 0) {
            removeFromCart(medicineId)
            return
        }
        val currentList = _cartItems.value.toMutableList()
        val existingIndex = currentList.indexOfFirst { it.medicine.id == medicineId }
        if (existingIndex >= 0) {
            currentList[existingIndex] = currentList[existingIndex].copy(quantity = newQuantity)
            _cartItems.value = currentList
        }
    }

    fun removeFromCart(medicineId: String) {
        val currentList = _cartItems.value.filterNot { it.medicine.id == medicineId }
        _cartItems.value = currentList
    }

    fun clearCart() {
        _cartItems.value = emptyList()
    }

    fun getTotalAmount(): Double {
        return _cartItems.value.sumOf { it.totalPrice }
    }
}
