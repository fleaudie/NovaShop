package com.fleaudie.novashop.domain.model

data class Product(val id: Int, val title: String, val category: String, val price: Double, val rating: Double, val thumbnail: String, val discountPercentage: Double)
