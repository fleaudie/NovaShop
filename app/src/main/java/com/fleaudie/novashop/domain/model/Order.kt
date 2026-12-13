package com.fleaudie.novashop.domain.model

data class OrderReceipt(val id: String, val total: Long, val count: Int, val delivery: DeliveryMethod)
class OrderValidationException(message: String): Exception(message)
