package com.fleaudie.novashop.data.local
import androidx.room.*
import kotlinx.coroutines.flow.Flow
@Entity(tableName = "orders")
data class OrderEntity(@PrimaryKey val id: String, val createdAt: Long, val name: String, val email: String, val street: String, val city: String, val postalCode: String, val country: String, val delivery: String, val payment: String, val promo: String, val subtotal: Long, val discount: Long, val promoDiscount: Long, val shipping: Long, val total: Long, @ColumnInfo(defaultValue = "'Confirmed'") val status: String = "Confirmed")
@Entity(tableName = "order_items", primaryKeys = ["orderId", "productId"], foreignKeys = [ForeignKey(entity = OrderEntity::class, parentColumns = ["id"], childColumns = ["orderId"], onDelete = ForeignKey.CASCADE)])
data class OrderItemEntity(val orderId: String, val productId: Int, val title: String, val thumbnail: String, val quantity: Int, val unitCents: Long, val discount: Long)
@Dao interface OrderDao {
    @Query("UPDATE orders SET status = 'Cancelled' WHERE id = :id AND status = 'Confirmed'") suspend fun cancel(id: String): Int
    @Insert suspend fun insert(order: OrderEntity)
    @Insert suspend fun insertItems(items: List<OrderItemEntity>)
    @Query("SELECT * FROM orders ORDER BY createdAt DESC") fun observe(): Flow<List<OrderEntity>>
    @Query("SELECT * FROM order_items WHERE orderId = :id") suspend fun items(id: String): List<OrderItemEntity>
}
