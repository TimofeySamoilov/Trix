package com.example.trix

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.trix.adapter.TrixAdapter
import com.example.trix.api.RetrofitRealization
import com.example.trix.databinding.ActivityMainBinding
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val apiKey = BuildConfig.GNEWS_API_KEY

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)

        setContentView(binding.root)

        binding.recyclerView.layoutManager =
            LinearLayoutManager(this)

        loadNews()
    }

    private fun loadNews() {

        binding.progressBar.visibility = View.VISIBLE

        lifecycleScope.launch {

            try {

                val response =
                    RetrofitRealization.api.getNews(
                        apiKey = apiKey
                    )

                val adapter =
                    TrixAdapter(response.articles)

                binding.recyclerView.adapter =
                    adapter

            } catch (e: Exception) {

                Toast.makeText(
                    this@MainActivity,
                    "Loading error",
                    Toast.LENGTH_SHORT
                ).show()

            } finally {

                binding.progressBar.visibility =
                    View.GONE
            }
        }
    }
}