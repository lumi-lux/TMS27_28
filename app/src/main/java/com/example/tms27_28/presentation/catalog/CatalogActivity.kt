package com.example.tms27_28.presentation.catalog

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.tms27_28.databinding.ActivityCatalogBinding



class CatalogActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCatalogBinding

    private val viewModel: CatalogViewModel by viewModels {
        CatalogViewModelFactory()
    }

    private val adapter = ProductAdapter { product ->
        // позже сделаем переход в детали
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityCatalogBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter

        viewModel.uiState.observe(this) { state ->
            when (state) {
                is CatalogUiState.Loading -> {
                    binding.progressBar.visibility = View.VISIBLE
                }

                is CatalogUiState.Success -> {
                    binding.progressBar.visibility = View.GONE
                    adapter.submitList(state.products)
                }

                is CatalogUiState.Error -> {
                    binding.progressBar.visibility = View.GONE
                    binding.textMessage.text = state.message
                    binding.textMessage.visibility = View.VISIBLE
                }
            }
        }

        // 🔥 ВАЖНО
        viewModel.loadProducts()
    }
}
