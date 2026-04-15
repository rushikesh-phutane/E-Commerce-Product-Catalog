package com.example.productapp.fragments

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.productapp.R
import com.example.productapp.ViewModels.ProductsViewModel
import com.example.productapp.ViewModels.ViewModelFactory
import com.example.productapp.adapters.ProductsAdapter
import com.example.productapp.databinding.ProductsFragmentBinding
import com.example.productapp.models.Product

class ProductsFragment : Fragment() {

    private lateinit var binding: ProductsFragmentBinding
    private lateinit var productsViewModel: ProductsViewModel
    private lateinit var productsAdapter: ProductsAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setHasOptionsMenu(true)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = ProductsFragmentBinding.inflate(inflater)
        productsViewModel = ViewModelProvider(requireActivity(), ViewModelFactory(requireContext())).get(ProductsViewModel::class.java)

        initViews()
        initLiveData()
        initScrollListener()

        if (productsViewModel.products.isEmpty()) {
            productsViewModel.fetchProducts(false)
        }

        return binding.root
    }

    private fun initViews() {
        binding.recyclerProducts.layoutManager = LinearLayoutManager(context)

        productsAdapter = ProductsAdapter(productsViewModel.products, object : ProductsAdapter.OnProductClickListener {
            override fun onProductClick(product: Product) {
                productsViewModel.selectedProduct = product
                parentFragmentManager.beginTransaction()
                    .replace(R.id.fragment_container, ProductDetailFragment())
                    .addToBackStack(null)
                    .commit()
            }
        })
        binding.recyclerProducts.adapter = productsAdapter
    }

    private fun initScrollListener() {
        binding.recyclerProducts.addOnScrollListener(object : RecyclerView.OnScrollListener() {
            override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
                super.onScrolled(recyclerView, dx, dy)

                val layoutManager = recyclerView.layoutManager as LinearLayoutManager
                val totalItemCount = layoutManager.itemCount
                val lastVisibleItem = layoutManager.findLastVisibleItemPosition()

                if (!productsViewModel.isLoading && !productsViewModel.isLastPage) {
                    if (lastVisibleItem >= totalItemCount - 1 && totalItemCount > 0) {
                        loadMoreData()
                    }
                }
            }
        })
    }

    private fun loadMoreData() {
        binding.recyclerProducts.post {
            productsAdapter.addLoadingFooter()
        }

        Handler(Looper.getMainLooper()).postDelayed({
            productsViewModel.fetchProducts(true)
        }, 100)
    }

    private fun initLiveData() {
        productsViewModel.productsLiveData.observe(viewLifecycleOwner, object : Observer<Boolean> {
            override fun onChanged(t: Boolean) {
                if (t == true) {
                    productsAdapter.notifyDataSetChanged()
                }
            }
        })
    }

    override fun onCreateOptionsMenu(menu: Menu, inflater: MenuInflater) {
        inflater.inflate(R.menu.menu_main, menu)
        super.onCreateOptionsMenu(menu, inflater)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == R.id.action_add) {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, AddProductFragment())
                .addToBackStack(null)
                .commit()
            return true
        }
        return super.onOptionsItemSelected(item)
    }
}