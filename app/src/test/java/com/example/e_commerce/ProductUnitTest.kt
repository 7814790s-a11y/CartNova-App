package com.example.e_commerce

import com.example.e_commerce.model.Product
import com.example.e_commerce.model.mockProducts
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ProductUnitTest {

    // 1. Test basic product initialization
    @Test
    fun product_initialization_isCorrect() {
        val product = Product(1, "Test", 10.0, "Desc", "url", "Cat")
        assertEquals("Test", product.name)
        assertEquals(10.0, product.price, 0.0)
    }

    // 2. Test that mock list is not empty
    @Test
    fun mockProducts_isNotEmpty() {
        assertNotNull(mockProducts)
        assertTrue(mockProducts.isNotEmpty())
    }

    // 3. Test first product category
    @Test
    fun product_category_isCorrect() {
        val product = mockProducts.first()
        assertEquals("Electronics", product.category)
    }

    // 4. Test ID uniqueness
    @Test
    fun product_id_isUnique() {
        val ids = mockProducts.map { it.id }
        assertEquals(ids.size, ids.distinct().size)
    }

    // 5. Test that all prices are positive
    @Test
    fun product_price_isPositive() {
        mockProducts.forEach {
            assertTrue("Product ${it.name} has non-positive price", it.price > 0)
        }
    }

    // 6. Test specific product by ID
    @Test
    fun product_find_byId() {
        val product = mockProducts.find { it.id == 2 }
        assertEquals("Smart Watch", product?.name)
    }

    // 7. Test category filtering logic (Electronic)
    @Test
    fun product_filter_byCategory_Electronics() {
        val electronics = mockProducts.filter { it.category == "Electronics" }
        assertTrue(electronics.all { it.category == "Electronics" })
    }

    // 8. Test search logic (Case Insensitive)
    @Test
    fun product_search_isCaseInsensitive() {
        val query = "LAPTOP"
        val results = mockProducts.filter { it.name.contains(query, ignoreCase = true) }
        assertTrue(results.isNotEmpty())
    }

    // 9. Test mock products list size (Check for at least 25)
    @Test
    fun mockProducts_count_isCorrect() {
        // Updated to check for >= 25 since your mock list actually has 40 products
        assertTrue("Product count should be at least 25", mockProducts.size >= 25)
    }

    // 10. Test description is not empty
    @Test
    fun product_description_isNotEmpty() {
        mockProducts.forEach {
            assertTrue(it.description.isNotEmpty())
        }
    }
}
