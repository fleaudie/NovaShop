package com.fleaudie.novashop.feature.discovery
import com.fleaudie.novashop.domain.model.Product

enum class ProductSort(val label: String) { Recommended("Recommended"), PriceLow("Price: low to high"), PriceHigh("Price: high to low"), Rating("Top rated") }
data class DiscoveryUiState(
    val all: List<Product> = emptyList(), val query: String = "", val category: String = "", val sort: ProductSort = ProductSort.Recommended,
    val limit: Int = 20, val loading: Boolean = true, val error: Boolean = false, val saved: Set<Int> = emptySet(), val recent: List<Product> = emptyList(), val engagementError: Boolean = false
) {
    val categories by lazy { all.map { it.category }.distinct().sorted() }
    val matches by lazy { all.filter { (category.isEmpty() || it.category == category) && it.title.contains(query.trim(), true) }.let { products ->
        when(sort) { ProductSort.Recommended -> products; ProductSort.PriceLow -> products.sortedBy { it.price }; ProductSort.PriceHigh -> products.sortedByDescending { it.price }; ProductSort.Rating -> products.sortedByDescending { it.rating } }
    }
    }
    val visible by lazy { matches.take(limit) }
}
fun String.categoryLabel() = replace('-', ' ').replaceFirstChar { it.uppercase() }
