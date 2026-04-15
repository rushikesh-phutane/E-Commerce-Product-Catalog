package com.example.productapp.fragments


import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.productapp.R
import com.example.productapp.ViewModels.ProductsViewModel
import com.example.productapp.databinding.FragmentProductDetailBinding
import com.example.productapp.models.Product


class ProductDetailFragment : Fragment() {

    private lateinit var binding: FragmentProductDetailBinding
    private lateinit var productsViewModel: ProductsViewModel

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        binding = FragmentProductDetailBinding.inflate(inflater)
        productsViewModel = ViewModelProvider(requireActivity()).get(ProductsViewModel::class.java)

        val product = productsViewModel.selectedProduct
        if(product != null) {
            binding.product = product
        }

        binding.btnUpdate.setOnClickListener(object : View.OnClickListener {
            override fun onClick(v: View?) {
                parentFragmentManager.beginTransaction()
                    .replace(R.id.fragment_container, UpdateProductFragment())
                    .addToBackStack(null)
                    .commit()
            }
        })

        binding.btnDelete.setOnClickListener(object : View.OnClickListener {
            override fun onClick(v: View?) {

                
                if(product != null) {
                    productsViewModel.deleteProduct(product.id)
                    parentFragmentManager.popBackStack()
                }
            }
        })

        return binding.root
    }
}