package com.fleaudie.novashop.data.remote
import kotlinx.serialization.Serializable
import retrofit2.http.GET
import retrofit2.http.Query

@Serializable data class ProductDto(val id: Int, val title: String, val category: String, val price: Double, val rating: Double, val thumbnail: String, val discountPercentage: Double = 0.0)
@Serializable data class ProductResponse(val products: List<ProductDto>, val total: Int, val skip: Int, val limit: Int)
interface ProductApi {
    @GET("products") suspend fun products(@Query("limit") limit: Int, @Query("skip") skip: Int): ProductResponse
}
