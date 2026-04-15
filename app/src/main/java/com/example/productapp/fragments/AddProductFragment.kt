package com.example.productapp.fragments


import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.productapp.ViewModels.ProductsViewModel
import com.example.productapp.databinding.FragmentAddProductBinding
import com.example.productapp.models.Product
import kotlin.random.Random

class AddProductFragment : Fragment() {

    private lateinit var binding: FragmentAddProductBinding
    private lateinit var productsViewModel: ProductsViewModel

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        binding = FragmentAddProductBinding.inflate(inflater)
        productsViewModel = ViewModelProvider(requireActivity()).get(ProductsViewModel::class.java)

        binding.btnAdd.setOnClickListener(object : View.OnClickListener {
            override fun onClick(v: View?) {
                val title = binding.edtTitle.text.toString()
                val priceStr = binding.edtPrice.text.toString()
                val price = if (priceStr.isNotEmpty()) priceStr.toDouble() else 0.0
                val category = binding.edtCategory.text.toString()
                val description = binding.edtDescription.text.toString()
                val imageInput = binding.edtImage.text.toString()
                val image = if (imageInput.isNotEmpty()) imageInput else "https://fakestoreapi.com/img/81fPKd-2AYL._AC_SL1500_.jpg"

                val id = Random.nextInt(10000, 99999)

                val newProduct = Product(id, title, price, category, description, image)
                productsViewModel.addProduct(newProduct)
                parentFragmentManager.popBackStack()
            }
        })

        return binding.root
    }
}