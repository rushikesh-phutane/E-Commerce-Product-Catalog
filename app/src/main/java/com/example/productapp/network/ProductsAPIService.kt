package com.example.productapp.network

import com.example.productapp.models.Product
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface ProductsAPIService {

    @GET("products")
    suspend fun fetchProducts(@Query("limit") limit: Int) : ArrayList<Product>

    @POST("products")
    suspend fun addProduct(@Body product: Product) : Product

    @PUT("products/{id}")
    suspend fun updateProduct(@Path("id") id: Int, @Body product: Product) : Product

    @DELETE("products/{id}")
    suspend fun deleteProduct(@Path("id") id: Int) : Product

    companion object {
        var productsAPIService : ProductsAPIService? = null

        fun getInstance() : ProductsAPIService {
            if(productsAPIService == null) {
                val loggingInterceptor = HttpLoggingInterceptor()
                loggingInterceptor.level = HttpLoggingInterceptor.Level.BODY

                val client = OkHttpClient.Builder()
                    .addInterceptor(loggingInterceptor)
                    .build()

                val retrofit = Retrofit.Builder()
                    .baseUrl("https://fakestoreapi.com/")
                    .addConverterFactory(GsonConverterFactory.create())
                    .client(client)
                    .build()

                productsAPIService = retrofit.create(ProductsAPIService::class.java)
            }
            return productsAPIService!!
        }
    }
}