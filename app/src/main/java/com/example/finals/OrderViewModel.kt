package com.example.finals

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class OrderViewModel : ViewModel() {


    private val _orderHistory = MutableLiveData<List<Order>>(emptyList())
    val orderHistory: LiveData<List<Order>> get() = _orderHistory

    private val _cartItems = MutableLiveData<MutableList<StoreItem>>(mutableListOf())
    val cartItems: LiveData<MutableList<StoreItem>> get() = _cartItems

    private val database = FirebaseDatabase.getInstance().getReference("orders")

    init {
        fetchOrdersFromFirebase()
    }

    private fun fetchOrdersFromFirebase() {
        database.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val list = mutableListOf<Order>()
                for (orderSnapshot in snapshot.children) {
                    val order = orderSnapshot.getValue(Order::class.java)
                    if (order != null) list.add(order)
                }

                _orderHistory.value = list.reversed()
            }
            override fun onCancelled(error: DatabaseError) {}
        })
    }

    fun updateItem(item: StoreItem, quantity: Int) {
        val currentItems = _cartItems.value ?: mutableListOf()
        val existingItem = currentItems.find { it.name == item.name }
        if (existingItem != null) {
            if (quantity > 0) existingItem.quantity = quantity
            else currentItems.remove(existingItem)
        } else if (quantity > 0) {
            item.quantity = quantity
            currentItems.add(item)
        }
        _cartItems.value = currentItems
    }

    fun completeOrder() {
        val currentCart = _cartItems.value ?: return
        if (currentCart.isEmpty()) return

        val totalPrice = currentCart.sumOf { it.price * it.quantity }
        val newOrder = Order(
            items = currentCart.toList(),
            totalPrice = totalPrice,
            timestamp = System.currentTimeMillis()
        )

        database.push().setValue(newOrder).addOnSuccessListener {
            _cartItems.value = mutableListOf()
        }
    }
}