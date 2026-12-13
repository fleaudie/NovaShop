package com.fleaudie.novashop.domain.repository
import com.fleaudie.novashop.domain.model.*
interface OrderRepository {
    suspend fun place(items: List<BagItem>, address: DeliveryAddress, delivery: DeliveryMethod, payment: DemoPayment, promo: Boolean): OrderReceipt
}
