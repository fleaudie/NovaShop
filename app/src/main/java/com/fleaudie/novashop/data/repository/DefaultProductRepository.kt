package com.fleaudie.novashop.data.repository
import androidx.room.withTransaction
import com.fleaudie.novashop.data.local.*
import com.fleaudie.novashop.data.remote.ProductApi
import com.fleaudie.novashop.domain.model.Product
import com.fleaudie.novashop.domain.repository.ProductRepository
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import javax.inject.Inject
import javax.inject.Singleton

@Singleton class DefaultProductRepository @Inject constructor(private val api: ProductApi, private val db: ProductDatabase) : ProductRepository {
    private val json = kotlinx.serialization.json.Json { ignoreUnknownKeys = true }
    private fun com.fleaudie.novashop.data.remote.DetailDto.toDomain() = com.fleaudie.novashop.domain.model.ProductDetail(
        Product(id, title, category, price, rating, thumbnail, discountPercentage), description, brand,
        images.ifEmpty { listOf(thumbnail) }, stock, shippingInformation, warrantyInformation, returnPolicy,
        reviews.map { com.fleaudie.novashop.domain.model.ProductReview(it.reviewerName, it.rating, it.comment) }
    )
    override suspend fun cachedDetail(id: Int) = db.details().get(id)?.let { json.decodeFromString(com.fleaudie.novashop.data.remote.DetailDto.serializer(), it.payload).toDomain() }
    override suspend fun refreshDetail(id: Int): com.fleaudie.novashop.domain.model.ProductDetail {
        val detail = api.detail(id)
        check(detail.id == id)
        db.details().insert(ProductDetailEntity(id, json.encodeToString(com.fleaudie.novashop.data.remote.DetailDto.serializer(), detail)))
        return detail.toDomain()
    }
    private val mutex = Mutex()
    override fun observeProducts() = db.products().observe().map { rows -> rows.map { Product(it.id,it.title,it.category,it.price,it.rating,it.thumbnail,it.discountPercentage) } }
    override suspend fun refresh() = mutex.withLock {
        val rows = mutableListOf<ProductEntity>()
        var offset = 0
        do {
            val page = api.products(30, offset)
            check(page.skip == offset) { "Unexpected page offset" }
            check(page.products.isNotEmpty() || offset >= page.total) { "Incomplete catalog" }
            rows += page.products.map { ProductEntity(it.id,it.title,it.category,it.price,it.rating,it.thumbnail,it.discountPercentage) }
            offset += page.products.size
        } while (offset < page.total)
        db.withTransaction { db.products().clear(); db.products().insert(rows) }
    }
}
