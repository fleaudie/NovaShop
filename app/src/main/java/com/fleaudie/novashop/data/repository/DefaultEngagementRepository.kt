package com.fleaudie.novashop.data.repository
import androidx.room.withTransaction
import com.fleaudie.novashop.data.local.*
import com.fleaudie.novashop.domain.model.Product
import com.fleaudie.novashop.domain.repository.EngagementRepository
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton
@Singleton class DefaultEngagementRepository @Inject constructor(private val db: ProductDatabase): EngagementRepository {
    private val dao get() = db.engagement()
    private fun EngagementEntity.product() = Product(id,title,category,price,rating,thumbnail,discountPercentage)
    private fun Product.row(kind: String) = EngagementEntity(kind,id,title,category,price,rating,thumbnail,discountPercentage,System.currentTimeMillis())
    override fun favorites() = dao.observeWithCatalog("favorite").map { rows -> rows.map { it.product() } }
    override fun recent() = dao.observeWithCatalog("recent").map { rows -> rows.map { it.product() } }
    override suspend fun toggle(product: Product) = db.withTransaction {
        if (dao.exists("favorite", product.id)) dao.remove("favorite", product.id) else dao.insert(product.row("favorite"))
    }
    override suspend fun viewed(product: Product) = db.withTransaction { dao.insert(product.row("recent")); dao.trimRecent() }
}
