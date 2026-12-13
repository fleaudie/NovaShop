package com.fleaudie.novashop.data.remote
import kotlinx.serialization.Serializable
import retrofit2.http.GET
import retrofit2.http.Query
import retrofit2.http.Path

@Serializable data class ProductDto(val id: Int, val title: String, val category: String, val price: Double, val rating: Double, val thumbnail: String, val discountPercentage: Double = 0.0)
@Serializable data class ProductResponse(val products: List<ProductDto>, val total: Int, val skip: Int, val limit: Int)
@Serializable data class ReviewDto(val reviewerName: String, val rating: Int, val comment: String)
@Serializable data class DetailDto(val id: Int, val title: String, val category: String, val price: Double, val rating: Double, val thumbnail: String, val discountPercentage: Double = 0.0, val description: String = "", val brand: String? = null, val images: List<String> = emptyList(), val stock: Int = 0, val shippingInformation: String = "", val warrantyInformation: String = "", val returnPolicy: String = "", val reviews: List<ReviewDto> = emptyList())
interface ProductApi {
    @GET("products/{id}") suspend fun detail(@Path("id") id: Int): DetailDto
    @GET("products") suspend fun products(@Query("limit") limit: Int, @Query("skip") skip: Int): ProductResponse
}
