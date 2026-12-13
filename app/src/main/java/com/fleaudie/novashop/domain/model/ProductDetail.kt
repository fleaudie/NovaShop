package com.fleaudie.novashop.domain.model

data class ProductDetail(val product: Product, val description: String, val brand: String?, val images: List<String>, val stock: Int, val shipping: String, val warranty: String, val returns: String, val reviews: List<ProductReview>)
data class ProductReview(val name: String, val rating: Int, val comment: String)
