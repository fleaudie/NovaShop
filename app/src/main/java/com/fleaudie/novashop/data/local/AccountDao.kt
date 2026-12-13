package com.fleaudie.novashop.data.local
import androidx.room.*
import kotlinx.coroutines.flow.Flow
@Entity(tableName = "profile")
data class ProfileEntity(@PrimaryKey val id: Int = 1, val first: String, val last: String, val email: String, val phone: String)
@Entity(tableName = "addresses")
data class AddressEntity(@PrimaryKey(autoGenerate = true) val id: Long, val label: String, val name: String, val email: String, val street: String, val city: String, val postalCode: String, val country: String, val isPrimary: Boolean)
@Dao interface AccountDao {
    @Query("SELECT * FROM profile WHERE id = 1") fun profile(): Flow<ProfileEntity?>
    @Query("SELECT * FROM addresses ORDER BY isPrimary DESC, id ASC") fun addresses(): Flow<List<AddressEntity>>
    @Query("SELECT * FROM addresses ORDER BY id") suspend fun all(): List<AddressEntity>
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun saveProfile(value: ProfileEntity)
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun saveAddress(value: AddressEntity): Long
    @Query("UPDATE addresses SET isPrimary = 0") suspend fun clearPrimary()
    @Query("UPDATE addresses SET isPrimary = 1 WHERE id = :id") suspend fun primary(id: Long)
    @Query("DELETE FROM addresses WHERE id = :id") suspend fun delete(id: Long)
}
