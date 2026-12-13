package com.fleaudie.novashop.domain.repository
import com.fleaudie.novashop.domain.model.*
interface OrderRepository {
    fun observe(): kotlinx.coroutines.flow.Flow<List<OrderRecord>>
    suspend fun cancel(id: String)
    suspend fun reorder(order: OrderRecord)
    suspend fun place(items: List<BagItem>, address: DeliveryAddress, delivery: DeliveryMethod, payment: DemoPayment, promo: Boolean): OrderReceipt
}
