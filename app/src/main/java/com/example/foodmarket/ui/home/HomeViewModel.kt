package com.example.foodmarket.ui.home

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class HomeViewModel : ViewModel() {

    private val _products = MutableStateFlow<List<Product>>(emptyList())
    val products: StateFlow<List<Product>> = _products

    init {
        _products.value = listOf(
            Product("1", "Hamburguesa Clásica", "Jugosa carne con queso y lechuga", "https://yourcdn.com/images/hamburguesa_clasica.jpg", 3.5),
            Product("2", "Pizza Pepperoni", "Rebanadas de pepperoni y queso fundido", "https://yourcdn.com/images/pizza_pepperoni.jpg", 5.0),
            Product("3", "Tacos al Pastor", "Auténticos tacos mexicanos con piña", "https://yourcdn.com/images/tacos_al_pastor.jpg", 2.2),
            Product("4", "Papas Fritas", "Crujientes con sal y salsa especial", "https://yourcdn.com/images/papas_fritas.jpg", 1.5),
            Product("5", "Hot Dog", "Con mostaza, mayonesa y cebolla", "https://yourcdn.com/images/hot_dog.jpg", 2.8),
            Product("6", "Alitas BBQ", "Salsa barbacoa y toque picante", "https://yourcdn.com/images/alitas_bbq.jpg", 4.2),
            Product("7", "Wrap de Pollo", "Pollo, tomate, lechuga y aderezo", "https://yourcdn.com/images/wrap_pollo.jpg", 3.0),
            Product("8", "Milkshake de Fresa", "Bebida dulce y cremosa", "https://yourcdn.com/images/milkshake_fresa.jpg", 2.5),

            // Productos adicionales
            Product("9", "Hamburguesa Doble", "Doble carne, queso cheddar y tocino", "https://yourcdn.com/images/hamburguesa_doble.jpg", 4.8),
            Product("10", "Pizza Hawaiana", "Con piña, jamón y extra queso", "https://yourcdn.com/images/pizza_hawaiana.jpg", 5.2),
            Product("11", "Tacos de Carne Asada", "Con guacamole, cebolla y cilantro", "https://yourcdn.com/images/tacos_carne_asada.jpg", 2.4),
            Product("12", "Aros de Cebolla", "Crujientes y dorados con salsa ranch", "https://yourcdn.com/images/aros_cebolla.jpg", 1.8),
            Product("13", "Ensalada César", "Con pollo, crutones y aderezo césar", "https://yourcdn.com/images/ensalada_cesar.jpg", 3.6),
            Product("14", "Smoothie de Mango", "Natural y refrescante", "https://yourcdn.com/images/smoothie_mango.jpg", 2.7),
            Product("15", "Nuggets de Pollo", "Porción de 6 piezas con salsa a elegir", "https://yourcdn.com/images/nuggets_pollo.jpg", 2.9),
            Product("16", "Café Latte", "Café espresso con leche vaporizada", "https://yourcdn.com/images/cafe_latte.jpg", 2.0)
        )


    }
}
