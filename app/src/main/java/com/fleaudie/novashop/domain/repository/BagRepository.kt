package com.fleaudie.novashop.domain.repository
import com.fleaudie.novashop.domain.model.*
import kotlinx.coroutines.flow.Flow
interface BagRepository {
    fun observe(): Flow<List<BagItem>>
    suspend fun add(detail: ProductDetail)
    suspend fun change(id: Int, delta: Int)
    suspend fun remove(id: Int)
}
