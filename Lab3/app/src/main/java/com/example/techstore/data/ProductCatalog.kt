package com.example.techstore.data

import com.example.techstore.model.Product

object ProductCatalog {
    val products = listOf(
        Product(1, "Ноутбук", 50_000, "Экран 14″, 16 ГБ оперативной памяти и SSD на 512 ГБ."),
        Product(2, "Смартфон", 30_000, "OLED-экран 6,4″, камера 50 Мп и 128 ГБ памяти."),
        Product(3, "Наушники", 5_000, "Беспроводные, с шумоподавлением. До 30 часов музыки.")
    )

    fun findById(id: Int): Product? = products.find { it.id == id }
}
