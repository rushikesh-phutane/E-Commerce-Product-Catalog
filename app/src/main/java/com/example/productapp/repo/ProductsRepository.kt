package com.example.productapp.repo

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import com.example.productapp.db.AppDatabase
import com.example.productapp.models.Product
import com.example.productapp.network.ProductsAPIService

class ProductsRepository(private val context: Context) {

    private val productDao = AppDatabase.getInstance(context).productDao()
    val apiService = ProductsAPIService.getInstance()

    private fun isInternetAvailable(): Boolean {
        val connectivityManager = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        val network = connectivityManager.activeNetwork ?: return false
        val activeNetwork = connectivityManager.getNetworkCapabilities(network) ?: return false
        return activeNetwork.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) ||
                activeNetwork.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR)
    }

    suspend fun fetchProducts(limit: Int): ArrayList<Product> {
        if (isInternetAvailable()) {
            try {
                val products = apiService.fetchProducts(limit)
                productDao.insertProducts(products)
                return products
            } catch (e: Exception) {
                return ArrayList(productDao.getAllProducts())
            }
        } else {
            return ArrayList(productDao.getAllProducts())
        }
    }

    suspend fun addProduct(product: Product) {
        if (isInternetAvailable()) {
            try {
                apiService.addProduct(product)
            } catch (e: Exception) { e.printStackTrace() }
        }
        productDao.insertProduct(product)
    }

    suspend fun updateProduct(product: Product) {
        if (isInternetAvailable()) {
            try {
                apiService.updateProduct(product.id, product)
            } catch (e: Exception) { e.printStackTrace() }
        }
        productDao.updateProduct(product)
    }

    suspend fun deleteProduct(id: Int) {
        if (isInternetAvailable()) {
            try {
                apiService.deleteProduct(id)
            } catch (e: Exception) { e.printStackTrace() }
        }
        productDao.deleteProductById(id)
    }

    fun getProductsFromDB(): ArrayList<Product> {
        return ArrayList(productDao.getAllProducts())
    }
}