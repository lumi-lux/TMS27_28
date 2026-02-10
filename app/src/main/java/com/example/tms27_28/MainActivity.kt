package com.example.tms27_28

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.tms27_28.databinding.ActivityMainBinding
import com.example.tms27_28.presentation.catalog.CatalogActivity

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Кнопка "Войти как покупатель"
        binding.btnBuyer.setOnClickListener {
            openCatalog(isAdmin = false)
        }

        // Кнопка "Войти как админ"
        binding.btnAdmin.setOnClickListener {
            openCatalog(isAdmin = true)
        }
    }

    private fun openCatalog(isAdmin: Boolean) {
        val intent = Intent(this, CatalogActivity::class.java)
        intent.putExtra("IS_ADMIN", isAdmin)
        startActivity(intent)
    }
}
