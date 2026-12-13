package com.example.techstore.ui.screens.product

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun ProductRoute(onBack: () -> Unit, model: ProductViewModel = viewModel()) {
    ProductScreen(
        product = model.product,
        quantity = model.quantity,
        total = model.total,
        isFavorite = model.isFavorite,
        onPlus = model::increase,
        onMinus = model::decrease,
        onFavorite = model::toggleFavorite,
        onBack = onBack
    )
}
