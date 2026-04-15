package com.example.productapp.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.productapp.R
import com.example.productapp.databinding.ProductLayoutBinding
import com.example.productapp.models.Product

class ProductsAdapter(
    private val products: ArrayList<Product?>,
    private val listener: OnProductClickListener
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    private val VIEW_TYPE_ITEM = 0
    private val VIEW_TYPE_LOADING = 1

    interface OnProductClickListener {
        fun onProductClick(product: Product)
    }

    inner class ProductViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val binding = ProductLayoutBinding.bind(view)
    }

    inner class LoadingViewHolder(view: View) : RecyclerView.ViewHolder(view)

    override fun getItemViewType(position: Int): Int {
        return if (products[position] == null) VIEW_TYPE_LOADING else VIEW_TYPE_ITEM
    }

    override fun getItemCount() = products.size

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return if (viewType == VIEW_TYPE_ITEM) {
            ProductViewHolder(
                LayoutInflater.from(parent.context).inflate(R.layout.product_layout, parent, false)
            )
        } else {
            LoadingViewHolder(
                LayoutInflater.from(parent.context).inflate(R.layout.item_loading, parent, false)
            )
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        if (holder is ProductViewHolder) {
            val product = products[position]
            if (product != null) {
                holder.binding.product = product
                holder.itemView.setOnClickListener {
                    listener.onProductClick(product)
                }
            }
        }
    }

    fun addLoadingFooter() {
        if (products.isNotEmpty() && products.last() == null) {
            return
        }
        products.add(null)
        notifyItemInserted(products.size - 1)
    }
}