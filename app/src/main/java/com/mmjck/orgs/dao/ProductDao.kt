package com.mmjck.orgs.dao

import com.mmjck.orgs.model.Product
import java.math.BigDecimal

class ProductDao {
    fun add(p: Product) {
        products.add(p)
    }

    fun getAll(): List<Product> {
        return products.toList()
    }

    companion object {
        private val products = mutableListOf<Product>(
            Product(
                name = "Salada de frutas",
                description = "laranja, maças e uvas",
                value = BigDecimal("10.00"),
                url = ""
            )
        )
    }
}