package com.example.techstore

import com.example.techstore.data.ProductCatalog
import com.example.techstore.ui.components.rubles
import org.junit.Assert.*
import org.junit.Test

class CatalogTest {
    @Test fun lookup() {
        val items = ProductCatalog.products
        assertTrue(items.size >= 3)
        assertEquals(items.size, items.map { it.id }.distinct().size)
        for (item in items) {
            assertEquals(item, ProductCatalog.findById(item.id))
            assertTrue(item.description.isNotBlank())
        }
        assertNull(ProductCatalog.findById(-1))
    }

    @Test fun priceFormat() {
        assertEquals("50 000 ₽", rubles(50000))
        assertEquals("3 000 000 000 ₽", rubles(3000000000L))
    }
}
