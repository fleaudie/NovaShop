package com.fleaudie.novashop.data.local
import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "products")
data class ProductEntity(@PrimaryKey val id: Int, val title: String, val category: String, val price: Double, val rating: Double, val thumbnail: String, val discountPercentage: Double)
@Dao interface ProductDao {
    @Query("SELECT * FROM products ORDER BY id") fun observe(): Flow<List<ProductEntity>>
    @Query("DELETE FROM products") suspend fun clear()
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insert(products: List<ProductEntity>)
}
@Entity(tableName = "product_details")
data class ProductDetailEntity(@PrimaryKey val id: Int, val payload: String)
@Dao interface ProductDetailDao {
    @Query("SELECT * FROM product_details WHERE id = :id") suspend fun get(id: Int): ProductDetailEntity?
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insert(detail: ProductDetailEntity)
}
@Database(entities = [ProductEntity::class, ProductDetailEntity::class, EngagementEntity::class, BagEntity::class, OrderEntity::class, OrderItemEntity::class, ProfileEntity::class, AddressEntity::class], version = 7, exportSchema = false)
abstract class ProductDatabase : RoomDatabase() {
    abstract fun account(): AccountDao
    abstract fun products(): ProductDao
    abstract fun details(): ProductDetailDao
    abstract fun engagement(): EngagementDao
    abstract fun bag(): BagDao
    abstract fun orders(): OrderDao
}
