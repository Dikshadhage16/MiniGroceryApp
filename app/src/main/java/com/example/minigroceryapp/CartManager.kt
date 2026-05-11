package com.example.minigroceryapp

object CartManager {

    val cartItems = mutableListOf<Product>()

    fun addToCart(product: Product) {

        val existingProduct = cartItems.find {

            it.name == product.name
        }

        if (existingProduct != null) {

            existingProduct.quantity++

        } else {

            cartItems.add(
                Product(
                    product.name,
                    product.price,
                    product.image,
                    1
                )
            )
        }
    }
}