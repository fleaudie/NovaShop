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
@Database(entities = [ProductEntity::class], version = 1, exportSchema = false)
abstract class ProductDatabase : RoomDatabase() { abstract fun products(): ProductDao }
