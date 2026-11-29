package com.example.medigo_project.viewmodel

import androidx.lifecycle.ViewModel
import com.example.medigo_project.data.model.CartItem
import com.example.medigo_project.data.model.Medicine
import com.example.medigo_project.data.repository.CartRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class CartViewModel(private val cartRepository: CartRepository = CartRepository()) : ViewModel() {
    val cartItems: StateFlow<List<CartItem>> = cartRepository.cartItems

    fun addToCart(medicine: Medicine, quantity: Int = 1) {
        cartRepository.addToCart(medicine, quantity)
    }

    fun updateQuantity(medicineId: String, newQuantity: Int) {
        cartRepository.updateQuantity(medicineId, newQuantity)
    }

    fun removeFromCart(medicineId: String) {
        cartRepository.removeFromCart(medicineId)
    }

    fun clearCart() {
        cartRepository.clearCart()
    }

    fun getTotalAmount(): Double {
        return cartRepository.getTotalAmount()
    }
}
