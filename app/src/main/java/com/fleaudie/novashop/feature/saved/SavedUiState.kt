package com.fleaudie.novashop.feature.saved
import com.fleaudie.novashop.domain.model.Product
data class SavedUiState(val products: List<Product> = emptyList(), val loading: Boolean = true, val error: Boolean = false)
