package com.example.yeasin_id_rest01

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.yeasin_id_rest01.databinding.ActivityProductBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import retrofit2.Call
import retrofit2.Response
import javax.security.auth.callback.Callback

class ProductActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProductBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProductBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.rvProducts.layoutManager = LinearLayoutManager(this)

        binding.btnRetry.setOnClickListener {
            binding.btnRetry.visibility = View.GONE
            fetchProducts()
        }

        fetchProducts()
    }

    private fun fetchProducts() {
        if (!NetworkUtils.isInternetAvailable(this)) {
            Toast.makeText(this, "No internet connection", Toast.LENGTH_SHORT).show()
            binding.btnRetry.visibility = View.VISIBLE
            return
        }

        lifecycleScope.launch {
            try {
                val products = withContext(Dispatchers.IO) {
                    ApiClient.apiService.getProducts()
                }

                binding.rvProducts.adapter =
                    ProductAdapter(products) { product ->
                        Toast.makeText(
                            this@ProductActivity,
                            "Clicked: ${product.title}",
                            Toast.LENGTH_SHORT
                        ).show()
                    }

                binding.btnRetry.visibility = View.GONE

            } catch (e: Exception) {
                Toast.makeText(
                    this@ProductActivity,
                    "Error: ${e.message}",
                    Toast.LENGTH_SHORT
                ).show()
                binding.btnRetry.visibility = View.VISIBLE
            }
        }
    }

}



