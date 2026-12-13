package com.fleaudie.novashop.domain.model

data class OrderReceipt(val id: String, val total: Long, val count: Int, val delivery: DeliveryMethod)
enum class OrderStatus { Confirmed, Cancelled }
data class OrderLine(val productId: Int, val title: String, val thumbnail: String, val quantity: Int, val unitCents: Long, val discount: Long)
data class OrderRecord(val id: String, val createdAt: Long, val address: DeliveryAddress, val delivery: String, val payment: String, val promo: String, val subtotal: Long, val discount: Long, val promoDiscount: Long, val shipping: Long, val total: Long, val status: OrderStatus, val items: List<OrderLine>)
class OrderValidationException(message: String): Exception(message)
