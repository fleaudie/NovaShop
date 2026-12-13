package com.fleaudie.novashop.data.local
import androidx.room.*
import kotlinx.coroutines.flow.Flow
@Entity(tableName = "bag")
data class BagEntity(@PrimaryKey val id: Int, val title: String, val thumbnail: String, val unitCents: Long, val discountPercent: Double, val stock: Int, val quantity: Int)
@Dao interface BagDao {
    @Query("SELECT * FROM bag ORDER BY id") suspend fun snapshot(): List<BagEntity>
    @Query("DELETE FROM bag") suspend fun clear()
    @Query("SELECT * FROM bag ORDER BY id") fun observe(): Flow<List<BagEntity>>
    @Query("SELECT * FROM bag WHERE id = :id") suspend fun get(id: Int): BagEntity?
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun save(item: BagEntity)
    @Query("DELETE FROM bag WHERE id = :id") suspend fun remove(id: Int)
}
