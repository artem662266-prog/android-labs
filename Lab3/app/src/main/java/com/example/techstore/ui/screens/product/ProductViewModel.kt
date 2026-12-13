package com.example.techstore.ui.screens.product

import androidx.compose.runtime.*
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.navigation.toRoute
import com.example.techstore.data.ProductCatalog
import com.example.techstore.navigation.ProductDetails

class ProductViewModel(handle: SavedStateHandle) : ViewModel() {
    val product = ProductCatalog.findById(handle.toRoute<ProductDetails>().productId)

    var quantity by mutableIntStateOf(1)
        private set
    var isFavorite by mutableStateOf(false)
        private set

    val total: Long
        get() = (product?.price ?: 0).toLong() * quantity

    fun increase() {
        if (quantity < Int.MAX_VALUE) quantity++
    }

    fun decrease() {
        if (quantity > 1) quantity--
    }

    fun toggleFavorite() {
        isFavorite = !isFavorite
    }
}
