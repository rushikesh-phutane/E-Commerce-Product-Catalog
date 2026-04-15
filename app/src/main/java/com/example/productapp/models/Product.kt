package com.example.productapp.models

import android.widget.ImageView
import androidx.databinding.BindingAdapter
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName
import com.squareup.picasso.Picasso


@Entity(tableName = "products")
data class Product(
    @PrimaryKey
    val id: Int,
    val title: String,
    val price: Double,
    val category: String,
    val description: String,
    @SerializedName("image")
    val imageUrl: String
)

@BindingAdapter("image_url")
fun loadImageToImageView(imageView : ImageView, url : String?) {
    if (url.isNullOrEmpty()) {
        imageView.setImageResource(android.R.drawable.ic_menu_gallery)
    } else {
        Picasso.get()
            .load(url)
            .placeholder(android.R.drawable.ic_menu_gallery)
            .error(android.R.drawable.ic_menu_report_image)
            .into(imageView)
    }
}