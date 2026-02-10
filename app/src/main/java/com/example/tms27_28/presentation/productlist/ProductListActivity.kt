package com.example.tms27_28.presentation.productlist

import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.tms27_28.databinding.ActivityProductListBinding
import kotlinx.coroutines.launch

class ProductListActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProductListBinding

    private val viewModel: ProductListViewModel by viewModels {
        ProductListViewModelFactory()
    }

    private val adapter = ProductListAdapter()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityProductListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter

        observeState()
        viewModel.loadProducts()
    }

    private fun observeState() {
        lifecycleScope.launch {
            viewModel.uiState.collect { state ->
                when (state) {

                    is ProductListUiState.Idle -> Unit

                    is ProductListUiState.Loading -> {
                        binding.progressBar.visibility = View.VISIBLE
                        binding.textMessage.visibility = View.GONE
                    }

                    is ProductListUiState.Success -> {
                        binding.progressBar.visibility = View.GONE
                        binding.textMessage.visibility = View.GONE
                        adapter.submitList(state.products)
                    }

                    is ProductListUiState.Error -> {
                        binding.progressBar.visibility = View.GONE
                        binding.textMessage.text = state.message
                        binding.textMessage.visibility = View.VISIBLE
                    }
                }
            }
        }
    }
}
