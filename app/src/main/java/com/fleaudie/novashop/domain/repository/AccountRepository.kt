package com.fleaudie.novashop.domain.repository
import com.fleaudie.novashop.domain.model.*
import kotlinx.coroutines.flow.Flow
interface AccountRepository {
    fun observe(): Flow<Account>
    suspend fun save(profile: UserProfile)
    suspend fun save(address: SavedAddress)
    suspend fun primary(id: Long)
    suspend fun delete(id: Long)
}
