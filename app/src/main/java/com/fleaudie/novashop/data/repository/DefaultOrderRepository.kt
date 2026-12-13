package com.fleaudie.novashop.data.repository
import androidx.room.withTransaction
import com.fleaudie.novashop.data.local.*
import com.fleaudie.novashop.domain.model.*
import com.fleaudie.novashop.domain.repository.*
import javax.inject.Inject
import java.util.UUID
import kotlin.math.roundToLong
class DefaultOrderRepository @Inject constructor(private val db: ProductDatabase, private val products: ProductRepository): OrderRepository {
    private fun BagEntity.domain() = BagItem(id, title, thumbnail, unitCents, discountPercent, stock, quantity)
    override suspend fun place(items: List<BagItem>, address: DeliveryAddress, delivery: DeliveryMethod, payment: DemoPayment, promo: Boolean): OrderReceipt {
        require(items.isNotEmpty() && address.errors().isEmpty())
        val fresh = items.map { item ->
            val detail = products.refreshDetail(item.id)
            item.copy(unitCents = (detail.product.price * 100).roundToLong(), discountPercent = detail.product.discountPercentage, stock = detail.stock)
        }
        return db.withTransaction {
            val bag = db.bag()
            if (bag.snapshot().map { it.domain() } != items) throw OrderValidationException("Your bag changed. Review your selections again.")
            if (fresh != items || fresh.any { it.quantity !in 1..it.stock }) {
                fresh.forEach { bag.save(BagEntity(it.id, it.title, it.thumbnail, it.unitCents, it.discountPercent, it.stock, it.quantity)) }
                null
            } else {
                val totals = CheckoutTotals.from(fresh, promo, delivery)
                val id = "NOVA-${UUID.randomUUID()}"
                db.orders().insert(OrderEntity(id, System.currentTimeMillis(), address.name.trim(), address.email.trim(), address.street.trim(), address.city.trim(), address.postalCode.trim(), address.country.trim(), delivery.name, payment.name, if (promo) CheckoutTotals.PROMO else "", totals.subtotal, totals.productDiscount, totals.promoDiscount, totals.shipping, totals.total))
                db.orders().insertItems(fresh.map { OrderItemEntity(id, it.id, it.title, it.thumbnail, it.quantity, it.unitCents, it.discount) })
                bag.clear()
                OrderReceipt(id, totals.total, fresh.sumOf { it.quantity }, delivery)
            }
        } ?: throw OrderValidationException("Price or stock changed. Please review your updated bag before ordering.")
    }
}
