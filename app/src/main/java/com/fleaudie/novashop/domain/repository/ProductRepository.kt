package com.fleaudie.novashop.domain.repository
import com.fleaudie.novashop.domain.model.Product
import kotlinx.coroutines.flow.Flow

interface ProductRepository {
    fun observeProducts(): Flow<List<Product>>
    suspend fun cachedDetail(id: Int): com.fleaudie.novashop.domain.model.ProductDetail?
    suspend fun refreshDetail(id: Int): com.fleaudie.novashop.domain.model.ProductDetail
    suspend fun refresh()
}
