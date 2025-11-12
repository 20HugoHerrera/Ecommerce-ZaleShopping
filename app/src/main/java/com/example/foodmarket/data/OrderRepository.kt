package com.example.foodmarket.data

import com.example.foodmarket.ui.home.Product
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import java.util.*

class OrderRepository {

    private val firestore = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()

    suspend fun saveOrder(products: List<Product>, total: Double): Boolean {
        val user = auth.currentUser ?: return false

        val orderData = hashMapOf(
            "userId" to user.uid,
            "userEmail" to user.email,
            "total" to total,
            "date" to Date(),
            "products" to products.map {
                mapOf(
                    "id" to it.id,
                    "nombre" to it.nombre,
                    "precio" to it.precio,
                    "cantidad" to 1 // puedes ajustar esto si manejas cantidades
                )
            }
        )

        return try {
            firestore.collection("orders")
                .add(orderData)
                .await()
            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }
}
