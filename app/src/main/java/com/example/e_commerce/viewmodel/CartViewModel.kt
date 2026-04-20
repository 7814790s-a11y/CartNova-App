package com.example.e_commerce.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.e_commerce.data.AppDatabase
import com.example.e_commerce.model.CartEntity
import com.example.e_commerce.model.Product
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CartViewModel(application: Application) : AndroidViewModel(application) {
    private val cartDao = AppDatabase.getDatabase(application).cartDao()
    
    val cartItems: StateFlow<List<CartEntity>> = cartDao.getAllCartItems()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun addToCart(product: Product) {
        viewModelScope.launch {
            val existingItem = cartItems.value.find { it.id == product.id }
            if (existingItem != null) {
                cartDao.updateCartItem(existingItem.copy(quantity = existingItem.quantity + 1))
            } else {
                cartDao.addToCart(CartEntity(product.id, product.name, product.price, product.imageUrl, 1))
            }
        }
    }

    fun updateQuantity(item: CartEntity, newQuantity: Int) {
        viewModelScope.launch {
            if (newQuantity > 0) {
                cartDao.updateCartItem(item.copy(quantity = newQuantity))
            } else {
                cartDao.removeFromCart(item)
            }
        }
    }

    fun removeFromCart(item: CartEntity) {
        viewModelScope.launch {
            cartDao.removeFromCart(item)
        }
    }

    fun clearCart() {
        viewModelScope.launch {
            cartDao.clearCart()
        }
    }
}
