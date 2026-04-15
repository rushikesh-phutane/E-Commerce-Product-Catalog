package com.example.productapp.ViewModels

import android.content.Context
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.productapp.models.Product
import com.example.productapp.repo.ProductsRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class ProductsViewModel(context: Context) : ViewModel() {

    private val repository = ProductsRepository(context)
    val products = ArrayList<Product?>()
    val productsLiveData = MutableLiveData<Boolean>()

    var selectedProduct: Product? = null

    var isLoading = false
    var isLastPage = false
    private var currentLimit = 0
    private val PAGE_SIZE = 8

    fun fetchProducts(isLoadMore: Boolean = false) {
        if (isLoading) return
        if (isLoadMore && isLastPage) return

        isLoading = true

        if (isLoadMore) {
            currentLimit += PAGE_SIZE
        } else {
            currentLimit = PAGE_SIZE
            isLastPage = false
        }

        CoroutineScope(Dispatchers.IO).launch {
            try {
                val rawList = repository.fetchProducts(currentLimit)
                val productsNew = rawList.take(currentLimit)

                withContext(Dispatchers.Main) {
                    if (products.isNotEmpty() && products.last() == null) {
                        products.removeAt(products.size - 1)
                    }

                    val currentSize = if (isLoadMore) products.size else 0

                    val newItems = if (productsNew.size > currentSize) {
                        productsNew.drop(currentSize)
                    } else {
                        emptyList()
                    }

                    if (newItems.isEmpty()) {
                        isLastPage = true
                    } else {
                        if (!isLoadMore) products.clear()
                        products.addAll(newItems)
                    }

                    productsLiveData.postValue(true)
                    isLoading = false
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    if (products.isNotEmpty() && products.last() == null) {
                        products.removeAt(products.size - 1)
                        productsLiveData.postValue(true)
                    }
                    isLoading = false
                }
            }
        }
    }

    private fun reloadFromDB() {
        CoroutineScope(Dispatchers.IO).launch {
            val productsFromDB = repository.getProductsFromDB()
            withContext(Dispatchers.Main) {
                products.clear()
                products.addAll(productsFromDB)
                productsLiveData.postValue(true)
            }
        }
    }

    fun addProduct(product: Product) {
        CoroutineScope(Dispatchers.IO).launch {
            repository.addProduct(product)
            reloadFromDB()
        }
    }

    fun updateProduct(product: Product) {
        CoroutineScope(Dispatchers.IO).launch {
            repository.updateProduct(product)
            reloadFromDB()
        }
    }

    fun deleteProduct(id: Int) {
        CoroutineScope(Dispatchers.IO).launch {
            repository.deleteProduct(id)
            reloadFromDB()
        }
    }
}