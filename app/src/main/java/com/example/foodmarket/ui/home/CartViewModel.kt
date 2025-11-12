package com.example.foodmarket.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.*

data class CartItem(
    val product: Product,
    var quantity: Int
)

class CartViewModel : ViewModel() {
    private val _cartItems = MutableStateFlow<List<CartItem>>(emptyList())
    val cartItems: StateFlow<List<CartItem>> = _cartItems

    private val db = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()

    val totalPrice: Double
        get() = _cartItems.value.sumOf { it.product.precio * it.quantity }

    fun addToCart(product: Product) {
        _cartItems.update { currentList ->
            val existing = currentList.find { it.product.id == product.id }
            if (existing != null) {
                currentList.map {
                    if (it.product.id == product.id) it.copy(quantity = it.quantity + 1)
                    else it
                }
            } else {
                currentList + CartItem(product, 1)
            }
        }
    }

    fun removeFromCart(product: Product) {
        _cartItems.update { currentList ->
            currentList.mapNotNull {
                when {
                    it.product.id == product.id && it.quantity > 1 -> it.copy(quantity = it.quantity - 1)
                    it.product.id == product.id -> null
                    else -> it
                }
            }
        }
    }

    fun clearCart() {
        _cartItems.value = emptyList()
    }

    fun confirmPurchase(onSuccess: () -> Unit, onError: (String) -> Unit) {
        val user = auth.currentUser
        val cartList = _cartItems.value

        if (user == null) {
            onError("Debes iniciar sesión para comprar.")
            return
        }

        if (cartList.isEmpty()) {
            onError("El carrito está vacío.")
            return
        }

        val order = hashMapOf(
            "userId" to user.uid,
            "timestamp" to Date(),
            "total" to totalPrice,
            "items" to cartList.map {
                mapOf(
                    "id" to it.product.id,
                    "nombre" to it.product.nombre,
                    "precio" to it.product.precio,
                    "cantidad" to it.quantity
                )
            }
        )

        viewModelScope.launch {
            db.collection("pedidos")
                .add(order)
                .addOnSuccessListener {
                    clearCart()
                    onSuccess()
                }
                .addOnFailureListener { e ->
                    onError(e.localizedMessage ?: "Error al guardar pedido.")
                }
        }
    }
}
