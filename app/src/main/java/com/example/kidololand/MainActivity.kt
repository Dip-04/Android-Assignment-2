package com.example.kidololand

import android.content.Context
import android.content.Intent
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.kidololand.databinding.ActivityMainBinding
import kotlinx.coroutines.launch
import java.io.IOException
import retrofit2.HttpException

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var employeeAdapter: EmployeeAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)

        setupRecyclerView()
        binding.btnRetry.setOnClickListener {
            fetchEmployees()
        }

        fetchEmployees()
    }

    private fun setupRecyclerView() {
        employeeAdapter = EmployeeAdapter { employee ->
            val intent = Intent(this, EmployeeDetailsActivity::class.java).apply {
                putExtra(EmployeeDetailsActivity.EXTRA_EMPLOYEE, employee)
            }
            startActivity(intent)
        }

        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = employeeAdapter
        }
    }

    private fun fetchEmployees() {
        if (!isInternetAvailable()) {
            showError("No internet connection available. Please check your network and try again.")
            return
        }

        showLoading()
        lifecycleScope.launch {
            try {
                val response = RetrofitClient.apiService.getEmployees()
                val employees = response.employees

                if (employees.isEmpty()) {
                    showEmptyState("No employees available.")
                } else {
                    employeeAdapter.submitList(employees)
                    showContent()
                }
            } catch (exception: IOException) {
                showError("Unable to reach the server. Please try again.")
            } catch (exception: HttpException) {
                showError("Server error ${exception.code()}. Please try again later.")
            } catch (exception: Exception) {
                showError("Something went wrong while loading employees.")
            }
        }
    }

    private fun isInternetAvailable(): Boolean {
        val connectivityManager = getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        val network = connectivityManager.activeNetwork ?: return false
        val capabilities = connectivityManager.getNetworkCapabilities(network) ?: return false

        return capabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) ||
            capabilities.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) ||
            capabilities.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET)
    }

    private fun showLoading() {
        binding.progressBar.visibility = View.VISIBLE
        binding.recyclerView.visibility = View.GONE
        binding.errorLayout.visibility = View.GONE
        binding.tvEmpty.visibility = View.GONE
    }

    private fun showContent() {
        binding.progressBar.visibility = View.GONE
        binding.recyclerView.visibility = View.VISIBLE
        binding.errorLayout.visibility = View.GONE
        binding.tvEmpty.visibility = View.GONE
    }

    private fun showEmptyState(message: String) {
        binding.progressBar.visibility = View.GONE
        binding.recyclerView.visibility = View.GONE
        binding.errorLayout.visibility = View.GONE
        binding.tvEmpty.visibility = View.VISIBLE
        binding.tvEmpty.text = message
    }

    private fun showError(message: String) {
        binding.progressBar.visibility = View.GONE
        binding.recyclerView.visibility = View.GONE
        binding.errorLayout.visibility = View.VISIBLE
        binding.tvEmpty.visibility = View.GONE
        binding.tvError.text = message
    }
}
