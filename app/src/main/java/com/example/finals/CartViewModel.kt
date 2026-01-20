package com.example.finals

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.firebase.database.FirebaseDatabase

data class CartItem(val name: String = "", val price: String = "0.00 ₾")

class CartViewModel : ViewModel() {
    private val _cart = MutableLiveData<MutableList<CartItem>>(mutableListOf())
    val cart: LiveData<MutableList<CartItem>> = _cart

    fun addToCart(item: CartItem) {
        val currentList = _cart.value ?: mutableListOf()
        currentList.add(item)
        _cart.value = currentList
    }

    fun clearCart() {
        _cart.value = mutableListOf()
    }

    fun checkout(total: String) {
        val database = FirebaseDatabase.getInstance().getReference("orders")
        val orderData = mapOf(
            "items" to _cart.value,
            "total" to total,
            "timestamp" to System.currentTimeMillis()
        )
        database.push().setValue(orderData)
        clearCart()
    }
}