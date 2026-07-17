package com.example.kidololand

import android.os.Build
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.kidololand.databinding.ActivityEmployeeDetailsBinding
import java.text.NumberFormat
import java.util.Locale

class EmployeeDetailsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEmployeeDetailsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEmployeeDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbar.setNavigationOnClickListener { finish() }

        val employee = getEmployeeFromIntent()
        if (employee == null) {
            finish()
            return
        }

        bindEmployee(employee)
    }

    private fun bindEmployee(employee: Employee) {
        binding.tvNameValue.text = employee.name
        binding.tvAgeValue.text = employee.age.toString()
        binding.tvSalaryValue.text = NumberFormat.getCurrencyInstance(Locale("en", "IN"))
            .format(employee.salary)
    }

    private fun getEmployeeFromIntent(): Employee? {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra(EXTRA_EMPLOYEE, Employee::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra(EXTRA_EMPLOYEE)
        }
    }

    companion object {
        const val EXTRA_EMPLOYEE = "extra_employee"
    }
}
