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
    @Provides @Singleton fun database(@ApplicationContext context: Context): ProductDatabase = Room.databaseBuilder(context, ProductDatabase::class.java, "nova-products.db").build()
}
@Module @InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds abstract fun repository(implementation: DefaultProductRepository): ProductRepository
}
