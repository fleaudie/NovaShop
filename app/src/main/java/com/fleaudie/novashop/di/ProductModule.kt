package com.fleaudie.novashop.di
import android.content.Context
import androidx.room.Room
import com.fleaudie.novashop.data.local.ProductDatabase
import com.fleaudie.novashop.data.remote.ProductApi
import com.fleaudie.novashop.data.repository.DefaultProductRepository
import com.fleaudie.novashop.domain.repository.ProductRepository
import dagger.*
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.json.Json
import okhttp3.OkHttpClient
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import javax.inject.Singleton

@Module @InstallIn(SingletonComponent::class)
object ProductModule {
    @Provides @Singleton fun client(): OkHttpClient = OkHttpClient.Builder().build()
    @Provides @Singleton fun api(client: OkHttpClient): ProductApi = Retrofit.Builder()
        .baseUrl("https://dummyjson.com/").client(client)
        .addConverterFactory(Json { ignoreUnknownKeys = true }.asConverterFactory("application/json".toMediaType()))
        .build().create(ProductApi::class.java)
    @Provides @Singleton fun database(@ApplicationContext context: Context): ProductDatabase = Room.databaseBuilder(context, ProductDatabase::class.java, "nova-products.db").addMigrations(object : androidx.room.migration.Migration(1, 2) {
        override fun migrate(db: androidx.sqlite.db.SupportSQLiteDatabase) {
            db.execSQL("CREATE TABLE IF NOT EXISTS product_details (id INTEGER NOT NULL PRIMARY KEY, payload TEXT NOT NULL)")
        }
    }, object : androidx.room.migration.Migration(2, 3) {
        override fun migrate(db: androidx.sqlite.db.SupportSQLiteDatabase) {
            db.execSQL("CREATE TABLE IF NOT EXISTS engagement (kind TEXT NOT NULL, id INTEGER NOT NULL, title TEXT NOT NULL, category TEXT NOT NULL, price REAL NOT NULL, rating REAL NOT NULL, thumbnail TEXT NOT NULL, discountPercentage REAL NOT NULL, touched INTEGER NOT NULL, PRIMARY KEY(kind, id))")
        }
    }, object : androidx.room.migration.Migration(3, 4) {
        override fun migrate(db: androidx.sqlite.db.SupportSQLiteDatabase) {
            db.execSQL("CREATE TABLE IF NOT EXISTS bag (id INTEGER NOT NULL PRIMARY KEY, title TEXT NOT NULL, thumbnail TEXT NOT NULL, unitCents INTEGER NOT NULL, discountPercent REAL NOT NULL, stock INTEGER NOT NULL, quantity INTEGER NOT NULL)")
        }
    }, object : androidx.room.migration.Migration(4, 5) {
        override fun migrate(db: androidx.sqlite.db.SupportSQLiteDatabase) {
            db.execSQL("CREATE TABLE IF NOT EXISTS orders (id TEXT NOT NULL PRIMARY KEY, createdAt INTEGER NOT NULL, name TEXT NOT NULL, email TEXT NOT NULL, street TEXT NOT NULL, city TEXT NOT NULL, postalCode TEXT NOT NULL, country TEXT NOT NULL, delivery TEXT NOT NULL, payment TEXT NOT NULL, promo TEXT NOT NULL, subtotal INTEGER NOT NULL, discount INTEGER NOT NULL, promoDiscount INTEGER NOT NULL, shipping INTEGER NOT NULL, total INTEGER NOT NULL)")
            db.execSQL("CREATE TABLE IF NOT EXISTS order_items (orderId TEXT NOT NULL, productId INTEGER NOT NULL, title TEXT NOT NULL, thumbnail TEXT NOT NULL, quantity INTEGER NOT NULL, unitCents INTEGER NOT NULL, discount INTEGER NOT NULL, PRIMARY KEY(orderId, productId), FOREIGN KEY(orderId) REFERENCES orders(id) ON UPDATE NO ACTION ON DELETE CASCADE)")
        }
    }, object : androidx.room.migration.Migration(5, 6) {
        override fun migrate(db: androidx.sqlite.db.SupportSQLiteDatabase) {
            db.execSQL("ALTER TABLE orders ADD COLUMN status TEXT NOT NULL DEFAULT 'Confirmed'")
        }
    }, object : androidx.room.migration.Migration(6, 7) {
        override fun migrate(db: androidx.sqlite.db.SupportSQLiteDatabase) {
            db.execSQL("CREATE TABLE IF NOT EXISTS profile (id INTEGER NOT NULL PRIMARY KEY, first TEXT NOT NULL, last TEXT NOT NULL, email TEXT NOT NULL, phone TEXT NOT NULL)")
            db.execSQL("CREATE TABLE IF NOT EXISTS addresses (id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, label TEXT NOT NULL, name TEXT NOT NULL, email TEXT NOT NULL, street TEXT NOT NULL, city TEXT NOT NULL, postalCode TEXT NOT NULL, country TEXT NOT NULL, isPrimary INTEGER NOT NULL)")
        }
    }).build()
}
@Module @InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds abstract fun account(implementation: com.fleaudie.novashop.data.repository.DefaultAccountRepository): com.fleaudie.novashop.domain.repository.AccountRepository
    @Binds abstract fun orders(implementation: com.fleaudie.novashop.data.repository.DefaultOrderRepository): com.fleaudie.novashop.domain.repository.OrderRepository
    @Binds abstract fun bag(implementation: com.fleaudie.novashop.data.repository.DefaultBagRepository): com.fleaudie.novashop.domain.repository.BagRepository
    @Binds abstract fun engagement(implementation: com.fleaudie.novashop.data.repository.DefaultEngagementRepository): com.fleaudie.novashop.domain.repository.EngagementRepository
    @Binds abstract fun repository(implementation: DefaultProductRepository): ProductRepository
}
