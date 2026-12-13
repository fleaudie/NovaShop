package com.fleaudie.novashop.data.repository
import androidx.room.withTransaction
import com.fleaudie.novashop.data.local.*
import com.fleaudie.novashop.domain.model.*
import com.fleaudie.novashop.domain.repository.BagRepository
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import kotlin.math.roundToLong
class DefaultBagRepository @Inject constructor(private val db: ProductDatabase): BagRepository {
    private val dao = db.bag()
    override fun observe() = dao.observe().map { rows -> rows.map { BagItem(it.id, it.title, it.thumbnail, it.unitCents, it.discountPercent, it.stock, it.quantity) } }
    override suspend fun add(detail: ProductDetail) = db.withTransaction {
        val p = detail.product
        val quantity = (dao.get(p.id)?.quantity ?: 0) + 1
        require(quantity <= detail.stock) { "Available stock limit reached." }
        dao.save(BagEntity(p.id, p.title, p.thumbnail, (p.price * 100).roundToLong(), p.discountPercentage, detail.stock, quantity))
    }
    override suspend fun change(id: Int, delta: Int) = db.withTransaction {
        val row = dao.get(id) ?: return@withTransaction
        val next = row.quantity + delta
        require(next >= 1 && (delta < 0 || next <= row.stock)) { "Available stock limit reached." }
        dao.save(row.copy(quantity = next))
    }
    override suspend fun remove(id: Int) = dao.remove(id)
}
