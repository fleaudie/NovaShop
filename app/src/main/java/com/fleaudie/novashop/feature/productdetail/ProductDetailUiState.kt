package com.fleaudie.novashop.feature.productdetail
import com.fleaudie.novashop.domain.model.ProductDetail

data class ProductDetailUiState(val detail: ProductDetail? = null, val loading: Boolean = true, val error: Boolean = false, val saved: Set<Int> = emptySet(), val related: List<com.fleaudie.novashop.domain.model.Product> = emptyList(), val engagementError: Boolean = false, val bagBusy: Boolean = false, val bagMessage: String? = null)
