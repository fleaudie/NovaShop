package com.fleaudie.novashop.feature.productdetail
sealed interface ProductDetailAction { data object Retry : ProductDetailAction; data class Toggle(val product: com.fleaudie.novashop.domain.model.Product) : ProductDetailAction }
