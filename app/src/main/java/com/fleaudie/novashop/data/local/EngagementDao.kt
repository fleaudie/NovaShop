package com.fleaudie.novashop.data.local
import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "engagement", primaryKeys = ["kind", "id"])
data class EngagementEntity(val kind: String, val id: Int, val title: String, val category: String, val price: Double, val rating: Double, val thumbnail: String, val discountPercentage: Double, val touched: Long)
@Dao interface EngagementDao {
    @Query("SELECT * FROM engagement WHERE kind = :kind ORDER BY touched DESC, id DESC") fun observe(kind: String): Flow<List<EngagementEntity>>
    @Query("""SELECT e.kind, e.id, COALESCE(p.title, e.title) AS title,
        COALESCE(p.category, e.category) AS category, COALESCE(p.price, e.price) AS price,
        COALESCE(p.rating, e.rating) AS rating, COALESCE(p.thumbnail, e.thumbnail) AS thumbnail,
        COALESCE(p.discountPercentage, e.discountPercentage) AS discountPercentage, e.touched
        FROM engagement e LEFT JOIN products p ON p.id = e.id
        WHERE e.kind = :kind ORDER BY e.touched DESC, e.id DESC""")
    fun observeWithCatalog(kind: String): Flow<List<EngagementEntity>>
    @Query("SELECT EXISTS(SELECT 1 FROM engagement WHERE kind = :kind AND id = :id)") suspend fun exists(kind: String, id: Int): Boolean
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insert(row: EngagementEntity)
    @Query("DELETE FROM engagement WHERE kind = :kind AND id = :id") suspend fun remove(kind: String, id: Int)
    @Query("DELETE FROM engagement WHERE kind = 'recent' AND id NOT IN (SELECT id FROM engagement WHERE kind = 'recent' ORDER BY touched DESC, id DESC LIMIT 20)") suspend fun trimRecent()
}
