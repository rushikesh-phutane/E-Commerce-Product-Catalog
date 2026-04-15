package com.example.productapp.fragments


import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.productapp.ViewModels.ProductsViewModel
import com.example.productapp.databinding.FragmentUpdateProductBinding
import com.example.productapp.models.Product

class UpdateProductFragment : Fragment() {

    private lateinit var binding: FragmentUpdateProductBinding
    private lateinit var productsViewModel: ProductsViewModel

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        binding = FragmentUpdateProductBinding.inflate(inflater)
        productsViewModel = ViewModelProvider(requireActivity()).get(ProductsViewModel::class.java)

        val product = productsViewModel.selectedProduct
        if (product != null) {
            binding.edtTitleUpdate.setText(product.title)
            binding.edtPriceUpdate.setText(product.price.toString())
            binding.edtCategoryUpdate.setText(product.category)
            binding.edtDescriptionUpdate.setText(product.description)
            binding.edtImageUpdate.setText(product.imageUrl)
        }

        binding.btnSaveUpdate.setOnClickListener(object : View.OnClickListener {
            override fun onClick(v: View?) {
                if (product != null) {
                    val title = binding.edtTitleUpdate.text.toString()
                    val priceStr = binding.edtPriceUpdate.text.toString()
                    val price = if (priceStr.isNotEmpty()) priceStr.toDouble() else 0.0
                    val category = binding.edtCategoryUpdate.text.toString()
                    val description = binding.edtDescriptionUpdate.text.toString()
                    val imageInput = binding.edtImageUpdate.text.toString()
                    val image = if (imageInput.isNotEmpty()) imageInput else "https://fakestoreapi.com/img/81fPKd-2AYL._AC_SL1500_.jpg"

                    val updatedProduct =
                        Product(product.id, title, price, category, description, image)

                    productsViewModel.updateProduct(updatedProduct)
                    productsViewModel.selectedProduct = updatedProduct
                    parentFragmentManager.popBackStack()
                }
            }
        })

        return binding.root
    }
}