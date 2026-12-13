package com.fleaudie.novashop.domain.repository
import com.fleaudie.novashop.domain.model.Product
import kotlinx.coroutines.flow.Flow
interface EngagementRepository {
    fun favorites(): Flow<List<Product>>
    fun recent(): Flow<List<Product>>
    suspend fun toggle(product: Product)
    suspend fun viewed(product: Product)
}
