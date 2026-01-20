package com.example.finals

import java.io.Serializable

data class StoreItem(
    val category: String = "",
    val name: String = "",
    val price: Double = 0.0,
    val imageUrl: String = "",
    var quantity: Int = 0
) : Serializable

data class StoreData(
    val name: String = "",
    val score: Int = 0,
    val time: String = "",
    val fee: Double = 0.0,
    val imageUrl: String = "",
    val items: Map<String, Any> = emptyMap(),
    var categoryNode: String = "" // აი ეს დავამატეთ
) : Serializable

data class Order(
    val items: List<StoreItem> = listOf(),
    val totalPrice: Double = 0.0,
    val timestamp: Long = System.currentTimeMillis()
) : Serializable