package com.fleaudie.novashop.feature.home

data class HomeUiState(val category: String = "All", val query: String = "", val saved: Set<String> = emptySet()) {
 val products: List<PreviewProduct> get() = previewProducts.filter { (category == "All" || it.category == category) && it.name.contains(query, ignoreCase = true) }
}
