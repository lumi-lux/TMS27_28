package com.example.tms27_28.presentation.details

import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import coil.load
import com.example.tms27_28.R
import com.example.tms27_28.databinding.ActivityProductDetailsBinding

class ProductDetailsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProductDetailsBinding

    private val viewModel: ProductDetailsViewModel by viewModels {
        ProductDetailsViewModelFactory()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityProductDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val productId = intent.getIntExtra(EXTRA_PRODUCT_ID, -1)
        if (productId == -1) {
            finish()
            return
        }

        viewModel.loadProduct(productId)

        viewModel.uiState.observe(this) { state ->
            when (state) {

                is ProductDetailsUiState.Loading -> {
                    binding.progressBar.visibility = View.VISIBLE
                }

                is ProductDetailsUiState.Success -> {
                    binding.progressBar.visibility = View.GONE
                    val product = state.product

                    binding.tvTitle.text = product.title
                    binding.tvPrice.text =
                        getString(R.string.price_format, product.price)
                    binding.tvDescription.text = product.description
                    binding.ivImage.load(product.imageUrl)
                }

                is ProductDetailsUiState.Error -> {
                    binding.progressBar.visibility = View.GONE
                }
            }
        }
    }

    companion object {
        const val EXTRA_PRODUCT_ID = "extra_product_id"
    }
}
