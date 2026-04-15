package com.example.productapp.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.productapp.models.Product

@Dao
interface ProductDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertProducts(products: List<Product>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertProduct(product: Product)

    @Update
    fun updateProduct(product: Product)

    @Query("DELETE FROM products WHERE id = :id")
    fun deleteProductById(id: Int)

    @Query("SELECT * FROM products")
    fun getAllProducts(): List<Product>
}